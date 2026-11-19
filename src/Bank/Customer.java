package Bank;

public class Customer {

    private String customerID;
    private String firstName;
    private String lastName;
    private String accountType;
    private double balance;

    private static final double OVERDRAFT_LIMIT = -1000.0;

    public Customer(String customerID,
                    String firstName,
                    String lastName,
                    String accountType) {

        this.customerID = customerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountType = accountType;
        this.balance = 0;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if(amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {

        // Savings accounts cannot withdraw
        if(accountType.equals("Savings Account")) {
            return false;
        }

        // Invalid amount
        if(amount <= 0) {
            return false;
        }

        // Check overdraft limit
        if(balance - amount < OVERDRAFT_LIMIT) {
            return false;
        }

        balance -= amount;
        return true;
    }
}