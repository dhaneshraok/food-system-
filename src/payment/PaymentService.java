package payment;

public class PaymentService {

    private static int paymentCounter=1;

    public Payment processPayment(double amount,PaymentStrategy strategy){
        Payment payment = new Payment(paymentCounter++,amount,strategy);

        try{
            boolean success = strategy.pay(amount);

            if(success){
                payment.markSuccess();
            }else{
                payment.markFailed();
            }
        }catch (Exception e){
            payment.markFailed();
        }

        return payment;

    }
}
