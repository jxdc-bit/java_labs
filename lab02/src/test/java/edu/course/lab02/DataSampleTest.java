package edu.course.lab02;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DataSampleTest {
    @Test
    void createSampleAndCalculateAverage() {
        double[] myFeatures = {1.0, 2.0, 3.0};
        DataSample sample = new DataSample("D1", "cat", myFeatures);

        assertEquals("D1", sample.getId());
        assertFalse(sample.isReady());
        // (1.0 + 2.0 + 3.0) / 3 = 2.0
        assertEquals(2.0, sample.calculateAverage());

        sample.changeStatus(SampleStatus.READY);
        assertTrue(sample.isReady());
    }

    @Test
    void arrayIsProtectedFromOutsideChanges() {
        double[] myFeatures = {1.0, 2.0, 3.0};
        DataSample sample = new DataSample("D1", "cat", myFeatures);

        // 1. пытаюсь изменить оригинальный массив снаружи
        myFeatures[0] = 100.0;
        // внутри объекта он не должен измениться,среднее должно остаться 2.0
        assertEquals(2.0, sample.calculateAverage());

        // 2. пытаюсь изменить массив через геттер
        double[] returnedFeatures = sample.getFeatures();
        returnedFeatures[0] = 100.0;
        // внутри объекта он всё еще не изменился
        assertEquals(2.0, sample.calculateAverage());
    }

    @Test
    void invalidDataThrowsException() {
        // пустой ID
        assertThrows(IllegalArgumentException.class, () ->
                new DataSample("", "cat", new double[]{1.0}));
        // пустой Label
        assertThrows(IllegalArgumentException.class, () ->
                new DataSample("D1", null, new double[]{1.0}));
        // пустой массив
        assertThrows(IllegalArgumentException.class, () ->
                new DataSample("D1", "cat", new double[]{}));
    }
}
