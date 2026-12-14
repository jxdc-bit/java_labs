package edu.course.lab07;

public class DataSample {
    private final String id;
    private final String source;
    private final String label;
    private final int featureCount;
    private final SampleStatus status;

    public DataSample(String id, String source, String label, int featureCount, SampleStatus status) {
        this.id = id;
        this.source = source;
        this.label = label;
        this.featureCount = featureCount;
        this.status = status;
    }

    public String getId() { return id; }
    public String getSource() { return source; }
    public String getLabel() { return label; }
    public int getFeatureCount() { return featureCount; }
    public SampleStatus getStatus() { return status; }
}
