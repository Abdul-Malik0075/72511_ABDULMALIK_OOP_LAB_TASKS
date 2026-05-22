// =============================================
// CLASS 9: Main.java
// Program ka entry point — yahan se sab chalta hai
// =============================================

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("   FOOD DELIVERY SYSTEM");
        System.out.println("================================");

        // ── Step 1: Menu items banao (FoodItem objects) ──
        FoodItem[] menu = {
            new FoodItem("Biryani",  250),
            new FoodItem("Burger",   180),
            new FoodItem("Pizza",    350),
            new FoodItem("Shawarma", 150),
            new FoodItem("Karahi",   400),
        };

        // ── Step 2: Customer info lo ──
        System.out.print("Enter your name    : ");
        String name = sc.nextLine();

        System.out.print("Enter phone number : ");
        String phone = sc.nextLine();

        System.out.print("Enter address      : ");
        String address = sc.nextLine();

        // Customer object banao — Inheritance use ho raha hai
        Customer customer = new Customer(name, phone, address);

        // ── Step 3: Menu dikhao, items cart mein daalo ──
        boolean ordering = true;

        while (ordering) {
            System.out.println("\n-------- MENU --------");
            for (int i = 0; i < menu.length; i++) {
                System.out.println((i + 1) + ". " + menu[i]);
            }
            System.out.println("0. Checkout");
            System.out.print("Your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 0) {
                    ordering = false;   // checkout karo
                } else if (choice >= 1 && choice <= menu.length) {
                    customer.addToCart(menu[choice - 1]);
                } else {
                    System.out.println("Invalid! Please enter 0 to " + menu.length);
                }

            } catch (NumberFormatException e) {
                // Exception Handling — agar number ki jagah letter diya
                System.out.println("Please enter a valid number!");
            }
        }

        // ── Step 4: Checkout ──
        try {
            // Agar cart empty hai to custom exception throw karo
            if (customer.getCart().isEmpty()) {
                throw new InvalidOrderException("Cart is empty! Please add items first.");
            }

            // Bill calculate karo
            double total = 0;
            System.out.println("\n====== ORDER SUMMARY ======");
            System.out.println("Customer : " + customer.getName());
            System.out.println("Address  : " + customer.getAddress());
            System.out.println("Items:");
            for (FoodItem item : customer.getCart()) {
                System.out.println("   - " + item);
                total += item.getPrice();
            }
            System.out.println("Total Bill: Rs." + total);
            System.out.println("===========================");

            // ── Step 5: Payment method chuno ──
            System.out.println("\nSelect Payment Method:");
            System.out.println("1. Cash");
            System.out.println("2. Card");
            System.out.print("Choice: ");

            int payChoice = Integer.parseInt(sc.nextLine());

            // Polymorphism — same type (Payment), alag objects
            Payment payment;
            String paymentType;

            if (payChoice == 1) {
                payment = new CashPayment(total);
                paymentType = "Cash";
            } else {
                payment = new CardPayment(total);
                paymentType = "Card";
            }

            payment.pay();   // Polymorphism — alag alag kaam karega

            // ── Step 6: File mein save karo ──
            FileHandler.saveOrder(customer.getName(), total, paymentType);

        } catch (InvalidOrderException e) {
            // Custom exception pakdi
            System.out.println("\nORDER ERROR: " + e.getMessage());

        } catch (NumberFormatException e) {
            // Payment choice mein wrong input
            System.out.println("Invalid payment input!");
        }

        // ── Step 7: Past orders dikhao ──
        System.out.print("\nView past orders? (1=Yes / 0=No): ");
        try {
            int view = Integer.parseInt(sc.nextLine());
            if (view == 1) {
                FileHandler.loadOrders();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }

        System.out.println("\nThank you for using Food Delivery System!");
        sc.close();
    }
}
