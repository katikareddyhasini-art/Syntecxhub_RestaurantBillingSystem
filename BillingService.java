package service;

import model.MenuItem;
import model.OrderItem;

import java.util.ArrayList;
import java.util.List;

public class BillingService {

    private List<MenuItem> menu = new ArrayList<>();
    private List<OrderItem> orderList = new ArrayList<>();
    private final double GST = 0.05; // 5% GST

    public void addMenuItem(String name, double price) {
        menu.add(new MenuItem(name, price));
    }

    public void displayMenu() {
        System.out.println("\n------ MENU ------");
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i).getName() 
                    + " - ₹" + menu.get(i).getPrice());
        }
    }

    public void addOrder(int itemIndex, int quantity) {
        if (itemIndex >= 0 && itemIndex < menu.size()) {
            orderList.add(new OrderItem(menu.get(itemIndex), quantity));
        } else {
            System.out.println("Invalid item selection!");
        }
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (OrderItem item : orderList) {
            subtotal += item.getTotalPrice();
        }
        return subtotal;
    }

    public double calculateTax() {
        return calculateSubtotal() * GST;
    }

    public double calculateTotal() {
        return calculateSubtotal() + calculateTax();
    }

    public List<OrderItem> getOrderList() {
        return orderList;
    }
}