package Cognition_Programs;

public class WaterJug {

	private int waterQuantity = 500;

	// Private static instance variable
	private static WaterJug instance = null;

	// Private constructor to restrict instantiation
	private WaterJug() {}

	// Method to provide the service of giving water
	public int getWater(int quantity) {
		if (quantity > waterQuantity) {
			int available = waterQuantity;
			waterQuantity = 0;
			return available;
		}
		waterQuantity -= quantity;
		return quantity;
	}

	// Public method to return the singleton instance
	public static void main(String[] args) {}

	public static WaterJug getInstance() {
		if (instance == null) {
			instance = new WaterJug();
		}
		return instance;
	}

	// Optional: for checking remaining water
	public int getRemainingWater() {
		return waterQuantity;
	}
}