package Tickets;

public class User {
    private final boolean loyaltyMember;
    private final boolean activeLastMonth;
    private final boolean eligibleCard;
    private final int loyaltyPoints;

    public User(boolean loyaltyMember, boolean activeLastMonth, boolean eligibleCard, int loyaltyPoints) {
        this.loyaltyMember = loyaltyMember;
        this.activeLastMonth = activeLastMonth;
        this.eligibleCard = eligibleCard;
        this.loyaltyPoints = loyaltyPoints;
    }

    public boolean loyaltyMember()   { return loyaltyMember; }
    public boolean activeLastMonth() { return activeLastMonth; }
    public boolean eligibleCard()    { return eligibleCard; }
    public int loyaltyPoints()       { return loyaltyPoints; }
}