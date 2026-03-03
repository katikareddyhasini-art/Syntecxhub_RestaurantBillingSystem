import service.BillingService;
import util.ReceiptPrinter;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BillingService billingService = new BillingService();

        // Default Menu
        billingService.addMenuItem("Burger", 120);
        billingService.addMenuItem("Pizza", 250);
        billingService.addMenuItem("Pasta", 180);
        billingService.addMenuItem("Coffee", 80);

        int choice;

        do {
            billingService.displayMenu();
            System.out.println("Select item number (0 to finish): ");
            choice = sc.nextInt();

            if (choice > 0) {
                System.out.print("Enter quantity: ");
                int quantity = sc.nextInt();
                billingService.addOrder(choice - 1, quantity);
            }

        } while (choice != 0);

        double subtotal = billingService.calculateSubtotal();
        double tax = billingService.calculateTax();
        double total = billingService.calculateTotal();

        ReceiptPrinter.printReceipt(
                billingService.getOrderList(),
                subtotal,
                tax,
                total
        );

        sc.close();
    }
}