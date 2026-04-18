abstract class Payment{
    private double cash;

    public Payment(double cash){
        this.cash = cash;
    }
    public double getCash(){
        return cash;
    }
    abstract void processPayment();
}

class CreditCardPayment extends Payment{
    private String cardNumber;
    public CreditCardPayment(double cash, String cardNumber){
        super(cash);
        this.cardNumber = cardNumber;
    }
    @Override
    void processPayment() {
        System.out.println("Processing Credit Card Payment");
        System.out.println("Card Number: " + cardNumber);
        System.out.println("Amount Paid: Rs." + getCash());
    }
}

class UPIPayment extends Payment{
    private String upiId;

    public UPIPayment(double cash, String upiId){
        super(cash);
        this.upiId = upiId;
    }

    @Override
    void processPayment(){
        System.out.println("Processing UPI Payment");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount Paid: Rs." + getCash());
    }
}

public class PaymentSystem{
    public static void main(String[] args){
        Payment pmt1 = new CreditCardPayment(2500, "1234-5678-9012");
        Payment pmt2 = new UPIPayment(1200, "name@bank");
        pmt1.processPayment();
        pmt2.processPayment();
    }
}