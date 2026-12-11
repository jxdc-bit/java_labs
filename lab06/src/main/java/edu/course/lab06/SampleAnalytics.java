package edu.course.lab06;
import java.util.*;
public class SampleAnalytics {
    // 1. Число наблюдений по статусам через Map
    public static Map<SampleStatus, Integer> countByStatus(List<DataSample> samples) {
        Map<SampleStatus, Integer> counts = new HashMap<>();
        for (DataSample sample : samples) {
            counts.put(sample.getStatus(), counts.getOrDefault(sample.getStatus(), 0) + 1);
        }
        return counts;
    }

    // 2. Уникальные источники через Set
    public static Set<String> getUniqueSources(List<DataSample> samples) {
        Set<String> sources = new HashSet<>();
        for (DataSample sample : samples) {
            sources.add(sample.getSource());
        }
        return sources;
    }

    // 3. Сортировка по числу признаков и ID (исходный список не меняется)
    public static List<DataSample> sortSamples(List<DataSample> samples) {
        List<DataSample> sortedList = new ArrayList<>(samples);

        // Сортировка через Comparator
        sortedList.sort((s1, s2) -> {
            int countCompare = Integer.compare(s1.getFeatureCount(), s2.getFeatureCount());
            if (countCompare != 0) {
                return countCompare;
            }
            return s1.getId().compareTo(s2.getId());
        });

        return sortedList;
    }
}
