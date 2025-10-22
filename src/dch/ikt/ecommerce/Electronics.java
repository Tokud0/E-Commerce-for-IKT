package dch.ikt.ecommerce;

public class Electronics extends Product {
    private String brand;

    public Electronics(String name, double price, int stock, String brand) {
        super(name, price, stock);
        this.brand = brand;
    }

    @Override
    public void displayInfo() {
        System.out.printf("[Electronics] %s (%s) – $%.2f (%d in stock)%n",
                getName(), brand, getPrice(), getStockQuantity());
    }
}