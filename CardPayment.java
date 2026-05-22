// =============================================
// CLASS 6: CardPayment.java
// OOP Concept: POLYMORPHISM
// pay() method override kiya — card wala kaam karta hai
// =============================================

public class CardPayment extends Payment {   // <-- POLYMORPHISM yahan hai

    // Constructor
    public CardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("============================");
        System.out.println("Card Payment Successful!");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("============================");
    }
}
