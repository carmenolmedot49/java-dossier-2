package Tickets;

public class UserValidators {
    public static BusinessValidator<User> isLoyaltyMember() {
        return user -> user.loyaltyMember();
    }

    public static BusinessValidator<User> wasActiveLastMonth() {
        return user -> user.activeLastMonth();
    }

    public static BusinessValidator<User> hasEligibleCard() {
        return user -> user.eligibleCard();
    }

    public static BusinessValidator<User> hasLoyaltyPoints() {
        return user -> user.loyaltyPoints() > 0;
    }
}