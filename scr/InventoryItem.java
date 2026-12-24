public class InventoryItem {
    private int itemId;
    private String itemName;
    private int stockQuantity;
    private int maxStockCapacity;
    private static int idGenerator = 1;

    public InventoryItem() {
        itemId = idGenerator++;
        itemName = "Unknown";
        stockQuantity = 0;
        maxStockCapacity = 100;
    }

    public InventoryItem(String itemName, int stockQuantity, int maxStockCapacity) {
        this();
        setItemName(itemName);
        setMaxStockCapacity(maxStockCapacity);
        this.stockQuantity = 0;
        if (stockQuantity >= 0 && stockQuantity <= this.maxStockCapacity) {
            this.stockQuantity = stockQuantity;
        }
    }

    public int getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getMaxStockCapacity() {
        return maxStockCapacity;
    }

    public void setItemName(String value) {
        if (value != null && !value.trim().isEmpty()) {
            this.itemName = value;
        }
    }

    public void setMaxStockCapacity(int value) {
        if (value > 0 && value >= stockQuantity) {
            maxStockCapacity = value;
        }
    }
    private boolean isValidQuantity(int amount) {
        return amount > 0;
    }
    public boolean restock(int amount) {
        if (!isValidQuantity(amount) || amount > maxStockCapacity - stockQuantity) {
            return false;
        }
        stockQuantity += amount;
        return true;
    }

    public boolean sell(int amount) {
        if (!isValidQuantity(amount) || amount > stockQuantity) {
            return false;
        }
        stockQuantity -= amount;
        return true;
    }
    @Override
    public String toString() {
        return "ID: " + itemId
                + ", Name: " + itemName
                + ", State: " + stockQuantity
                + ", Limit: " + maxStockCapacity;
    }

}
