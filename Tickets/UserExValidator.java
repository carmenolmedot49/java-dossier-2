package Tickets;

public class UserExValidator {

    public static void validateLoyaltyMember(User user) {
        if (!user.loyaltyMember()) {
            throw new NotLoyaltyMemberException("El usuario no es un loyalty member.");
        }
    }


    public static class NotLoyaltyMemberException extends RuntimeException {
        public NotLoyaltyMemberException(String message) {
            super(message);
        }
    }
}