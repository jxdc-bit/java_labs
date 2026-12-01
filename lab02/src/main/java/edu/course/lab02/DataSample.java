package edu.course.lab02;

public class DataSample {
    private final String id;
    private final String label;
    private SampleStatus status;
    private final double[] features;

    public DataSample(String id, String label, double[] features) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID не может быть пустым");
        }
        if (label == null || label.trim().isEmpty()) {
            throw new IllegalArgumentException("Label не может быть пустым");
        }
        if (features == null || features.length == 0) {
            throw new IllegalArgumentException("Features не могут быть пустыми");
        }

        this.id = id;
        this.label = label;
        this.status = SampleStatus.RAW; // По умолчанию RAW

        // копируем массив, чтобы снаружи его нельзя было изменить
        this.features = new double[features.length];
        System.arraycopy(features, 0, this.features, 0, features.length);
    }

    void changeStatus(SampleStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Статус не может быть null");
        }
        this.status = newStatus;
    }

    public boolean isReady() {
        return this.status == SampleStatus.READY;
    }

    public double calculateAverage() {
        double sum = 0;
        for (double f : features) {
            sum += f;
        }
        return sum / features.length;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public SampleStatus getStatus() { return status; }

    // при возврате тоже возвращаем копию, чтобы защитить внутренние данные
    public double[] getFeatures() {
        double[] copy = new double[features.length];
        System.arraycopy(features, 0, copy, 0, features.length);
        return copy;
    }
}
