import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Abstract base class: encapsulates common account behaviour. */
public abstract class Account {
    private final String accountNumber;
    private final Customer owner;
    protected double balance;
    private final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNumber, Customer owner, double openingBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public Customer getOwner() { return owner; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return Collections.unmodifiableList(history); }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive.");
        balance += amount;
        record(Transaction.Type.DEPOSIT, amount);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal must be positive.");
        if (!canWithdraw(amount))
            throw new InsufficientFundsException("Withdrawal denied for account " + accountNumber);
        balance -= amount;
        record(Transaction.Type.WITHDRAWAL, amount);
    }

    /** Used by Bank.transfer so history shows transfers, not plain deposit/withdraw. */
    void transferOut(double amount) throws InsufficientFundsException {
        if (!canWithdraw(amount))
            throw new InsufficientFundsException("Insufficient funds for transfer.");
        balance -= amount;
        record(Transaction.Type.TRANSFER_OUT, amount);
    }

    void transferIn(double amount) {
        balance += amount;
        record(Transaction.Type.TRANSFER_IN, amount);
    }

    protected void record(Transaction.Type type, double amount) {
        history.add(new Transaction(type, amount, balance));
    }

    /** Polymorphism: each account type defines its own withdrawal rule. */
    protected abstract boolean canWithdraw(double amount);

    /** Polymorphism: each account type defines its own month-end action. */
    public abstract void monthEnd();

    public abstract String getType();

    @Override
    public String toString() {
        return String.format("%s | %s | Owner: %s | Balance: %.2f",
                getType(), accountNumber, owner.getName(), balance);
    }
}
