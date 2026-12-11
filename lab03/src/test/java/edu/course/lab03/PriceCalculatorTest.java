package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class PriceCalculatorTest {
    @Test
    public void noDiscountReturnsOriginalPrice() {
        PriceCalculator calc = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calc.calculate(100.0));
    }

    @Test
    public void percentDiscountAppliesCorrectly() {
        PriceCalculator calc = new PriceCalculator(new PercentDiscount(20));
        assertEquals(80.0, calc.calculate(100.0));
    }

    @Test
    public void strategyCanBeReplaced() {
        PriceCalculator calc = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calc.calculate(100.0));
        calc = new PriceCalculator(new PercentDiscount(10));
        assertEquals(90.0, calc.calculate(100.0));
    }
}
