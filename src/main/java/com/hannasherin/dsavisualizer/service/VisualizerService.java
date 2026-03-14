package com.hannasherin.dsavisualizer.service;

import com.hannasherin.dsavisualizer.model.AlgorithmResponse;
import com.hannasherin.dsavisualizer.model.AlgorithmStep;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class VisualizerService {

    private AlgorithmStep step(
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
        return new AlgorithmStep(
                Collections.unmodifiableList(new ArrayList<>(values)),
                comparedIndices,
                sortedFrom,
                low,
                high,
                foundIndex,
                head,
                tail,
                capacity,
                currentValue,
                phase,
                operation,
                message
        );
    }

    public AlgorithmResponse bubbleSort(List<Integer> source) {
        List<Integer> values = new ArrayList<>(source);
        List<AlgorithmStep> steps = new ArrayList<>();

        steps.add(step(
                values,
                List.of(),
                values.size(),
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                "sorting",
                "initialize",
                "Initial array loaded. Begin bubble sort."
        ));

        for (int end = values.size() - 1; end > 0; end--) {
            for (int index = 0; index < end; index++) {
                steps.add(step(
                        values,
                        List.of(index, index + 1),
                        end + 1,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        null,
                        "sorting",
                        "compare",
                        "Comparing adjacent values at positions " + index + " and " + (index + 1) + "."
                ));

                if (values.get(index) > values.get(index + 1)) {
                    Collections.swap(values, index, index + 1);
                    steps.add(step(
                            values,
                            List.of(index, index + 1),
                            end + 1,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            "sorting",
                            "swap",
                            "Swap performed to move the larger value to the right."
                    ));
                }
            }
        }

        steps.add(step(
                values,
                List.of(),
                0,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                "sorting",
                "complete",
                "Bubble sort complete."
        ));

        return new AlgorithmResponse("bubbleSort", steps);
    }

    public AlgorithmResponse binarySearch(List<Integer> source, Integer target) {
        List<Integer> values = new ArrayList<>(source);
        values.sort(Integer::compareTo);
        List<AlgorithmStep> steps = new ArrayList<>();

        steps.add(step(
                values,
                List.of(),
                null,
                0,
                values.size() - 1,
                null,
                null,
                null,
                null,
                target,
                "searching",
                "initialize",
                "Array sorted. Begin binary search."
        ));

        int low = 0;
        int high = values.size() - 1;

        while (low <= high) {
            int middle = (low + high) / 2;
            steps.add(step(
                    values,
                    List.of(middle),
                    null,
                    low,
                    high,
                    null,
                    null,
                    null,
                    null,
                    target,
                    "searching",
                    "check-middle",
                    "Checking the middle value at index " + middle + "."
            ));

            int middleValue = values.get(middle);
            if (middleValue == target) {
                steps.add(step(
                        values,
                        List.of(middle),
                        null,
                        low,
                        high,
                        middle,
                        null,
                        null,
                        null,
                        target,
                        "searching",
                        "found",
                        "Target found."
                ));
                return new AlgorithmResponse("binarySearch", steps);
            }

            if (middleValue < target) {
                low = middle + 1;
                steps.add(step(
                        values,
                        List.of(middle),
                        null,
                        low,
                        high,
                        null,
                        null,
                        null,
                        null,
                        target,
                        "searching",
                        "move-right",
                        "Target is larger. Search the right half."
                ));
            } else {
                high = middle - 1;
                steps.add(step(
                        values,
                        List.of(middle),
                        null,
                        low,
                        high,
                        null,
                        null,
                        null,
                        null,
                        target,
                        "searching",
                        "move-left",
                        "Target is smaller. Search the left half."
                ));
            }
        }

        steps.add(step(
                values,
                List.of(),
                null,
                low,
                high,
                null,
                null,
                null,
                null,
                target,
                "searching",
                "not-found",
                "Target not found."
        ));

        return new AlgorithmResponse("binarySearch", steps);
    }

    public AlgorithmResponse stack(List<Integer> source) {
        List<Integer> stack = new ArrayList<>();
        List<AlgorithmStep> steps = new ArrayList<>();

        steps.add(step(
                stack,
                List.of(),
                null,
                null,
                null,
                null,
                -1,
                null,
                source.size(),
                null,
                "setup",
                "initialize",
                "Start with an empty stack."
        ));

        for (Integer value : source) {
            stack.add(value);
            int topIndex = stack.size() - 1;
            steps.add(step(
                    stack,
                    List.of(topIndex),
                    null,
                    null,
                    null,
                    null,
                    topIndex,
                    null,
                    source.size(),
                    value,
                    "insertion",
                    "push",
                    "Push " + value + " onto the top of the stack."
            ));
        }

        if (!stack.isEmpty()) {
            int topIndex = stack.size() - 1;
            int popped = stack.get(topIndex);
            steps.add(step(
                    stack,
                    List.of(topIndex),
                    null,
                    null,
                    null,
                    null,
                    topIndex,
                    null,
                    source.size(),
                    popped,
                    "deletion",
                    "peek",
                    "Top of stack is " + popped + ". Pop removes the most recent item."
            ));
            stack.remove(topIndex);
            steps.add(step(
                    stack,
                    List.of(),
                    null,
                    null,
                    null,
                    null,
                    stack.size() - 1,
                    null,
                    source.size(),
                    popped,
                    "deletion",
                    "pop",
                    "After pop, " + popped + " is removed and the next item becomes the top."
            ));
        }

        return new AlgorithmResponse("stack", steps);
    }

    public AlgorithmResponse queue(List<Integer> source) {
        List<Integer> queue = new ArrayList<>();
        List<AlgorithmStep> steps = new ArrayList<>();

        steps.add(step(
                queue,
                List.of(),
                null,
                null,
                null,
                null,
                0,
                -1,
                source.size(),
                null,
                "setup",
                "initialize",
                "Start with an empty queue."
        ));

        for (Integer value : source) {
            queue.add(value);
            steps.add(step(
                    queue,
                    List.of(queue.size() - 1),
                    null,
                    null,
                    null,
                    null,
                    0,
                    queue.size() - 1,
                    source.size(),
                    value,
                    "insertion",
                    "enqueue",
                    "Enqueue " + value + " at the rear of the queue."
            ));
        }

        if (!queue.isEmpty()) {
            int removed = queue.get(0);
            steps.add(step(
                    queue,
                    List.of(0),
                    null,
                    null,
                    null,
                    null,
                    0,
                    queue.size() - 1,
                    source.size(),
                    removed,
                    "deletion",
                    "peek-front",
                    "Front of queue is " + removed + ". Dequeue removes the oldest item."
            ));
            queue.remove(0);
            steps.add(step(
                    queue,
                    List.of(),
                    null,
                    null,
                    null,
                    null,
                    0,
                    queue.isEmpty() ? -1 : queue.size() - 1,
                    source.size(),
                    removed,
                    "deletion",
                    "dequeue",
                    "After dequeue, the next item moves to the front."
            ));
        }

        return new AlgorithmResponse("queue", steps);
    }

    public AlgorithmResponse circularQueue(List<Integer> source) {
        int capacity = Math.max(source.size(), 5);
        List<Integer> slots = new ArrayList<>(Collections.nCopies(capacity, null));
        List<AlgorithmStep> steps = new ArrayList<>();
        int head = 0;
        int tail = -1;
        int size = 0;

        steps.add(step(
                slots,
                List.of(),
                null,
                null,
                null,
                null,
                head,
                tail,
                capacity,
                null,
                "setup",
                "initialize",
                "Circular queue starts empty with fixed capacity " + capacity + "."
        ));

        int warmup = Math.min(source.size(), Math.max(3, capacity - 1));
        for (int index = 0; index < warmup; index++) {
            tail = (tail + 1) % capacity;
            slots.set(tail, source.get(index));
            size++;
            steps.add(step(
                    slots,
                    List.of(tail),
                    null,
                    null,
                    null,
                    null,
                    head,
                    tail,
                    capacity,
                    source.get(index),
                    "insertion",
                    "enqueue",
                    "Enqueue " + source.get(index) + " at rear index " + tail + "."
            ));
        }

        int removedCount = Math.min(2, size);
        for (int index = 0; index < removedCount; index++) {
            Integer removed = slots.get(head);
            steps.add(step(
                    slots,
                    List.of(head),
                    null,
                    null,
                    null,
                    null,
                    head,
                    tail,
                    capacity,
                    removed,
                    "deletion",
                    "dequeue",
                    "Dequeue " + removed + " from front index " + head + "."
            ));
            slots.set(head, null);
            head = (head + 1) % capacity;
            size--;
            steps.add(step(
                    slots,
                    List.of(),
                    null,
                    null,
                    null,
                    null,
                    head,
                    tail,
                    capacity,
                    removed,
                    "deletion",
                    "advance-front",
                    "Front pointer advances circularly to index " + head + "."
            ));
        }

        for (int index = warmup; index < source.size(); index++) {
            tail = (tail + 1) % capacity;
            slots.set(tail, source.get(index));
            size++;
            steps.add(step(
                    slots,
                    List.of(tail),
                    null,
                    null,
                    null,
                    null,
                    head,
                    tail,
                    capacity,
                    source.get(index),
                    "wrap-around",
                    "enqueue",
                    "Rear wraps as needed. Enqueue " + source.get(index) + " at index " + tail + "."
            ));
        }

        return new AlgorithmResponse("circularQueue", steps);
    }

    public AlgorithmResponse linkedList(List<Integer> source, Integer target) {
        List<Integer> list = new ArrayList<>();
        List<AlgorithmStep> steps = new ArrayList<>();

        steps.add(step(
                list,
                List.of(),
                null,
                null,
                null,
                null,
                null,
                null,
                source.size(),
                target,
                "setup",
                "initialize",
                "Start with an empty linked list."
        ));

        for (Integer value : source) {
            list.add(value);
            int currentIndex = list.size() - 1;
            steps.add(step(
                    list,
                    List.of(currentIndex),
                    null,
                    null,
                    null,
                    null,
                    null,
                    null,
                    source.size(),
                    value,
                    "insertion",
                    "append",
                    "Append node " + value + " to the tail of the linked list."
            ));
        }

        if (target != null) {
            for (int index = 0; index < list.size(); index++) {
                int value = list.get(index);
                steps.add(step(
                        list,
                        List.of(index),
                        null,
                        null,
                        null,
                        value == target ? index : null,
                        null,
                        null,
                        source.size(),
                        target,
                        "traversal",
                        "visit-node",
                        "Traverse to node " + value + " at position " + index + "."
                ));

                if (value == target) {
                    list.remove(index);
                    steps.add(step(
                            list,
                            List.of(),
                            null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            source.size(),
                            target,
                            "deletion",
                            "delete-node",
                            "Delete node " + target + " by reconnecting the neighboring links."
                    ));
                    return new AlgorithmResponse("linkedList", steps);
                }
            }

            steps.add(step(
                    list,
                    List.of(),
                    null,
                    null,
                    null,
                    null,
                    null,
                    null,
                    source.size(),
                    target,
                    "traversal",
                    "not-found",
                    "Target node was not found in the linked list."
            ));
        }

        return new AlgorithmResponse("linkedList", steps);
    }
}
