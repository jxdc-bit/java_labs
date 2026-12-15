package edu.course.lab08;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

public class BatchProcessorTest {

    private final BatchProcessor<Integer, String> processor = new BatchProcessor<>();

    @Test
    public void emptyInputReturnsEmptyResults() {
        assertTrue(processor.processSequentially(List.of(), x -> "ok").isEmpty());
    }

    @Test
    public void sequentialProcessesSeveralTasks() {
        List<TaskResult<String>> results =
                processor.processSequentially(List.of(1, 2, 3), x -> "v" + x);

        assertEquals(3, results.size());
        assertEquals("v1", results.get(0).value());
        assertEquals("v2", results.get(1).value());
        assertEquals("v3", results.get(2).value());
        assertTrue(results.stream().allMatch(TaskResult::isSuccess));
    }

    @Test
    public void sequentialHandlesOneErrorAndKeepsOthers() {
        List<TaskResult<String>> results =
                processor.processSequentially(List.of(1, 0, 3), x -> String.valueOf(10 / x));

        assertEquals(3, results.size());
        assertTrue(results.get(0).isSuccess());
        assertFalse(results.get(1).isSuccess());
        assertTrue(results.get(2).isSuccess());
    }

    @Test
    public void concurrentProcessesSeveralTasksInOrder() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<String>> results = processor.processConcurrently(
                    List.of(1, 2, 3),
                    x -> "v" + x,
                    executor
            );

            assertEquals(3, results.size());
            assertEquals(0, results.get(0).index());
            assertEquals(1, results.get(1).index());
            assertEquals(2, results.get(2).index());
            assertEquals("v1", results.get(0).value());
            assertEquals("v2", results.get(1).value());
            assertEquals("v3", results.get(2).value());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    public void concurrentPreservesOrderEvenWhenFirstTaskFinishesLater() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch firstCanFinish = new CountDownLatch(1);
        try {
            List<TaskResult<String>> results = processor.processConcurrently(
                    List.of(1, 2, 3),
                    x -> {
                        if (x == 1) {
                            firstCanFinish.await();
                        } else if (x == 2) {
                            firstCanFinish.countDown();
                        }
                        return "v" + x;
                    },
                    executor
            );

            assertEquals(3, results.size());
            assertEquals("v1", results.get(0).value());
            assertEquals("v2", results.get(1).value());
            assertEquals("v3", results.get(2).value());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    public void concurrentHandlesOneErrorAndKeepsOthers() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<String>> results = processor.processConcurrently(
                    List.of(1, 0, 3),
                    x -> String.valueOf(10 / x),
                    executor
            );

            assertEquals(3, results.size());
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertTrue(results.get(2).isSuccess());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    public void inputListIsNotModified() throws Exception {
        List<Integer> input = new ArrayList<>(Arrays.asList(1, 2, 3));
        List<Integer> copyBefore = List.copyOf(input);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            processor.processSequentially(input, x -> x * 2 + "");
            processor.processConcurrently(input, x -> x * 2 + "", executor);
        } finally {
            executor.shutdown();
        }

        assertEquals(copyBefore, input);
    }
}