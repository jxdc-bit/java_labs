package edu.course.lab04;
import java.util.Objects;
public final class SampleId {
    private final String datasetName;
    private final int sampleNumber;

    public SampleId(String datasetName, int sampleNumber) {
        if (datasetName == null || datasetName.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя набора не может быть пустым");
        }
        this.datasetName = datasetName;
        this.sampleNumber = sampleNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SampleId sampleId = (SampleId) o;
        // равенство определяется двумя полями
        return sampleNumber == sampleId.sampleNumber &&
                Objects.equals(datasetName, sampleId.datasetName);
    }

    @Override
    public int hashCode() {
        // хеш-код тоже строится по двум полям
        return Objects.hash(datasetName, sampleNumber);
    }
}
