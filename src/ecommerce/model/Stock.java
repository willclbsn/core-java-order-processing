package ecommerce.model;

public class Stock {
    private int inStock;
    private int delivered;

    public Stock(int inStock) {
        this.inStock = inStock;
    }

    public int getInStock() {
        return inStock;
    }

    public void stockUpdate(int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity.");
            return;
        }
        do {
            delivered++;
            inStock--;
            System.out.println(delivered + " unit(s) delivered. In stock: " + inStock);
        } while (delivered < quantity);
    }
}