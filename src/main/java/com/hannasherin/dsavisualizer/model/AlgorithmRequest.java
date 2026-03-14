package com.hannasherin.dsavisualizer.model;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class AlgorithmRequest {

    @NotEmpty(message = "values must contain at least one number")
    private List<Integer> values;

    private Integer target;

    public AlgorithmRequest() {
    }

    public AlgorithmRequest(List<Integer> values, Integer target) {
        this.values = values;
        this.target = target;
    }

    public List<Integer> getValues() {
        return values;
    }

    public void setValues(List<Integer> values) {
        this.values = values;
    }

    public Integer getTarget() {
        return target;
    }

    public void setTarget(Integer target) {
        this.target = target;
    }

    public List<Integer> values() {
        return values;
    }

    public Integer target() {
        return target;
    }
}
