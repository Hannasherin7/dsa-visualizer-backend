package com.hannasherin.dsavisualizer.model;

import java.util.List;

public record AlgorithmStep(
        List<Integer> values,
        List<Integer> comparedIndices,
        Integer sortedFrom,
        Integer low,
        Integer high,
        Integer foundIndex,
        Integer head,
        Integer tail,
        Integer capacity,
        Integer currentValue,
        String phase,
        String operation,
        String message
) {
}
