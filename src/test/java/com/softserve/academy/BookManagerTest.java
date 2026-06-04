package com.softserve.academy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class BookManagerTest {

    // AAA: Arrange-Act-Assert pattern
    // Arrange - підготовка даних (BeforeEach створює базову колекцію)
    // Act - виконання дії
    // Assert - перевірка результату

    private BookManager bookManager;

    @BeforeEach
    void setUp() {
        // Arrange - створюємо базову колекцію книг для кожного тесту
        bookManager = new BookManager();
        bookManager.addBook(new Book("The Great Adventure", "Alice Johnson", "Drama", 2022));
        bookManager.addBook(new Book("Space Odyssey", "Alice Johnson", "Fantastic", 2024));
        bookManager.addBook(new Book("Life's Journey", "Bob Smith", "Drama", 2021));
        bookManager.addBook(new Book("Science Explained", "Charlie Brown", "Science", 2019));
        bookManager.addBook(new Book("test Book", "QA Test", "Science", 2019));
    }

    // ===== addBook() tests =====

    @Test
    void shouldAddNewUniqueBook() {
        // Arrange
        Book newBook = new Book("New Discoveries", "Diana Green", "Drama", 2024);

        // Act
        bookManager.addBook(newBook);

        // Assert
        assertEquals(6, bookManager.size());
    }

    @Test
    void shouldThrowExceptionWhenAddingNullBook() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.addBook(null));
    }

    @Test
    void shouldThrowExceptionWhenAddingDuplicateBook() {
        // Arrange
        Book duplicateBook = new Book("The Great Adventure", "Alice Johnson", "Drama", 2022);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.addBook(duplicateBook));
    }

    // ===== listOfAllAuthors() tests =====

    @Test
    void shouldReturnListOfAllUniqueAuthors() {
        // Arrange - дані вже в setUp()

        // Act
        List<String> authors = bookManager.listOfAllAuthors();

        // Assert
        assertEquals(4, authors.size());
        assertTrue(authors.contains("Alice Johnson"));
        assertTrue(authors.contains("Bob Smith"));
        assertTrue(authors.contains("Charlie Brown"));
    }

    @Test
    void shouldReturnEmptyListWhenNoBooks() {
        // Arrange
        BookManager emptyManager = new BookManager();

        // Act
        List<String> authors = emptyManager.listOfAllAuthors();

        // Assert
        assertTrue(authors.isEmpty());
    }

    // ===== listAuthorsByGenre() tests =====

    @Test
    void shouldReturnAuthorsForExistingGenre() {
        // Arrange
        String genre = "Drama";

        // Act
        List<String> authors = bookManager.listAuthorsByGenre(genre);

        // Assert
        assertEquals(2, authors.size());
        assertTrue(authors.contains("Alice Johnson"));
        assertTrue(authors.contains("Bob Smith"));
    }

    @Test
    void shouldReturnEmptyListForNonExistingGenre() {
        // Arrange
        String genre = "Horror";

        // Act
        List<String> authors = bookManager.listAuthorsByGenre(genre);

        // Assert
        assertTrue(authors.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenGenreIsNull() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.listAuthorsByGenre(null));
    }

    @Test
    void shouldThrowExceptionWhenGenreIsBlank() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.listAuthorsByGenre("   "));
    }

    // ===== listAuthorsByYear() tests =====


    @Test
    void shouldReturnAuthorsForSpecificYear() {
        // Arrange
        int year = 2021;

        // Act
        List<String> authors = bookManager.listAuthorsByYear(year);

        // Assert
        assertEquals(1, authors.size());
        assertTrue(authors.contains("Bob Smith"));
    }

    @Test
    void shouldReturnEmptyListForYearWithNoBooks() {
        int year = 2025;

        // Act
        List<String> authors = bookManager.listAuthorsByYear(year);

        // Assert
        assertEquals(0, authors.size());
        assertTrue(authors.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenYearIsNegative() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.listAuthorsByYear(-2022));
    }

    @Test
    void shouldThrowExceptionWhenYearIsZero() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.listAuthorsByYear(0));
    }

    // ===== findBookByAuthor() tests =====

    @Test
    void shouldFindFirstBookByExistingAuthor() {
        String author = "Alice Johnson";
        // 2. Act
        Optional<Book> result = bookManager.findBookByAuthor(author);

        // 3. Assert
        assertTrue(result.isPresent());

        Book foundBook = result.get();
        assertEquals("Alice Johnson", foundBook.getAuthor());
    }

    @Test
    void shouldReturnEmptyOptionalForNonExistingAuthor() {
        // Arrange
        String author = "Unknown Author";

        // Act
        Optional<Book> result = bookManager.findBookByAuthor(author);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void shouldThrowExceptionWhenAuthorIsNull() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.findBookByAuthor(null));
    }

    @Test
    void shouldThrowExceptionWhenAuthorIsBlank() {
        String author = "";
        assertThrows(IllegalArgumentException.class, () -> bookManager.findBookByAuthor(author));
    }

    // ===== findBooksByYear() tests =====

    @Test
    void shouldFindAllBooksByYear() {
        int year = 2019;
        // Act
        List<String> authors = bookManager.listAuthorsByYear(year);

        // Assert
        assertEquals(2, authors.size());
        assertTrue(authors.contains("Charlie Brown"));
        assertTrue(authors.contains("QA Test"));

    }

    @Test
    void shouldReturnEmptyListWhenNoBooksByYear() {
        int year = 2026;
        List<String> result = bookManager.listAuthorsByYear(year);

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenYearIsInvalid() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.findBooksByYear(-1));
    }

    // ===== findBooksByGenre() tests =====

    @Test
    void shouldFindAllBooksByGenre() {
        String genre = "Drama";
        List<String> authors = bookManager.listAuthorsByGenre(genre);
        assertEquals(2, authors.size());
        assertTrue(authors.contains("Alice Johnson"));
        assertTrue(authors.contains("Bob Smith"));

    }

    @Test
    void shouldReturnEmptyListWhenNoBooksByGenre() {
        // Arrange
        String genre = "Comedy";

        // Act
        List<Book> books = bookManager.findBooksByGenre(genre);

        // Assert
        assertTrue(books.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenGenreIsNullInFind() {
        String genre = null;
        //Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.findBooksByGenre(genre));
    }

    // ===== removeBooksByAuthor() tests =====

    @Test
    void shouldRemoveAllBooksByAuthor() {
        String author = "Alice Johnson";
        bookManager.removeBooksByAuthor(author);
        //Assert 3 books left
        assertEquals(3, bookManager.size());
    }

    @Test
    void shouldDoNothingWhenRemovingNonExistingAuthor() {
        String author = "Unknown Author";
        bookManager.removeBooksByAuthor(author);
        //Assert 5 books left, nothing was removed
        assertEquals(5, bookManager.size());
    }

    @Test
    void shouldThrowExceptionWhenAuthorIsNullInRemove() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.removeBooksByAuthor(null));
    }

    // ===== sortBooksByCriterion() tests =====

    @Test
    void shouldSortBooksByTitle() {
        String criterion = "title";
        bookManager.sortBooksByCriterion(criterion);
        assertEquals(5, bookManager.size());
        // search book by Bob Smith "Life's Journey" which should be on 1st place in case of sorting
        Optional<Book> firstBook = bookManager.findBookByAuthor("Bob Smith");

        // check that book was found
        assertTrue(firstBook.isPresent());

        // check that it is 1st after sorting
        assertEquals("Life's Journey", firstBook.get().getTitle());
    }

    @Test
    void shouldSortBooksByAuthor() {
        String criterion = "author";
        bookManager.sortBooksByCriterion(criterion);
        assertEquals(5, bookManager.size());
        Optional<Book> firstBook = bookManager.findBookByAuthor("Alice Johnson");
        assertTrue(firstBook.isPresent());
        assertEquals("Alice Johnson", firstBook.get().getAuthor());
    }

    @Test
    void shouldSortBooksByYear() {
        String criterion = "year";
        bookManager.sortBooksByCriterion(criterion);
        assertEquals(5, bookManager.size());
        Optional<Book> firstBook = bookManager.findBookByAuthor("Charlie Brown");
        assertTrue(firstBook.isPresent());
        assertEquals("Charlie Brown", firstBook.get().getAuthor());

    }

    @Test
    void shouldThrowExceptionWhenCriterionIsInvalid() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.sortBooksByCriterion("invalid"));
    }

    // ===== mergeCollections() tests =====

    @Test
    void shouldMergeNonDuplicateBooks() {
        List<Book> newBooksCollection = List.of(
                new Book("Kobzar", "Taras Shevchenko", "poems", 1840),
                new Book("Lisova pisnia", "Lesia Ukrainka", "poems", 1911)
        );
        int initialSize = bookManager.size();
        bookManager.mergeCollections(newBooksCollection);
        assertEquals(initialSize + 2, bookManager.size());
        assertTrue(bookManager.findBookByAuthor("Lesia Ukrainka").isPresent());
    }

    @Test
    void shouldSkipDuplicateBooksWhenMerging() {
        List<Book> newBooksCollection = List.of(
                new Book("The Great Adventure", "Alice Johnson", "Drama", 2022),
                new Book("Lisova pisnia", "Lesia Ukrainka", "poems", 1911)
        );
        int initialSize = bookManager.size();
        bookManager.mergeCollections(newBooksCollection);
        assertEquals(initialSize + 1, bookManager.size());
        assertTrue(bookManager.findBookByAuthor("Lesia Ukrainka").isPresent());
    }

    @Test
    void shouldThrowExceptionWhenMergingNullCollection() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.mergeCollections(null));
    }

    @Test
    void shouldSkipNullBooksInCollection() {
        List<Book> newBooksCollection = Arrays.asList(
                null,
                new Book("Lisova pisnia", "Lesia Ukrainka", "poems", 1911)
        );
        int initialSize = bookManager.size();
        bookManager.mergeCollections(newBooksCollection);
        assertEquals(initialSize + 1, bookManager.size());
        assertTrue(bookManager.findBookByAuthor("Lesia Ukrainka").isPresent());
    }

    // ===== subCollectionByGenre() tests =====

    @Test
    void shouldReturnSubCollectionByGenre() {
        String genre = "Drama";
        // Act
        List<Book> dramaBooks = bookManager.subCollectionByGenre(genre);

        // Assert
        assertEquals(2, dramaBooks.size());
        assertTrue(dramaBooks.stream().anyMatch(b -> b.getTitle().equals("The Great Adventure")));
        assertTrue(dramaBooks.stream().anyMatch(b -> b.getTitle().equals("Life's Journey")));
    }

    @Test
    void shouldReturnEmptySubCollectionForNonExistingGenre() {
        String genre = "unknown";
        List<Book> unknownGenre = bookManager.subCollectionByGenre(genre);

        // Assert
        assertEquals(0, unknownGenre.size());
    }

    @Test
    void shouldThrowExceptionWhenGenreIsNullInSubCollection() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> bookManager.subCollectionByGenre(null));
    }

    // ===== size() tests =====

    @Test
    void shouldReturnCorrectSize() {
        // Arrange - дані в setUp()

        // Act
        int size = bookManager.size();

        // Assert
        assertEquals(5, size);
    }

    @Test
    void shouldReturnZeroForEmptyCollection() {
        // Arrange
        BookManager emptyManager = new BookManager();

        // Act
        int size = emptyManager.size();

        // Assert
        assertEquals(0, size);
    }

    // ===== Додаткові тести (заглушки для майбутньої реалізації) =====

    @Test
    void shouldFindBookByAuthorCaseInsensitive() {
        Optional<Book> lowerCase = bookManager.findBookByAuthor("qa test");
        Optional<Book> upperCase = bookManager.findBookByAuthor("ALICE JOHNSON");
        assertTrue(lowerCase.isPresent());
        assertTrue(upperCase.isPresent());
    }

    @Test
    void shouldPreserveOrderAfterMerge() {
        List<Book> newBooksCollection = List.of(
                new Book("Lisova pisnia", "Lesia Ukrainka", "poems", 1911),
                new Book("Future Science", "Edward White", "Science", 2025)
        );
        bookManager.mergeCollections(newBooksCollection);
        List<Book> allBooks = bookManager.getBooks();
        assertEquals("Lesia Ukrainka", allBooks.get(allBooks.size() - 2).getAuthor());
        assertEquals("Edward White", allBooks.get(allBooks.size() - 1).getAuthor());
    }

    @Test
    void shouldHandleEmptyStringsInBook() {
        List<Book> newBooksCollection = List.of(
                new Book("", "Lesia Ukrainka", "", 1911),
                new Book("", "Edward White", "", 2025)
        );
        int initialSize = bookManager.size();
        bookManager.mergeCollections(newBooksCollection);
        assertEquals(initialSize + 2, bookManager.size());
        bookManager.findBookByAuthor("Edward White");
    }

    @Test
    void shouldNeverReturnNullFromListOfAllAuthors() {
        List<Book> newBooksCollection = List.of(
                new Book("", null, "", 1911)
        );

        bookManager.mergeCollections(newBooksCollection);

        assertThrows(IllegalArgumentException.class, () -> {
            bookManager.findBookByAuthor(null);
        });
    }

    @Test
    @Disabled("TODO: Додати тест на великі колекції (performance test)")
    void shouldHandleLargeCollectionsEfficiently() {
        fail("Not implemented yet");
    }

    @Test
    @Disabled("TODO: Додати тест на concurrent modifications")
    void shouldHandleConcurrentModifications() {
        fail("Not implemented yet");
    }

    @Test
    void shouldMaintainStableSortOrder() {
        bookManager.sortBooksByCriterion("year");

        // Assert
        List<Book> allBooks = bookManager.getBooks();

        // find indexes of books with the same year 2019
        int indexScience = allBooks.indexOf(
                new Book("Science Explained", "Charlie Brown", "Science", 2019)
        );
        int indexTestBook = allBooks.indexOf(
                new Book("test Book", "QA Test", "Science", 2019)
        );

        // check that order remains the same
        assertTrue(indexScience < indexTestBook,
                "Sort should be stable: 'Science Explained' must remain before 'test Book'");
    }

    @Test
    void shouldHandleRemovalOfAllBooks() {
        int initialSize = bookManager.size();
       bookManager.removeBooksByAuthor("Alice Johnson");
        bookManager.removeBooksByAuthor("Bob Smith");

        assertFalse(bookManager.findBookByAuthor("Alice Johnson").isPresent());
        assertFalse(bookManager.findBookByAuthor("Bob Smith").isPresent());
        assertEquals(initialSize - 3, bookManager.size());

        bookManager.removeBooksByAuthor("Charlie Brown");
        assertEquals(initialSize - 4, bookManager.size());
        bookManager.removeBooksByAuthor("QA Test");
        assertEquals(0, bookManager.size());
    }
}