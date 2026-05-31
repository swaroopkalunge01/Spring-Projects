package Java_Kunal.simpleprograms;

public class WaterJug {
    private int waterQuantity = 500;
    private static WaterJug instance = null;  // Singleton instance
    
    // Private constructor to prevent external instantiation
    private WaterJug() {}
    
    // Method to get the singleton instance
    public static WaterJug getInstance() {
        if (instance == null) {
            instance = new WaterJug();
        }
        return instance;
    }
    
    // Method to get water from the jug
    public int getWater(int quantity) {
        if (quantity <= 0) {
            return 0;  // Can't request zero or negative water
        }
        
        if (quantity > waterQuantity) {
            int actualAmount = waterQuantity;  // Give only what's left
            waterQuantity = 0;
            return actualAmount;
        }
        
        waterQuantity -= quantity;
        return quantity;
    }
    
    // Method to check remaining water
    public int getRemainingWater() {
        return waterQuantity;
    }
    
    // Method to refill the jug
    public void refill(int amount) {
        if (amount > 0) {
            waterQuantity += amount;
        }
    }
}

