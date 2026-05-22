// =============================================
// CLASS 1: FoodItem.java
// OOP Concept: ENCAPSULATION
// Private fields + Getters
// =============================================

public class FoodItem {

    private String name;    // private = bahar se direct access nahi
    private double price;

    // Constructor
    public FoodItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Getters — data safely bahar dete hain
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Item print karne ke liye
    public String toString() {
        return name + " - Rs." + price;
    }
}
