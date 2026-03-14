package com.hannasherin.dsavisualizer.model;

import java.util.List;

public record AlgorithmResponse(
        String algorithm,
        List<AlgorithmStep> steps
) {
}
