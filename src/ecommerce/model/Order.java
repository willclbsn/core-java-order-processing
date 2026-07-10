package ecommerce.model;

public class Order {
    private final Client client;
    private final Product product;
    private int quantity;
    private int installments;

    public Order(Client client, Product product, int quantity, int installments) {
        this.client = client;
        this.product = product;
        this.quantity = quantity;
        this.installments = installments;
    }

    public Client getClient() {
        return client;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getInstallments() {
        return installments;
    }

    public void setQuantity(int quantity) {
            this.quantity = quantity;
    }

    public void setInstallments(int installments) {
            this.installments = installments;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    public double getDiscount() {
        if (client.isPremium() && quantity > 3) {
            return getSubtotal() * 0.15;
        } else if (client.isPremium()) {
            return getSubtotal() * 0.10;
        } else {
            return 0;
        }
    }

    public double getTotal() {
        return getSubtotal() - getDiscount();
    }
}