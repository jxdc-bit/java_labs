package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class SampleAnalyticsTest {
    @Test
    public void analyticsWorkCorrectly() {
        DataSample s1 = new DataSample("S2", "cam1", 10, SampleStatus.READY);
        DataSample s2 = new DataSample("S1", "cam1", 20, SampleStatus.RAW);
        DataSample s3 = new DataSample("S3", "cam2", 10, SampleStatus.READY);

        List<DataSample> input = Arrays.asList(s1, s2, s3);

        // Проверка Map
        Map<SampleStatus, Integer> counts = SampleAnalytics.countByStatus(input);
        assertEquals(2, counts.get(SampleStatus.READY));
        assertEquals(1, counts.get(SampleStatus.RAW));

        // Проверка Set
        Set<String> sources = SampleAnalytics.getUniqueSources(input);
        assertEquals(2, sources.size());
        assertTrue(sources.contains("cam1"));

        // Проверка сортировки
        List<DataSample> sorted = SampleAnalytics.sortSamples(input);
        assertEquals("S2", sorted.get(0).getId()); // 10 признаков, S2
        assertEquals("S3", sorted.get(1).getId()); // 10 признаков, S3
        assertEquals("S1", sorted.get(2).getId()); // 20 признаков

        // Проверка, что исходный список не изменился
        assertEquals("S2", input.get(0).getId());
    }
}
