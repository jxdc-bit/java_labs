package edu.course.lab08;

public final class NumericSummary {
    private final double sum;
    private final double average;

    public NumericSummary(double sum, double average) {
        this.sum = sum;
        this.average = average;
    }

    public double getSum() { return sum; }
    public double getAverage() { return average; }
}
