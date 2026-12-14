package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class DataAnalyticsTest {
    private final DataSample s1 = new DataSample("S2", "cam1", "cat", 10, SampleStatus.READY);
    private final DataSample s2 = new DataSample("S1", "cam1", "dog", 20, SampleStatus.RAW);
    private final DataSample s3 = new DataSample("S3", "cam2", "bird", 10, SampleStatus.READY);
    private final List<DataSample> list = List.of(s1, s2, s3);

    @Test
    public void emptyListHandled() {
        assertTrue(DataAnalytics.filterByStatus(List.of(), SampleStatus.READY).isEmpty());
        assertTrue(DataAnalytics.sortedLabels(List.of()).isEmpty());
        assertTrue(DataAnalytics.countBySource(List.of()).isEmpty());
        assertTrue(DataAnalytics.maxFeatureCount(List.of()).isEmpty());
        assertTrue(DataAnalytics.sortByFeatureAndId(List.of()).isEmpty());
    }

    @Test
    public void singleElementHandled() {
        DataSample only = new DataSample("S1", "cam1", "cat", 10, SampleStatus.READY);

        assertEquals(1, DataAnalytics.filterByStatus(List.of(only), SampleStatus.READY).size());
        assertEquals(List.of("CAT"), DataAnalytics.sortedLabels(List.of(only)));
        assertEquals(Map.of("cam1", 1L), DataAnalytics.countBySource(List.of(only)));

        Optional<DataSample> max = DataAnalytics.maxFeatureCount(List.of(only));
        assertTrue(max.isPresent());
        assertEquals("S1", max.get().getId());
    }

    @Test
    public void multipleStatusesAndGroupsHandled() {
        assertEquals(2, DataAnalytics.filterByStatus(list, SampleStatus.READY).size());
        assertEquals(1, DataAnalytics.filterByStatus(list, SampleStatus.RAW).size());

        Map<String, Long> counts = DataAnalytics.countBySource(list);
        assertEquals(2L, counts.get("cam1"));
        assertEquals(1L, counts.get("cam2"));
    }

    @Test
    public void sortByTwoKeysHandlesEqualPrimaryKey() {
        List<DataSample> sorted = DataAnalytics.sortByFeatureAndId(list);

        // У s1 и s3 одинаковый featureCount = 10, значит порядок решает id: S2, потом S3
        assertEquals("S2", sorted.get(0).getId());
        assertEquals("S3", sorted.get(1).getId());
        assertEquals("S1", sorted.get(2).getId());
    }

    @Test
    public void maxReturnsEmptyForEmptyList() {
        Optional<DataSample> max = DataAnalytics.maxFeatureCount(List.of());
        assertTrue(max.isEmpty());
    }

    @Test
    public void inputListIsNotModified() {
        List<DataSample> copyBefore = List.copyOf(list);

        DataAnalytics.filterByStatus(list, SampleStatus.READY);
        DataAnalytics.sortedLabels(list);
        DataAnalytics.countBySource(list);
        DataAnalytics.maxFeatureCount(list);
        DataAnalytics.sortByFeatureAndId(list);

        assertEquals(copyBefore, list);
    }
}
