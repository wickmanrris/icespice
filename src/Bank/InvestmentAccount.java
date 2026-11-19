package Bank;
public class InvestmentAccount
        extends WithdrawableAccount
        implements InterestCalculator {

    private final double interestRate = 0.05;
    private final double initialDeposit = 500.00;

    @Override
    public double calculateInterest() {
        return balance * interestRate;
    }

    @Override
    public void withdraw(double amount) {

        if(amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
    }

    @Override
    public void calculateInterest(Account account) {
        account.deposit(calculateInterest());
    }
}