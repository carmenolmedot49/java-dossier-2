package Tickets;

public class Ticket {
    private final double basePrice;

    public Ticket(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getBasePrice() {
        return basePrice;
    }
}