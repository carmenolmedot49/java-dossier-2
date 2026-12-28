package Tickets;

public class PricingStrategies {

    // Sin descuento (100% del precio base)
    public static PricingStrategy<Ticket, Double> traditional() {
        return ticket -> ticket.getBasePrice();
    }

    // 15% de descuento (paga el 85%)
    public static PricingStrategy<Ticket, Double> combo() {
        return ticket -> ticket.getBasePrice() * 0.85;
    }

    // 25% de descuento (paga el 75%)
    public static PricingStrategy<Ticket, Double> vipClub() {
        return ticket -> ticket.getBasePrice() * 0.75;
    }

    // 40% de descuento (paga el 60%)
    public static PricingStrategy<Ticket, Double> loyaltyPoints() {
        return ticket -> ticket.getBasePrice() * 0.60;
    }
}