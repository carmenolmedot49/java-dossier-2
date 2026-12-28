package Tickets;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        User user = new User(false, true, true, 500);


        Ticket ticket = new Ticket(100.0);

        // El portero: lista de reglas que se deben cumplir
        List<BusinessValidator<User>> vipRules = List.of(
                UserValidators.isLoyaltyMember(),
                UserValidators.wasActiveLastMonth(),
                UserValidators.hasEligibleCard()
        );

        // ¿Pasa todas las validaciones?
        boolean aplicaVip = vipRules.stream().allMatch(rule -> rule.validate(user));

        // Si pasa el Validator, aplicamos la Strategy correspondiente
        PricingStrategy<Ticket, Double> strategy = aplicaVip
                ? PricingStrategies.vipClub()
                : PricingStrategies.traditional();

        double finalPrice = strategy.calculate(ticket);
        System.out.println("¿Aplica VIP?: " + aplicaVip);
        System.out.println("Precio final: " + finalPrice + " €");


        // Validación de un NO usuario

        try {
            // Validamos con UserExValidator
            UserExValidator.validateLoyaltyMember(user);

            // Si pasa la validación, seguimos con la estrategia de precio
            PricingStrategy<Ticket, Double> estrategia = PricingStrategies.loyaltyPoints();
            System.out.println("Precio final: " + estrategia.calculate(ticket) + " €");

        } catch (UserExValidator.NotLoyaltyMemberException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }
}