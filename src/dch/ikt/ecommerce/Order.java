package dch.ikt.ecommerce;

import java.util.ArrayList;

public class Order {
    private static int nextId = 1000;
    private final int orderId;
    private final Customer customer;
    private final ArrayList<OrderItem> items = new ArrayList<>();

    public Order(Customer customer) {
        this.customer = customer;
        this.orderId = nextId++;
    }

    public void addProduct(Product p, int qty) {
        if (p.getStockQuantity() >= qty) {
            items.add(new OrderItem(p, qty));
            p.reduceStock(qty);
        } else {
            System.out.println("Not enough stock for " + p.getName());
        }
    }

    public ArrayList<OrderItem> getItems() { return items; }

    public double totalAmount() {
        double sum = 0;
        for (OrderItem item : items)
            sum += item.getProduct().getPrice() * item.getQuantity();
        return sum;
    }

    public void printReceipt() {
        System.out.println("\n--- Receipt ---");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        for (OrderItem item : items) {
            System.out.printf("- %s x%d: $%.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getPrice() * item.getQuantity());
        }
        System.out.printf("Total: $%.2f%n", totalAmount());
        System.out.println("---------------\n");
    }

    public String summary() {
        int totalQty = 0;
        for (OrderItem item : items) totalQty += item.getQuantity();
        return "Order#" + orderId + " | " + customer.getName() +
                " | " + totalQty + " items | Total $" + totalAmount();
    }
}