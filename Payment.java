// =============================================
// CLASS 4: Payment.java
// OOP Concept: ABSTRACTION
// Abstract class — directly object nahi ban sakta
// =============================================

public abstract class Payment {   // <-- ABSTRACTION yahan hai

    protected double amount;

    // Constructor
    public Payment(double amount) {
        this.amount = amount;
    }

    // Abstract method — koi body nahi, child class implement karegi
    public abstract void pay();
}
