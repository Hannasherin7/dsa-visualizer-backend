package com.hannasherin.dsavisualizer.model;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record AlgorithmRequest(
        @NotEmpty(message = "values must contain at least one number")
        List<Integer> values,
        Integer target
) {
}
