package inventory.entity;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Item {

    private static int counter=1;
    private int itemId;
    private String name;
    private double price;
    private String category;
    private String supplier;
    private int stockLevel;
    private Date updatedDate;

    public Item() {
    }

    public Item(String name, double price, String category, String supplier, int stockLevel) {
        this.itemId = counter++;
        this.name = name;
        this.price = price;
        this.category = category;
        this.supplier = supplier;
        this.stockLevel = stockLevel;
        this.updatedDate=new Date();
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Item.counter = counter;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

        public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    @Override
    public String toString() {
        return "Item[" +
                "itemId=" + itemId +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", supplier='" + supplier + '\'' +
                ", stockLevel=" + stockLevel +
                ", updatedDate=" + updatedDate +
                ']';
    }
}
