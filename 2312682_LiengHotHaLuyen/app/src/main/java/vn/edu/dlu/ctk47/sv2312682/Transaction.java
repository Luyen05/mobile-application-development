package vn.edu.dlu.ctk47.sv2312682;

public class Transaction {
    private int transId;
    private double amount;
    private String date;
    private int catId;
    private int accId;

    // Extra fields from JOIN
    private String catName;
    private int catType; // 0: Chi, 1: Thu
    private String accName;

    public Transaction() {}

    public Transaction(double amount, String date, int catId, int accId) {
        this.amount = amount;
        this.date = date;
        this.catId = catId;
        this.accId = accId;
    }

    public int getTransId() { return transId; }
    public void setTransId(int transId) { this.transId = transId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public int getCatId() { return catId; }
    public void setCatId(int catId) { this.catId = catId; }

    public int getAccId() { return accId; }
    public void setAccId(int accId) { this.accId = accId; }

    public String getCatName() { return catName; }
    public void setCatName(String catName) { this.catName = catName; }

    public int getCatType() { return catType; }
    public void setCatType(int catType) { this.catType = catType; }

    public String getAccName() { return accName; }
    public void setAccName(String accName) { this.accName = accName; }
}
