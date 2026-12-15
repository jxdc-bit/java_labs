package edu.course.lab08;

public class DatasetPartProcessor {
    public static NumericSummary summarize(double[] part) throws Exception {
        if (part == null || part.length == 0) {
            throw new IllegalArgumentException("Часть данных пуста или null");
        }

        double sum = 0;
        for (double value : part) {
            sum += value;
        }
        double average = sum / part.length;
        return new NumericSummary(sum, average);
    }
}
