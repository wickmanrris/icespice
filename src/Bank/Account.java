package Bank;
public abstract class Account {

    protected String accountNumber;
    protected double balance;
    protected String branch;

    public void deposit(double amount) {
        balance += amount;
    }

    public double getBalance() {
        return balance;
    }

    public abstract double calculateInterest();
}