package Tickets;

@FunctionalInterface
public interface BusinessValidator<T> {
    boolean validate(T value);
}