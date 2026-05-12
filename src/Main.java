import java.util.*;
import java.sql.Timestamp;

interface IPaymentMethod{
    void processPayment(double amount);
}
class UpiPayment implements IPaymentMethod{
    public void processPayment(double amount){
        System.out.println("Payment has been processed for $"+amount+" through UPI");
    }
}
class CreditCard implements IPaymentMethod{
    public void processPayment(double amount){
        System.out.println("Payment has been processed for $"+amount+" through CreditCard");
    }
}
class Netbank implements IPaymentMethod{
    public void processPayment(double amount){
        System.out.println("Payment has been processed for $"+amount+" through Netbanking");
    }
}
interface IPaymentMethodStrategy{
    IPaymentMethod createPaymentMethod();
}
class UpiPaymentStrategy implements IPaymentMethodStrategy{
    public IPaymentMethod createPaymentMethod(){
        return new UpiPayment();
    }
}
class CreditCardPaymentStrategy implements IPaymentMethodStrategy{
    public IPaymentMethod createPaymentMethod(){
        return new CreditCard();
    }
}
class NetbankCardPaymentStrategy implements IPaymentMethodStrategy{
    public IPaymentMethod createPaymentMethod(){
        return new Netbank();
    }
}
class PaymentService{
    IPaymentMethodStrategy paymentStrategy;
    public PaymentService(IPaymentMethodStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }
    public void pay(double amount){
        IPaymentMethod method = paymentStrategy.createPaymentMethod();
        method.processPayment(amount);
    }
}

public class Main {
    public static void main(String[] args) {

        PaymentService service = new PaymentService(new UpiPaymentStrategy());
        System.out.println("Transaction Details:");
        Transaction tnx = new Transaction.Builder("TXN-ORD-77623", "CUST-9921-X", 12500.56).setCurrency("INR").setTimeStamp(new Timestamp(System.currentTimeMillis())).setNotes(14).build();
        System.out.println(tnx.toString());

        System.out.println("\n");

        System.out.println("Payment Details:");
        service.pay(tnx.getAmount());

        System.out.println("\n");

        //UserLog user = new UserLog("Praveen");
        PaymentLog payment = new PaymentLog(tnx);

        System.out.println("Log Details:");
        // Logging details about logs
        //user.log();
        payment.log();

        // Confirmation for single object
        TransactionLogger log1 = TransactionLogger.getInstance();
        TransactionLogger log2 = TransactionLogger.getInstance();
        System.out.println(log1 == log2);

    }
}