package ru.miet.testing;

/**
 * Простейший интерфейс калькулятора — бизнес-логика.
 */
public interface Calculator {
    double add(double a, double b);
    double subtract(double a, double b);
    double multiply(double a, double b);
    double divide(double a, double b) throws ArithmeticException;
}
