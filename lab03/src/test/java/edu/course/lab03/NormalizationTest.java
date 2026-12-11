package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class NormalizationTest {
    @Test
    public void minMaxNormalizationWorks() {
        MinMaxNormalization strategy = new MinMaxNormalization();
        double[] input = {10.0, 20.0, 30.0};
        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, strategy.normalize(input));
    }

    @Test
    public void minMaxDoesNotModifyInputArray() {
        MinMaxNormalization strategy = new MinMaxNormalization();
        double[] input = {10.0, 20.0, 30.0};
        strategy.normalize(input);
        assertArrayEquals(new double[]{10.0, 20.0, 30.0}, input);
    }

    @Test
    public void meanCenteringWorks() {
        MeanCenteringNormalization strategy = new MeanCenteringNormalization();
        double[] input = {10.0, 20.0, 30.0};
        assertArrayEquals(new double[]{-10.0, 0.0, 10.0}, strategy.normalize(input));
    }

    @Test
    public void meanCenteringDoesNotModifyInputArray() {
        MeanCenteringNormalization strategy = new MeanCenteringNormalization();
        double[] input = {10.0, 20.0, 30.0};
        strategy.normalize(input);
        assertArrayEquals(new double[]{10.0, 20.0, 30.0}, input);
    }

    @Test
    public void featureProcessorUsesStrategyAndCanBeReplaced() {
        double[] input = {0.0, 10.0};
        FeatureProcessor processor = new FeatureProcessor(new MinMaxNormalization());
        assertArrayEquals(new double[]{0.0, 1.0}, processor.process(input));
        processor = new FeatureProcessor(new MeanCenteringNormalization());
        assertArrayEquals(new double[]{-5.0, 5.0}, processor.process(input));
    }
}
