package vn.edu.dlu.ctk47.sv2312682;

public class Category {
    private int catId;
    private String name;
    private int type; // 0: Chi, 1: Thu

    public Category() {}

    public Category(int catId, String name, int type) {
        this.catId = catId;
        this.name = name;
        this.type = type;
    }

    public int getCatId() { return catId; }
    public void setCatId(int catId) { this.catId = catId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getType() { return type; }
    public void setType(int type) { this.type = type; }

    @Override
    public String toString() { return name; }
}
