import java.util.*;

public class Bank {
    private final String name;
    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int customerSeq = 0, accountSeq = 0;

    public Bank(String name) { this.name = name; }
    public String getName() { return name; }

    public Customer addCustomer(String fullName, String phone) {
        String id = String.format("C%03d", ++customerSeq);
        Customer c = new Customer(id, fullName, phone);
        customers.put(id, c);
        return c;
    }

    public Account openAccount(String customerId, String type, double openingBalance) {
        Customer c = findCustomer(customerId);
        String number = String.format("AC%05d", ++accountSeq);
        Account acc = switch (type.toUpperCase()) {
            case "SAVINGS" -> new SavingsAccount(number, c, openingBalance);
            case "CURRENT" -> new CurrentAccount(number, c, openingBalance);
            default -> throw new IllegalArgumentException("Unknown account type: " + type);
        };
        c.addAccount(acc);
        accounts.put(number, acc);
        return acc;
    }

    public Customer findCustomer(String id) {
        Customer c = customers.get(id.toUpperCase());
        if (c == null) throw new NoSuchElementException("Customer not found: " + id);
        return c;
    }

    public Account findAccount(String number) {
        Account a = accounts.get(number.toUpperCase());
        if (a == null) throw new NoSuchElementException("Account not found: " + number);
        return a;
    }

    public void transfer(String from, String to, double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        Account src = findAccount(from), dst = findAccount(to);
        if (src == dst) throw new IllegalArgumentException("Cannot transfer to the same account.");
        src.transferOut(amount);
        dst.transferIn(amount);
    }

    public void runMonthEnd() { accounts.values().forEach(Account::monthEnd); }

    public Collection<Customer> getCustomers() { return customers.values(); }
    public Collection<Account> getAccounts() { return accounts.values(); }

    public boolean closeAccount(String number) {
        Account a = findAccount(number);
        if (a.getBalance() != 0) return false;
        a.getOwner().getAccounts().remove(a);
        accounts.remove(a.getAccountNumber());
        return true;
    }
}
