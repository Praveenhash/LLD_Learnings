
import java.util.*;
import java.sql.Timestamp;
class Transaction{
    private String transactionId;
    private String customerId;
    private double amount;
    private String currency;
    private int notes;
    private Timestamp timeStamp;

    private Transaction(Builder builder){
        this.transactionId = builder.transactionId;
        this.customerId = builder.customerId;
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.notes = builder.notes;
        this.timeStamp = builder.timeStamp;
    }

    public String toString(){
        return "[   TransactionId: "+transactionId+" \n    CustomerId: "+customerId+"\n    Amount: $"+amount+"\n    Currency: "+currency+
                "\n    Notes: "+notes+"\n    TimeStamp: "+timeStamp+"  ]";
    }
    public double getAmount(){
        return amount;
    }

    public static class Builder{
        private String transactionId;
        private String customerId;
        private double amount;
        private String currency;
        private int notes;
        private Timestamp timeStamp;

        public Builder(String transactionId, String customerId, double amount){
            this.transactionId = transactionId;
            this.customerId = customerId;
            this.amount = amount;
        }

        public Builder setCurrency(String currency){
            this.currency = currency;
            return this;
        }
        public Builder setNotes(int notes){
            this.notes = notes;
            return this;
        }
        public Builder setTimeStamp(Timestamp timeStamp){
            this.timeStamp = timeStamp;
            return this;
        }

        public Transaction build(){
            return new Transaction(this);
        }
    }
}

// class Main {
//     public static void main(String[] args) {
//       Transaction tnx = new Transaction.Builder("TXN-ORD-77623", "CUST-9921-X", 5460.56).setCurrency("INR").setTimeStamp(new Timestamp(System.currentTimeMillis())).setNotes(14).build();
//       System.out.println(tnx.toString());
//     }
// }