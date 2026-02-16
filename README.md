# Food System Design Deep Dive

This project is a **domain-first simulation** of a food delivery platform.  
The focus is on modeling core business behavior (order, payment, delivery) with clear object boundaries and state transitions.

It is intentionally lightweight in infrastructure so the design can be studied end-to-end.

## 1) What This System Models

At a high level, the system answers:

1. How an order is created from user-selected menu items.
2. How payment is processed through a pluggable payment strategy.
3. How order state changes are controlled safely.
4. How delivery partner assignment is modeled.

Core modules:

1. `DTO` - domain data entities (`User`, `Address`, `MenuItem`, `OrderItem`)
2. `orders` - order aggregate and orchestration (`Order`, `OrderService`)
3. `payment` - strategy-driven payment processing
4. `delivery` - partner allocation and delivery handoff
5. `enums` - explicit lifecycle status models

## 2) High-Level Architecture

```mermaid
flowchart LR
    U[User / App Layer] --> OS[OrderService]
    OS --> O[Order Aggregate]
    OS --> PS[PaymentService]
    PS --> P[Payment]
    PS --> STRAT[PaymentStrategy]
    STRAT --> UPI[UPIPayment]
    O --> ST[OrderStatus State Machine]
    O -. optional after prep .-> DS[DeliveryService]
    DS --> DP[DeliveryPartner]
    DS --> O
```

### Architecture intent

1. `OrderService` is the application orchestrator.
2. `Order` is the business source of truth for item-level totals and legal state transitions.
3. `PaymentService` and `PaymentStrategy` isolate payment behavior for future extensibility.
4. `DeliveryService` remains decoupled and can be invoked after kitchen preparation.

## 3) End-to-End Order Flow

```mermaid
sequenceDiagram
    actor User
    participant Main
    participant OrderService
    participant Order
    participant PaymentService
    participant UPIPayment
    participant Payment

    User->>Main: Select items & place order
    Main->>OrderService: placeOrder(user, orderItems)
    OrderService->>OrderService: Validate availability & merge quantities
    OrderService->>Order: new Order(...)
    loop each item
      OrderService->>Order: addItem(menuItem, quantity)
    end
    OrderService->>Order: calculateTotal()
    OrderService->>PaymentService: processPayment(total, strategy)
    PaymentService->>UPIPayment: pay(amount)
    UPIPayment-->>PaymentService: success/failure
    PaymentService->>Payment: markSuccess()/markFailed()
    PaymentService-->>OrderService: Payment
    OrderService->>Order: setPayment(payment)
    OrderService->>Order: confirm()
    OrderService-->>Main: Order(CONFIRMED)
```

## 4) Order State Machine (Business Invariant)

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> CONFIRMED: payment success + confirm()
    CONFIRMED --> PREPARING: markPreparing()
    PREPARING --> OUT_FOR_DELIVERY: markOutForDelivery(partner)
    OUT_FOR_DELIVERY --> DELIVERED: markDelivered()
    CREATED --> CANCELLED
```

Why this matters:

1. Prevents invalid transitions (example: deliver before preparation).
2. Encodes process correctness directly in code.
3. Makes future audit/event logging straightforward.

## 5) Low-Level Design (Class Responsibilities)

### `Order` (aggregate root)

`orders/Order.java`

1. Holds order identity, items, payment, and status.
2. Controls legal transitions with guard clauses.
3. Calculates total from immutable price snapshots in `OrderItem`.

### `OrderService` (application service)

`orders/OrderService.java`

1. Validates order input.
2. Converts `List<OrderItem>` into internal `{MenuItem -> quantity}` representation.
3. Performs orchestration: create order -> calculate total -> process payment -> confirm.

### `PaymentService` + `PaymentStrategy`

`payment/PaymentService.java`, `payment/PaymentStrategy.java`

1. Applies Strategy pattern to support multiple payment rails later (UPI/Card/Wallet/COD).
2. Translates gateway result to domain status (`PENDING`, `SUCCESS`, `FAILED`).
3. Avoids payment-specific logic leaking into order workflow.

### `DeliveryService`

`delivery/DeliveryService.java`

1. Finds available partner.
2. Assigns order and transitions state to `OUT_FOR_DELIVERY`.
3. Keeps dispatch logic independent from payment/order creation.

## 6) Domain Model Snapshot

```mermaid
classDiagram
    class User {
      +userId
      +name
      +addresses
      +orderHistory
    }
    class Address
    class MenuItem {
      +itemId
      +name
      +price
      +available
    }
    class OrderItem {
      +menuItem
      +quantity
      +priceAtPurchase
      +getTotalPrice()
    }
    class Restaurant
    class Order {
      +status
      +addItem()
      +calculateTotal()
      +confirm()
      +markPreparing()
      +markOutForDelivery()
      +markDelivered()
    }
    class Payment {
      +status
      +amount
    }
    class PaymentService {
      +processPayment()
    }
    class PaymentStrategy {
      <<interface>>
      +pay(amount)
    }
    class UPIPayment
    class DeliveryService
    class DeliveryPartner

    User "1" --> "*" Address
    User "1" --> "*" Order
    Order "1" --> "*" OrderItem
    OrderItem "*" --> "1" MenuItem
    Order --> Restaurant
    Order --> Payment
    PaymentService --> Payment
    PaymentService --> PaymentStrategy
    UPIPayment ..|> PaymentStrategy
    DeliveryService --> DeliveryPartner
    DeliveryService --> Order
```

## 7) Design Choices and Tradeoffs

1. **Domain-rich model first**  
   State checks and pricing rules live in entities, not in procedural scripts.

2. **Simple orchestration layer**  
   `OrderService` coordinates flows without owning business state.

3. **Pluggable payments**  
   Strategy pattern avoids hard-coding one provider.

4. **In-memory by design (for learning)**  
   No DB/network dependencies keeps system design concepts clear before infra complexity.

## 8) Current Boundaries (Intentional)

1. No persistence layer (`Repository`, DB schema, transactions).
2. No REST API/controller layer.
3. No distributed concerns (idempotency keys, retries, outbox/event bus).
4. No inventory reservation or SLA-aware dispatching.

These are ideal next steps once base modeling is stable.

## 9) Evolution Path to Production-Grade Design

1. Introduce repositories (`OrderRepository`, `UserRepository`, `RestaurantRepository`).
2. Split command/query responsibilities (CQRS-lite for order timeline reads).
3. Add idempotent payment command handling (`clientRequestId`).
4. Emit domain events (`OrderConfirmed`, `OrderOutForDelivery`) for async integrations.
5. Add observability: structured logs, metrics around payment success, dispatch latency.

---

If you are using this repository to prepare for system design interviews, treat the current code as the **LLD seed**, and the sections above as the **HLD narrative** you can present and evolve.
