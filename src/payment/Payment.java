package payment;

import delivery.DeliveryPartner;
import enums.PaymentStatus;

public class Payment {
    int paymentId;
    PaymentStatus status;
    double amount;
    PaymentStrategy strategy;
    DeliveryPartner deliveryPartner;

    double totalAmount;
    long createdTIme;


    public Payment(int paymentId, double amount, PaymentStrategy strategy){
        this.paymentId = paymentId;
        this.amount = amount;
        this.strategy=strategy;
        this.status= PaymentStatus.PENDING;
    }


     public void markSuccess() {
        this.status = PaymentStatus.SUCCESS;
    }

    public void markFailed() {
        this.status = PaymentStatus.FAILED;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentStrategy getStrategy() {
        return strategy;
    }





}
