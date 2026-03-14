package com.hannasherin.dsavisualizer.controller;

import com.hannasherin.dsavisualizer.model.AlgorithmRequest;
import com.hannasherin.dsavisualizer.model.AlgorithmResponse;
import com.hannasherin.dsavisualizer.service.VisualizerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/visualizer")
@CrossOrigin(origins = "*")
public class VisualizerController {

    private final VisualizerService visualizerService;

    public VisualizerController(VisualizerService visualizerService) {
        this.visualizerService = visualizerService;
    }

    @PostMapping("/bubble-sort")
    @ResponseStatus(HttpStatus.OK)
    public AlgorithmResponse bubbleSort(@Valid @RequestBody AlgorithmRequest request) {
        return visualizerService.bubbleSort(request.values());
    }

    @PostMapping("/binary-search")
    @ResponseStatus(HttpStatus.OK)
    public AlgorithmResponse binarySearch(@Valid @RequestBody AlgorithmRequest request) {
        if (request.target() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "target is required for binary search");
        }
        return visualizerService.binarySearch(request.values(), request.target());
    }

    @PostMapping("/stack")
    @ResponseStatus(HttpStatus.OK)
    public AlgorithmResponse stack(@Valid @RequestBody AlgorithmRequest request) {
        return visualizerService.stack(request.values());
    }

    @PostMapping("/queue")
    @ResponseStatus(HttpStatus.OK)
    public AlgorithmResponse queue(@Valid @RequestBody AlgorithmRequest request) {
        return visualizerService.queue(request.values());
    }

    @PostMapping("/circular-queue")
    @ResponseStatus(HttpStatus.OK)
    public AlgorithmResponse circularQueue(@Valid @RequestBody AlgorithmRequest request) {
        return visualizerService.circularQueue(request.values());
    }

    @PostMapping("/linked-list")
    @ResponseStatus(HttpStatus.OK)
    public AlgorithmResponse linkedList(@Valid @RequestBody AlgorithmRequest request) {
        return visualizerService.linkedList(request.values(), request.target());
    }
}
