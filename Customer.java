// =============================================
// CLASS 3: Customer.java
// OOP Concept: INHERITANCE
// User ko extend kiya hai
// =============================================

import java.util.ArrayList;

public class Customer extends User {   // <-- INHERITANCE yahan hai

    private String address;
    private ArrayList<FoodItem> cart = new ArrayList<>();

    // Constructor
    public Customer(String name, String phone, String address) {
        super(name, phone);   // Parent (User) ka constructor call kiya
        this.address = address;
    }

    // Cart mein item add karo
    public void addToCart(FoodItem item) {
        cart.add(item);
        System.out.println(item.getName() + " added to cart!");
    }

    // Getters
    public ArrayList<FoodItem> getCart() {
        return cart;
    }

    public String getAddress() {
        return address;
    }
}
