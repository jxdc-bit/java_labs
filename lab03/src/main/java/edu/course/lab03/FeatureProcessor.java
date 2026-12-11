package edu.course.lab03;

public class FeatureProcessor {
    private final NormalizationStrategy strategy;

    public FeatureProcessor(NormalizationStrategy strategy) {
        this.strategy = strategy;
    }

    public double[] process(double[] vector) {
        if (vector == null) throw new IllegalArgumentException("Вектор не может быть null");
        return strategy.normalize(vector);
    }
}
