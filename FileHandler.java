// =============================================
// CLASS 8: FileHandler.java
// OOP Concept: FILE HANDLING
// Orders ko file mein save aur load karta hai
// =============================================

import java.io.*;

public class FileHandler {

    // Order ko orders.txt mein save karo
    public static void saveOrder(String customerName, double total, String paymentType) {
        try {
            FileWriter fw = new FileWriter("orders.txt", true);  // true = append mode
            fw.write("-----------------------------\n");
            fw.write("Customer : " + customerName + "\n");
            fw.write("Total    : Rs." + total + "\n");
            fw.write("Payment  : " + paymentType + "\n");
            fw.write("-----------------------------\n");
            fw.close();
            System.out.println("Order saved to orders.txt!");

        } catch (IOException e) {
            System.out.println("File save error: " + e.getMessage());
        }
    }

    // orders.txt se past orders padhna
    public static void loadOrders() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("orders.txt"));
            String line;
            System.out.println("\n===== PAST ORDERS =====");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

        } catch (FileNotFoundException e) {
            System.out.println("No past orders found.");
        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }
    }
}
