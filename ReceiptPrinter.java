package util;

import model.OrderItem;
import java.util.List;

public class ReceiptPrinter {

    public static void printReceipt(List<OrderItem> orderList, double subtotal, double tax, double total) {
        System.out.println("\n======= RECEIPT =======");
        for (OrderItem item : orderList) {
            System.out.println(item.getItem().getName() +
                    " x " + item.getQuantity() +
                    " = ₹" + item.getTotalPrice());
        }
        System.out.println("------------------------");
        System.out.println("Subtotal: ₹" + subtotal);
        System.out.println("GST (5%): ₹" + tax);
        System.out.println("Total: ₹" + total);
        System.out.println("========================");
    }
}