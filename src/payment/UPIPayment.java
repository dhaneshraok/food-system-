package payment;

public class UPIPayment implements PaymentStrategy{
    private String upiId;

    public UPIPayment(String upiId){
        this.upiId=upiId;
    }

    public boolean pay(double amount){
        System.out.print("Procession UPI");
        return true;
    }
}
