package dch.ikt.ecommerce;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private static final ArrayList<User> users = new ArrayList<>();
    private static final ArrayList<Product> products = new ArrayList<>();
    private static final ArrayList<Order> orders = new ArrayList<>();
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();
        mainMenu();
    }

    private static void seedData() {
        users.add(new Customer("Harry Potter", "harry@mail.com", "1234"));
        users.add(new Employee("Admin", "admin@mail.com", "admin"));
        products.add(new Book("Harry Potter", 35.5, 10, "J.K. Rowling"));
        products.add(new Electronics("PlayStation 5", 499.0, 5, "Sony"));
        products.add(new Clothing("T-Shirt", 15.0, 20, "L"));
    }

    private static void mainMenu() {
        System.out.println("=== Simple E-Commerce System ===");
        while (true) {
            System.out.println("\n1) Login as Customer");
            System.out.println("2) Login as Employee");
            System.out.println("0) Exit");
            System.out.print("Choice: ");
            String ch = in.nextLine().trim();
            switch (ch) {
                case "1" -> login("customer");
                case "2" -> login("employee");
                case "0" -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void login(String role) {
        System.out.print("Email: ");
        String email = in.nextLine();
        System.out.print("Password: ");
        String pass = in.nextLine();
        for (User u : users) {
            if (u.getEmail().equals(email) && u.checkPassword(pass) && u.getRole().equals(role)) {
                if (u instanceof Customer c) customerMenu(c);
                if (u instanceof Employee e) employeeMenu(e);
                return;
            }
        }
        System.out.println("Login failed.");
    }

    private static void customerMenu(Customer c) {
        while (true) {
            System.out.println("\n=== Customer Menu ===");
            System.out.println("1) View products");
            System.out.println("2) Place order");
            System.out.println("3) View my orders");
            System.out.println("0) Logout");
            System.out.print("Choice: ");
            String ch = in.nextLine();
            switch (ch) {
                case "1" -> listProducts();
                case "2" -> placeOrder(c);
                case "3" -> listCustomerOrders(c);
                case "0" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void employeeMenu(Employee e) {
        while (true) {
            System.out.println("\n=== Employee Menu ===");
            System.out.println("1) View products");
            System.out.println("2) Add product");
            System.out.println("3) View all orders");
            System.out.println("4) Add new user");
            System.out.println("0) Logout");
            System.out.print("Choice: ");
            String ch = in.nextLine();
            switch (ch) {
                case "1" -> listProducts();
                case "2" -> addProduct();
                case "3" -> listAllOrders();
                case "4" -> addUser();
                case "0" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void listProducts() {
        System.out.println("\n=== Product List ===");
        for (Product p : products) p.displayInfo();
    }

    private static void addProduct() {
        System.out.println("Choose type: 1) Book  2) Electronics  3) Clothing");
        String type = in.nextLine();
        System.out.print("Name: ");
        String name = in.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(in.nextLine());
        System.out.print("Stock: ");
        int stock = Integer.parseInt(in.nextLine());
        switch (type) {
            case "1" -> {
                System.out.print("Author: ");
                String author = in.nextLine();
                products.add(new Book(name, price, stock, author));
            }
            case "2" -> {
                System.out.print("Brand: ");
                String brand = in.nextLine();
                products.add(new Electronics(name, price, stock, brand));
            }
            case "3" -> {
                System.out.print("Size: ");
                String size = in.nextLine();
                products.add(new Clothing(name, price, stock, size));
            }
            default -> System.out.println("Unknown type.");
        }
    }

    private static void addUser() {
        System.out.println("\n=== Add New User ===");
        System.out.print("Enter name: ");
        String name = in.nextLine();
        System.out.print("Enter email: ");
        String email = in.nextLine();
        System.out.print("Enter password: ");
        String password = in.nextLine();
        System.out.print("Choose role (1 - Customer, 2 - Employee): ");
        String role = in.nextLine();
        switch (role) {
            case "1" -> {
                users.add(new Customer(name, email, password));
                System.out.println("New Customer added!");
            }
            case "2" -> {
                users.add(new Employee(name, email, password));
                System.out.println("New Employee added!");
            }
            default -> System.out.println("Unknown role.");
        }
    }

    private static void placeOrder(Customer c) {
        Order order = new Order(c);
        while (true) {
            listProducts();
            System.out.print("Enter product name to add (or 'done'): ");
            String name = in.nextLine();
            if (name.equalsIgnoreCase("done")) break;
            Product found = null;
            for (Product p : products) if (p.getName().equalsIgnoreCase(name)) found = p;
            if (found == null) {
                System.out.println("Product not found.");
                continue;
            }
            System.out.print("Quantity: ");
            int qty = Integer.parseInt(in.nextLine());
            order.addProduct(found, qty);
        }
        if (order.getItems().isEmpty()) {
            System.out.println("Order empty.");
            return;
        }
        orders.add(order);
        c.addOrder(order);
        System.out.println("Order placed successfully!");
        order.printReceipt();
    }

    private static void listAllOrders() {
        System.out.println("\n=== All Orders ===");
        for (Order o : orders) System.out.println(o.summary());
    }

    private static void listCustomerOrders(Customer c) {
        System.out.println("\n=== My Orders ===");
        for (Order o : c.getOrders()) System.out.println(o.summary());
    }
}