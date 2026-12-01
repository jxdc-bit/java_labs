package edu.course.lab01;

public final class CourseToolkit {

    private CourseToolkit() {
        // Утилитарный класс не должен иметь экземпляров.
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        // перебираю до квадратного корня (divisor * divisor <= number)
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(String text) {
        if (text == null) {
            throw new IllegalArgumentException("строка не может быть null");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            // сравниваю символы (регистр и пробелы значимы)
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static double average(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("массив не может быть null или пустым");
        }
        double sum = 0;
        for (int value : values) {
            sum += value;
        }
        return sum / values.length;
    }
}