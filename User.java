// =============================================
// CLASS 2: User.java
// OOP Concept: INHERITANCE (Base/Parent Class)
// Customer is extend karega
// =============================================

public class User {

    protected String name;   // protected = child class bhi access kar sake
    protected String phone;

    // Constructor
    public User(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
