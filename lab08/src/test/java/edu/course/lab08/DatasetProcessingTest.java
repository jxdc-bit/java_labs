package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

public class DatasetProcessingTest {
    @Test
    public void processesIndependentDatasetParts() throws Exception {
        BatchProcessor<double[], NumericSummary> processor = new BatchProcessor<>();

        List<double[]> parts = List.of(
                new double[]{10, 20},        // сумма 30, среднее 15
                new double[]{30, 40, 50},    // сумма 120, среднее 40
                new double[]{}               // некорректная часть — ошибка
        );

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<NumericSummary>> results =
                    processor.processConcurrently(parts, DatasetPartProcessor::summarize, executor);

            assertEquals(3, results.size());

            assertTrue(results.get(0).isSuccess());
            assertEquals(30.0, results.get(0).value().getSum(), 0.001);
            assertEquals(15.0, results.get(0).value().getAverage(), 0.001);

            assertTrue(results.get(1).isSuccess());
            assertEquals(120.0, results.get(1).value().getSum(), 0.001);
            assertEquals(40.0, results.get(1).value().getAverage(), 0.001);

            assertFalse(results.get(2).isSuccess());
            assertNotNull(results.get(2).error());
        } finally {
            executor.shutdown();
        }
    }
}
