package edu.course.lab05;

import java.util.ArrayList;
import java.util.List;

public final class LoadResult {
    private final List<DataSample> validSamples;
    private final List<ValidationError> errors;

    public LoadResult() {
        this.validSamples = new ArrayList<>();
        this.errors = new ArrayList<>();
    }

    public List<DataSample> getValidSamples() { return validSamples; }
    public List<ValidationError> getErrors() { return errors; }
}
