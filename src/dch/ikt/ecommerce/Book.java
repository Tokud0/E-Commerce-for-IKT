package dch.ikt.ecommerce;

public class Book extends Product {
    private String author;

    public Book(String name, double price, int stock, String author) {
        super(name, price, stock);
        this.author = author;
    }

    @Override
    public void displayInfo() {
        System.out.printf("[Book] %s by %s – $%.2f (%d in stock)%n",
                getName(), author, getPrice(), getStockQuantity());
    }
}