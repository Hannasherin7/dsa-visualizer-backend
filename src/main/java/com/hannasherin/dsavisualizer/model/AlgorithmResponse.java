package com.hannasherin.dsavisualizer.model;

import java.util.List;

public class AlgorithmResponse {

    private String algorithm;
    private List<AlgorithmStep> steps;

    public AlgorithmResponse() {
    }

    public AlgorithmResponse(String algorithm, List<AlgorithmStep> steps) {
        this.algorithm = algorithm;
        this.steps = steps;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public List<AlgorithmStep> getSteps() {
        return steps;
    }

    public void setSteps(List<AlgorithmStep> steps) {
        this.steps = steps;
    }

    public String algorithm() {
        return algorithm;
    }

    public List<AlgorithmStep> steps() {
        return steps;
    }
}
