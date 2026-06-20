package ru.vtv.calculator;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;

import static java.lang.String.format;
import static org.assertj.core.api.Assertions.assertThat;
import static ru.vtv.calculator.Calculator.*;

@Slf4j
public class StepDefinitions {

    private double firstNumber;
    private double secondNumber;
    private int exponent;
    private double result;
    private Throwable capturedException;

    @Given("я открыл калькулятор")
    public void openCalculator() {
        log.info("Калькулятор открыт");
    }

    @Given("я проверил его состояние")
    public void checkState() {
        log.info("Состояние калькулятора: OK");
    }

    @Given("я ввожу первое число {number}")
    public void enterFirstNumber(double value) {
        setNumber(1, value);
    }

    @Given("я ввожу второе число {number}")
    public void enterSecondNumber(double value) {
        setNumber(2, value);
    }

    @Given("я ввожу число {number}")
    public void enterSingleNumber(double value) {
        setNumber(1, value);
    }

    @Given("я ввожу степень {int}")
    public void enterExponent(int exp) {
        this.exponent = exp;
    }

    @When("я выполняю сложение")
    public void performAdd() {
        try {
            result = add(firstNumber, secondNumber);
        } catch (IllegalArgumentException e) {
            capturedException = e;
        }
    }

    @When("я выполняю вычитание")
    public void performSubtract() {
        try {
            result = subtract(firstNumber, secondNumber);
        } catch (IllegalArgumentException e) {
            capturedException = e;
        }
    }

    @When("я выполняю умножение")
    public void performMultiply() {
        try {
            result = multiply(firstNumber, secondNumber);
        } catch (IllegalArgumentException e) {
            capturedException = e;
        }
    }

    @When("я выполняю деление")
    public void performDivide() {
        try {
            result = divide(firstNumber, secondNumber);
        } catch (IllegalArgumentException | ArithmeticException e) {
            capturedException = e;
        }
    }

    @When("я выполняю возведение в степень")
    public void performPower() {
        try {
            result = power(firstNumber, exponent);
        } catch (IllegalArgumentException e) {
            capturedException = e;
        }
    }

    @When("я вычисляю квадратный корень")
    public void performSqrt() {
        try {
            result = sqrt(firstNumber);
        } catch (IllegalArgumentException e) {
            capturedException = e;
        }
    }

    @Then("результат должен быть {number}")
    public void verifyResult(double expected) {
        assertThat(capturedException).isNull();
        assertThat(result).isEqualTo(expected, Assertions.offset(0.001));
    }

    @Then("возникает ошибка о выходе за диапазон")
    public void verifyError() {
        var expected = format(
                "Недопустимое значения, разрешено от %d до %d!", Calculator.MIN_ALLOWED_VALUE, Calculator.MAX_ALLOWED_VALUE
        );
        verifyError(expected);
    }

    @Then("возникает ошибка {string}")
    public void verifyError(String expected) {
        assertThat(capturedException)
                .isNotNull()
                .hasMessage(expected);
        capturedException = null;
    }

    private void setNumber(int position, double value) {
        if (position == 1) {
            this.firstNumber = value;
        } else if (position == 2) {
            this.secondNumber = value;
        } else {
            throw new IllegalArgumentException("Неверная позиция числа");
        }
        log.info("Вводится число №{}: {}", position, value);
    }
}
