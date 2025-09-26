package ru.miet.testing;

/**
 * Интерфейс представления (view). Прослойка будет уведомлять view о результате или ошибке.
 */
public interface CalculatorView {
    void showResult(String result);
    void showError(String message);
}
