package foodchain.model;

public class MenuItem {

    private int itemId;
    private String itemName;
    private double price;
    private int stock;

    public MenuItem(int itemId, String itemName, double price, int stock) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.stock = stock;
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void reduceStock() {
        if(stock > 0) {
            stock--;
        }
    }

    public String toString() {
        return itemId + " - " + itemName + " : ₹" + price + " (Stock: " + stock + ")";
    }
}