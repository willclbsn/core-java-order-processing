package ecommerce.model;

public class Delivery {
    private int days;

    public Delivery(int days) {
        this.days = days;
    }

    public void countdown() {
        for (int countdown = days; countdown >= 1; countdown--) {
            System.out.println(countdown + " day(s) remaining.");
        }
        System.out.println("Delivered!");
    }
}