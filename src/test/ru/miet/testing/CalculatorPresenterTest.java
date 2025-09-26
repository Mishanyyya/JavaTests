package ru.miet.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты поведения прослойки: проверяем что при разных входах вызывается view.showResult/showError
 * и что прослойка корректно переводит ошибки в сообщения.
 */
class CalculatorPresenterTest {

    private Calculator calculator;
    private CalculatorView view;
    private CalculatorPresenter presenter;

    @BeforeEach
    void setUp() {
        calculator = mock(Calculator.class);
        view = mock(CalculatorView.class);
        presenter = new CalculatorPresenter(calculator, view);
    }

    @Test
    void add_validNumbers_showsResult() {
        when(calculator.add(2.0, 3.0)).thenReturn(5.0);

        presenter.onAdd("2", "3");

        verify(view, times(1)).showResult("5");
        verify(view, never()).showError(anyString());
    }

    @Test
    void add_invalidInput_showsError() {
        presenter.onAdd("abc", "3");

        verify(view, never()).showResult(anyString());
        verify(view, times(1)).showError(startsWith("Неверный ввод"));
    }

    @Test
    void divide_byZero_showsDivideByZeroError() {
        // настроим калькулятор так, чтобы при делении выбрасывал ArithmeticException
        when(calculator.divide(10.0, 0.0)).thenThrow(new ArithmeticException("division by zero"));

        presenter.onDivide("10", "0");

        verify(view, never()).showResult(anyString());
        verify(view, times(1)).showError("Деление на ноль.");
    }

    @Test
    void divide_valid_showsFloatingResult() {
        when(calculator.divide(7.0, 2.0)).thenReturn(3.5);

        presenter.onDivide("7", "2");

        verify(view, times(1)).showResult("3.5");
        verify(view, never()).showError(anyString());
    }

    @Test
    void multiply_trimAndComma_parsingWorks() {
        when(calculator.multiply(1.2, 3.4)).thenReturn(4.08);

        presenter.onMultiply(" 1,2 ", "3.4");

        verify(view).showResult("4.08");
        verify(view, never()).showError(anyString());
    }

    @Test
    void constructor_nullArgs_throws() {
        assertThrows(IllegalArgumentException.class, () -> new CalculatorPresenter(null, view));
        assertThrows(IllegalArgumentException.class, () -> new CalculatorPresenter(calculator, null));
    }
}
