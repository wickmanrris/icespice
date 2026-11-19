package Bank;

public class Transaction {

    private String transactionID;
    private String customerID;
    private String date;
    private String type;
    private double amount;
    private String description;

    public Transaction(String transactionID,
                       String customerID,
                       String date,
                       String type,
                       double amount,
                       String description) {

        this.transactionID = transactionID;
        this.customerID = customerID;
        this.date = date;
        this.type = type;
        this.amount = amount;
        this.description = description;
    }

    public String getTransactionID() {
        return transactionID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getDate() {
        return date;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }
}
