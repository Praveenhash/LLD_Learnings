class TransactionLogger {

    private TransactionLogger(){

    }

    private static class GetLogger{
        private static final TransactionLogger INSTANCE = new TransactionLogger();
    }

    public static TransactionLogger getInstance(){
        return GetLogger.INSTANCE;
    }
    public void log(String message){
        System.out.println("Log: "+message);
    }
}
// class UserLog{
//   private String userName;

//   private static final TransactionLogger logger = TransactionLogger.getInstance();

//   public UserLog(String userName){
//     this.userName = userName;
//   }

//   public void log(){
//     logger.log("Creating user: "+userName);
//     logger.log("User created successfully");
//   }
// }
class PaymentLog{
    private static final TransactionLogger logger = TransactionLogger.getInstance();
    private double amount;

    public PaymentLog(Transaction transaction){
        this.amount = transaction.getAmount();
    }

    public void log(){
        logger.log("Processing payment for amount $:"+amount);
        logger.log("Payment has been processed successfully");
        logger.log("Transaction Success");
    }
}