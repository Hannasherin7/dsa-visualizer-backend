package com.hannasherin.dsavisualizer.model;

import java.util.List;

public class AlgorithmStep {

    private List<Integer> values;
    private List<Integer> comparedIndices;
    private Integer sortedFrom;
    private Integer low;
    private Integer high;
    private Integer foundIndex;
    private Integer head;
    private Integer tail;
    private Integer capacity;
    private Integer currentValue;
    private String phase;
    private String operation;
    private String message;

    public AlgorithmStep() {
    }

    public AlgorithmStep(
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
        this.values = values;
        this.comparedIndices = comparedIndices;
        this.sortedFrom = sortedFrom;
        this.low = low;
        this.high = high;
        this.foundIndex = foundIndex;
        this.head = head;
        this.tail = tail;
        this.capacity = capacity;
        this.currentValue = currentValue;
        this.phase = phase;
        this.operation = operation;
        this.message = message;
    }

    public List<Integer> getValues() {
        return values;
    }

    public void setValues(List<Integer> values) {
        this.values = values;
    }

    public List<Integer> getComparedIndices() {
        return comparedIndices;
    }

    public void setComparedIndices(List<Integer> comparedIndices) {
        this.comparedIndices = comparedIndices;
    }

    public Integer getSortedFrom() {
        return sortedFrom;
    }

    public void setSortedFrom(Integer sortedFrom) {
        this.sortedFrom = sortedFrom;
    }

    public Integer getLow() {
        return low;
    }

    public void setLow(Integer low) {
        this.low = low;
    }

    public Integer getHigh() {
        return high;
    }

    public void setHigh(Integer high) {
        this.high = high;
    }

    public Integer getFoundIndex() {
        return foundIndex;
    }

    public void setFoundIndex(Integer foundIndex) {
        this.foundIndex = foundIndex;
    }

    public Integer getHead() {
        return head;
    }

    public void setHead(Integer head) {
        this.head = head;
    }

    public Integer getTail() {
        return tail;
    }

    public void setTail(Integer tail) {
        this.tail = tail;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getCurrentValue() {
        return currentValue;
    }

    public void setCurrentValue(Integer currentValue) {
        this.currentValue = currentValue;
    }

    public String getPhase() {
        return phase;
    }

    public void setPhase(String phase) {
        this.phase = phase;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
