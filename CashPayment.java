// =============================================
// CLASS 5: CashPayment.java
// OOP Concept: POLYMORPHISM
// pay() method override kiya — cash wala kaam karta hai
// =============================================

public class CashPayment extends Payment {   // <-- POLYMORPHISM yahan hai

    // Constructor
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("============================");
        System.out.println("Cash Payment Successful!");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("============================");
    }
}
