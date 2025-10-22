package dch.ikt.ecommerce;

public class Clothing extends Product {
    private String size;

    public Clothing(String name, double price, int stock, String size) {
        super(name, price, stock);
        this.size = size;
    }

    @Override
    public void displayInfo() {
        System.out.printf("[Clothing] %s size %s – $%.2f (%d in stock)%n",
                getName(), size, getPrice(), getStockQuantity());
    }
}