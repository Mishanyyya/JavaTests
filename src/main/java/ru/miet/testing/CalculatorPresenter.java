package ru.miet.testing;

/**
 * Прослойка между UI и бизнес-логикой. Принимает строковые входы (как из полей ввода),
 * проверяет/парсит и вызывает Calculator. Всю обработку ошибок переводит в понятные сообщения для View.
 */
public class CalculatorPresenter {

    private final Calculator calculator;
    private final CalculatorView view;

    public CalculatorPresenter(Calculator calculator, CalculatorView view) {
        if (calculator == null) throw new IllegalArgumentException("calculator == null");
        if (view == null) throw new IllegalArgumentException("view == null");
        this.calculator = calculator;
        this.view = view;
    }

    // Пример метода для операции сложения — остальные по аналогии.
    public void onAdd(String aStr, String bStr) {
        try {
            double a = parseInput(aStr);
            double b = parseInput(bStr);
            double res = calculator.add(a, b);
            view.showResult(formatResult(res));
        } catch (InputParseException e) {
            view.showError("Неверный ввод: " + e.getMessage());
        } catch (Exception e) {
            view.showError("Ошибка при вычислении: " + e.getMessage());
        }
    }

    public void onSubtract(String aStr, String bStr) {
        try {
            double a = parseInput(aStr);
            double b = parseInput(bStr);
            double res = calculator.subtract(a, b);
            view.showResult(formatResult(res));
        } catch (InputParseException e) {
            view.showError("Неверный ввод: " + e.getMessage());
        } catch (Exception e) {
            view.showError("Ошибка при вычислении: " + e.getMessage());
        }
    }

    public void onMultiply(String aStr, String bStr) {
        try {
            double a = parseInput(aStr);
            double b = parseInput(bStr);
            double res = calculator.multiply(a, b);
            view.showResult(formatResult(res));
        } catch (InputParseException e) {
            view.showError("Неверный ввод: " + e.getMessage());
        } catch (Exception e) {
            view.showError("Ошибка при вычислении: " + e.getMessage());
        }
    }

    public void onDivide(String aStr, String bStr) {
        try {
            double a = parseInput(aStr);
            double b = parseInput(bStr);
            double res = calculator.divide(a, b);
            view.showResult(formatResult(res));
        } catch (InputParseException e) {
            view.showError("Неверный ввод: " + e.getMessage());
        } catch (ArithmeticException e) {
            view.showError("Деление на ноль.");
        } catch (Exception e) {
            view.showError("Ошибка при вычислении: " + e.getMessage());
        }
    }

    private double parseInput(String s) throws InputParseException {
        if (s == null) throw new InputParseException("пустая строка");
        s = s.trim();
        if (s.isEmpty()) throw new InputParseException("пустая строка");
        try {
            return Double.parseDouble(s.replace(',', '.')); // поддержка запятой
        } catch (NumberFormatException ex) {
            throw new InputParseException("не число: \"" + s + "\"");
        }
    }

    private String formatResult(double d) {
        // убираем лишние нули, но не теряем точность
        if (d == (long) d) {
            return String.format("%d", (long) d);
        } else {
            return String.format("%s", d);
        }
    }

    // Вспомогательное исключение для невалидного ввода
    private static class InputParseException extends Exception {
        public InputParseException(String message) {
            super(message);
        }
    }
}
