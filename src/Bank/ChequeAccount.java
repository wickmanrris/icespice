package Bank;
public class ChequeAccount
        extends WithdrawableAccount
        implements InterestCalculator {

    @Override
    public void withdraw(double amount) {

        if(amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    @Override
    public double calculateInterest() {
        return 0;
    }

    @Override
    public void calculateInterest(Account account) {
    }
}