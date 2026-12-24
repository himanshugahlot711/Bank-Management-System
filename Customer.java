import java.util.ArrayList;
import java.util.List;

public class Customer {
    private final String id;
    private String name;
    private String phone;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public List<Account> getAccounts() { return accounts; }
    public void addAccount(Account a) { accounts.add(a); }

    @Override
    public String toString() {
        return String.format("Customer[%s] %s (%s) - %d account(s)", id, name, phone, accounts.size());
    }
}
