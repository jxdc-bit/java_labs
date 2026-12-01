package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CourseToolkitTest {

    @Test
    void returnsTrueForEvenNumber() {
        boolean result = CourseToolkit.isEven(8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForOddNumber() {
        boolean result = CourseToolkit.isEven(7);

        assertFalse(result);
    }

    @Test
    void returnsTrueForNegativeEvenNumber() {
        boolean result = CourseToolkit.isEven(-8);

        assertTrue(result);
    }

    // --- тесты для isPrime ---
    @Test
    void primeReturnsTrueForTwo() {
        assertTrue(CourseToolkit.isPrime(2));
    }
    @Test
    void primeReturnsFalseForComposite() {
        assertFalse(CourseToolkit.isPrime(4));
    }

    @Test
    void primeHandlesSquaresCorrectly() {
        assertFalse(CourseToolkit.isPrime(49)); // 7*7
    }

    @Test
    void primeReturnsFalseForLessThanTwo() {
        assertFalse(CourseToolkit.isPrime(1));
        assertFalse(CourseToolkit.isPrime(-5));
    }

    // --- тесты для isPalindrome ---
    @Test
    void palindromeReturnsTrueForSimpleWord() {
        assertTrue(CourseToolkit.isPalindrome("level"));
    }

    @Test
    void palindromeIsCaseSensitive() {
        // Регистр значим, поэтому "Level" не палиндром
        assertFalse(CourseToolkit.isPalindrome("Level"));
    }

    @Test
    void palindromeThrowsExceptionForNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            CourseToolkit.isPalindrome(null);
        });
    }
    // --- тесты для average (обычный, отрицательный, ошибочный) ---
    @Test
    void averageCalculatesCorrectly() {
        int[] numbers = {10, 20, 30, 40}; // 100 / 4 = 25.0
        assertEquals(25.0, CourseToolkit.average(numbers));
    }

    @Test
    void averageWorksWithNegativeNumbers() {
        int[] numbers = {-10, -20, -30}; // -60 / 3 = -20.0
        assertEquals(-20.0, CourseToolkit.average(numbers));
    }

    @Test
    void averageThrowsExceptionForEmptyOrNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            CourseToolkit.average(new int[]{});
        });
        assertThrows(IllegalArgumentException.class, () -> {
            CourseToolkit.average(null);
        });
    }
}
