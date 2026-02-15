package inventory.entity;

public class Order {
    private static int counter=1;
    private int orderid;
    private int itemid;
    private int quantity;
    private double foodPrice;
    private double totalPrice;
    public String status="active";

    public Order( int itemid, int quantity, double foodPrice, double totalPrice) {
        this.orderid = counter++;
        this.itemid = itemid;
        this.quantity = quantity;
        this.foodPrice = foodPrice;
        this.totalPrice = totalPrice;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Order.counter = counter;
    }

    public int getOrderid() {
        return orderid;
    }

    public void setOrderid(int orderid) {
        this.orderid = orderid;
    }

    public int getItemid() {
        return itemid;
    }

    public void setItemid(int itemid) {
        this.itemid = itemid;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getFoodPrice() {
        return foodPrice;
    }

    public void setFoodPrice(double foodPrice) {
        this.foodPrice = foodPrice;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order[" +
                "orderid=" + orderid +
                ", itemid=" + itemid +
                ", quantity=" + quantity +
                ", foodPrice=" + foodPrice +
                ", totalPrice=" + totalPrice +
                ", status='" + status + '\'' +
                ']';
    }
}
