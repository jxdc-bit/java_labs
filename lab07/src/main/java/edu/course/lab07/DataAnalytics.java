package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {
    // 1. Фильтр по статусу
    public static List<DataSample> filterByStatus(List<DataSample> samples, SampleStatus status) {
        return samples.stream()
                .filter(s -> s.getStatus() == status)
                .collect(Collectors.toList());
    }
    // 2. Сортированный список нормализованных меток (верхний регистр)
    public static List<String> sortedLabels(List<DataSample> samples) {
        return samples.stream()
                .map(s -> s.getLabel().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
    }
    // 3. Подсчёт по источникам через groupingBy + counting
    public static Map<String, Long> countBySource(List<DataSample> samples) {
        return samples.stream()
                .collect(Collectors.groupingBy(
                        DataSample::getSource,
                        Collectors.counting()
                ));
    }
    // 4. Максимум по числу признаков с Optional
    public static Optional<DataSample> maxFeatureCount(List<DataSample> samples) {
        return samples.stream()
                .max(Comparator.comparingInt(DataSample::getFeatureCount));
    }
    // 5. Сортировка по двум ключам: featureCount, затем id
    public static List<DataSample> sortByFeatureAndId(List<DataSample> samples) {
        return samples.stream()
                .sorted(Comparator
                        .comparingInt(DataSample::getFeatureCount)
                        .thenComparing(DataSample::getId))
                .collect(Collectors.toList());
    }
}
