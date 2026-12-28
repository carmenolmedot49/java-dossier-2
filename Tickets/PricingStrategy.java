package Tickets;

@FunctionalInterface
public interface PricingStrategy<T, R> {

    R calculate(T input);
}