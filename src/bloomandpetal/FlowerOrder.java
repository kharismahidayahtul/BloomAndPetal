package bloomandpetal;

public class FlowerOrder {
    private String id, customer, flowerName, orderDate, status;
    private int quantity;
    private double total;

    public FlowerOrder(String id, String customer, String flowerName, String orderDate, String status, int quantity, double total) {
        this.id = id;
        this.customer = customer;
        this.flowerName = flowerName;
        this.orderDate = orderDate;
        this.status = status;
        this.quantity = quantity;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getFlowerName() {
        return flowerName;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String getStatus() {
        return status;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return total;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public void setFlowerName(String flowerName) {
        this.flowerName = flowerName;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
