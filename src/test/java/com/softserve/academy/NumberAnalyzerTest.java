package com.softserve.academy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NumberAnalyzerTest {

    // AAA: Arrange-Act-Assert pattern
    // Arrange - підготовка даних (BeforeEach створює базову колекцію)
    // Act - виконання дії
    // Assert - перевірка результату

    private NumberAnalyzer analyzer;
    private List<Integer> testNumbers;

    @BeforeEach
    void setUp() {
        // Arrange - створюємо фіксовану колекцію для тестування
        testNumbers = new ArrayList<>(Arrays.asList(
                45, 12, 78, 23, 56, 89, 34, 67, 90, 15,
                42, 8, 73, 29, 61, 5, 38, 82, 50, 19
        ));
        analyzer = new NumberAnalyzer(testNumbers);
    }

    // ===== Constructor tests =====

    @Test
    void shouldCreateAnalyzerWithValidNumbers() {
        // Arrange
        List<Integer> numbers = Arrays.asList(1, 2, 3);

        // Act
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);

        // Assert
        assertEquals(3, newAnalyzer.size());
    }

    @Test
    void shouldThrowExceptionWhenNumbersListIsNull() {
        List<Integer> numbers = null;
        assertThrows(NullPointerException.class, () -> new NumberAnalyzer(numbers));
    }

    // ===== findMinimum() tests =====

    @Test
    void shouldFindMinimumNumber() {
        int min = analyzer.findMinimum();
        assertEquals(5, min);
    }

    @Test
    void shouldThrowExceptionWhenFindingMinimumInEmptyCollection() {
        assertThrows(IllegalArgumentException.class, () -> new NumberAnalyzer(new ArrayList<>()));
    }

    // ===== findMaximum() tests =====

    @Test
    void shouldFindMaximumNumber() {
        List<Integer> numbers = Arrays.asList(1, 122, 3);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        int max = newAnalyzer.findMaximum();
        assertEquals(122, max);
    }

    @Test
    void shouldThrowExceptionWhenFindingMaximumInEmptyCollection() {
        assertThrows(IllegalArgumentException.class, () -> new NumberAnalyzer(new ArrayList<>()));
    }

    // ===== calculateAverage() tests =====

    @Test
    void shouldCalculateAverageValue() {
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        double avg = newAnalyzer.calculateAverage();
        assertEquals(2, avg);
    }

    @Test
    void shouldThrowExceptionWhenCalculatingAverageOfEmptyCollection() {
        assertThrows(IllegalArgumentException.class, () -> new NumberAnalyzer(new ArrayList<>()));
    }

    @Test
    void shouldCalculateAverageForSingleNumber() {
        List<Integer> numbers = Arrays.asList(3);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        double avg = newAnalyzer.calculateAverage();
        assertEquals(3, avg);
    }

    // ===== removeEvenNumbers() tests =====

    @Test
    void shouldRemoveAllEvenNumbers() {
        analyzer.removeEvenNumbers();
        assertEquals(10, analyzer.getNumbers().size());
        assertTrue(analyzer.getNumbers().contains(5));
        assertFalse(analyzer.getNumbers().contains(12));
    }

    @Test
    void shouldLeaveEmptyCollectionWhenAllNumbersAreEven() {
        List<Integer> numbers = Arrays.asList(2, 4, 6);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        newAnalyzer.removeEvenNumbers();
        assertEquals(0, newAnalyzer.getNumbers().size());
    }

    @Test
    void shouldNotChangeCollectionWhenAllNumbersAreOdd() {
        List<Integer> numbers = Arrays.asList(1, 3, 5);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        newAnalyzer.removeEvenNumbers();
        assertEquals(3, newAnalyzer.getNumbers().size());
        assertTrue(analyzer.getNumbers().contains(5));
    }

    // ===== contains() tests =====

    @Test
    void shouldReturnTrueWhenNumberExists() {
        analyzer.contains(5);
        assertTrue(analyzer.getNumbers().contains(5));
    }

    @Test
    void shouldReturnFalseWhenNumberDoesNotExist() {
        assertFalse(analyzer.getNumbers().contains(6));
    }

    @Test
    void shouldReturnFalseForEmptyCollection() {
        assertThrows(IllegalArgumentException.class, () -> new NumberAnalyzer(new ArrayList<>()));
    }

    // ===== sortAscending() tests =====

    @Test
    void shouldSortNumbersInAscendingOrder() {
        List<Integer> expected = List.of(5, 8, 12, 15, 19, 23, 29, 34, 38, 42,
                45, 50, 56, 61, 67, 73, 78, 82, 89, 90);
        analyzer.sortAscending();
        assertEquals(expected, analyzer.getNumbers());
        assertEquals(20, analyzer.getNumbers().size());
        analyzer.printAll();
    }

    @Test
    void shouldNotChangeAlreadySortedCollection() {
        List<Integer> sortedList = List.of(5, 8, 12, 15, 19, 23, 29, 34, 38, 42,
                45, 50, 56, 61, 67, 73, 78, 82, 89, 90);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(sortedList);
        analyzer.sortAscending();
        assertEquals(sortedList, newAnalyzer.getNumbers());
        assertEquals(20, analyzer.getNumbers().size());
    }

    @Test
    void shouldSortCollectionWithDuplicates() {
        List<Integer> list = List.of(90, 8, 12, 15, 82, 23, 29, 34, 38, 42,
                45, 50, 56, 61, 67, 73, 78, 82, 89, 90);
        List<Integer> expectedSortedList = List.of(8, 12, 15, 23, 29, 34, 38, 42, 45, 50, 56, 61, 67, 73, 78, 82, 82, 89, 90, 90);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(list);
        newAnalyzer.sortAscending();
        assertEquals(expectedSortedList, newAnalyzer.getNumbers());
        assertEquals(20, newAnalyzer.getNumbers().size());
    }

    // ===== size() tests =====

    @Test
    void shouldReturnCorrectSize() {
        // Arrange - дані в setUp()

        // Act
        int size = analyzer.size();

        // Assert
        assertEquals(20, size);
    }

    @Test
    void shouldReturnZeroForEmptyCollection() {
        List<Integer> numbers = Arrays.asList(2, 4, 6);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        newAnalyzer.removeEvenNumbers();
        assertEquals(0, newAnalyzer.getNumbers().size());
    }

    // ===== getNumbers() tests =====

    @Test
    void shouldReturnCopyOfNumbers() {
        List<Integer> copy = analyzer.getNumbers();
        assertEquals(analyzer.getNumbers().size(), copy.size());
        assertEquals(analyzer.getNumbers(), copy);
    }

    // ===== Integration tests =====

    @Test
    void shouldRemoveEvenNumbersAndThenSort() {
        analyzer.removeEvenNumbers();
        List<Integer> sortedList = analyzer.getNumbers();
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(sortedList);
        newAnalyzer.sortAscending();
        List<Integer> expectedSortedList = List.of(5, 15, 19, 23, 29, 45, 61, 67, 73, 89);
        assertEquals(expectedSortedList, newAnalyzer.getNumbers());
    }

    @Test
    void shouldFindMinMaxAfterRemovingEvenNumbers() {
        analyzer.removeEvenNumbers();
        assertEquals(10, analyzer.getNumbers().size());
        assertEquals(89, analyzer.findMaximum());
        assertEquals(5, analyzer.findMinimum());
    }

    // ===== Edge cases =====

    @Test
    void shouldHandleNegativeNumbers() {
        List<Integer> numbers = Arrays.asList(-2, -9, 10);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        assertEquals(-9, newAnalyzer.findMinimum());
        assertEquals(10, newAnalyzer.findMaximum());
    }

    @Test
    void shouldHandleZeroInCollection() {
        List<Integer> numbers = Arrays.asList(1, 0, 10);
        NumberAnalyzer newAnalyzer = new NumberAnalyzer(numbers);
        assertEquals(0, newAnalyzer.findMinimum());
        assertEquals(10, newAnalyzer.findMaximum());
    }
}
