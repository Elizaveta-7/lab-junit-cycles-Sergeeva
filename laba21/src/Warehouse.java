public class Warehouse {
    private String productName;
    private int quantity;

    public Warehouse(String productName, int initialQuantity) {
        this.productName = productName;
        this.quantity = initialQuantity;
    }

    public boolean addStock(int amount) {
        if (amount > 0) {
            quantity += amount;
            return true;
        }
        return false;
    }

    public boolean removeStock(int amount) {
        if (amount > 0 && quantity >= amount) {
            quantity -= amount;
            return true;
        }
        return false;
    }

    public int getQuantity() {
        return quantity;
    }
}

