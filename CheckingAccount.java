
package bankaccountmanagementsystem;

public class CheckingAccount extends Account {
    private final double overdraftLimit = 500;

    public CheckingAccount(String accountNumber, String holder, double balance) {
        super(accountNumber, holder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Checking Withdrawal: $" + amount);
        } else {
            throw new IllegalArgumentException("Overdraft limit exceeded or invalid amount.");
        }
    }

    @Override
    public void calculateInterest() {
        // No interest for checking
    }
}