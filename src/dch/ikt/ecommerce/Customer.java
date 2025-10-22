package dch.ikt.ecommerce;

import java.util.ArrayList;

public class Customer extends User {
    private final ArrayList<Order> myOrders = new ArrayList<>();

    public Customer(String name, String email, String password) {
        super(name, email, password, "customer");
    }

    public void addOrder(Order o) { myOrders.add(o); }
    public ArrayList<Order> getOrders() { return myOrders; }
}