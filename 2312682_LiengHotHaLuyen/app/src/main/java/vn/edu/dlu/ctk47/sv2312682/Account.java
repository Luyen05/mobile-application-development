package vn.edu.dlu.ctk47.sv2312682;

public class Account {
    private int accId;
    private String accName;
    private double balance;

    public Account() {}

    public Account(int accId, String accName, double balance) {
        this.accId = accId;
        this.accName = accName;
        this.balance = balance;
    }

    public int getAccId() { return accId; }
    public void setAccId(int accId) { this.accId = accId; }

    public String getAccName() { return accName; }
    public void setAccName(String accName) { this.accName = accName; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() { return accName; }
}
