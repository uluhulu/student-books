package ru.aston.hometask;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private static List<Book> books(int count) {
        return IntStream.rangeClosed(1, count)
                .mapToObj(i -> new Book("Book " + i, "Author", 100 + i, 2000 + i))
                .toList();
    }

    @Test
    void studentWithFiveBooksIsCreated() {
        assertEquals(5, new Student("Иван", books(5)).books().size());
    }

    @Test
    void tooFewBooksAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Student("Иван", books(4)));
        assertThrows(IllegalArgumentException.class, () -> new Student("Иван", List.of()));
    }

    @Test
    void nullBooksAreRejected() {
        assertThrows(NullPointerException.class, () -> new Student("Иван", null));
    }

    @Test
    void booksCannotBeChangedFromOutside() {
        List<Book> source = new ArrayList<>(books(5));
        Student student = new Student("Иван", source);
        source.clear();
        assertEquals(5, student.books().size());
        assertThrows(UnsupportedOperationException.class, () -> student.books().clear());
    }
}