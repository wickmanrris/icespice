package Bank;
public class SavingsAccount extends Account
        implements InterestCalculator {

    private final double interestRate = 0.0005;

    @Override
    public double calculateInterest() {
        return balance * interestRate;
    }

    @Override
    public void calculateInterest(Account account) {
        account.deposit(calculateInterest());
    }
}