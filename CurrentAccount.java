public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(String number, Customer owner, double openingBalance) {
        super(number, owner, openingBalance);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return balance - amount >= -OVERDRAFT_LIMIT;
    }

    @Override
    public void monthEnd() { /* no interest on current accounts */ }

    @Override
    public String getType() { return "CURRENT"; }
}
