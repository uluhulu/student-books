package ru.aston.hometask;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void sameFieldsMeansEqualAndCompareZero() {
        Book a = new Book("A", "X", 100, 2010);
        Book b = new Book("A", "X", 100, 2010);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals(0, a.compareTo(b));
    }

    @Test
    void samePagesDifferentBooksAreNotZeroInCompareTo() {
        Book a = new Book("A", "X", 100, 2010);
        Book b = new Book("B", "X", 100, 2010);
        assertNotEquals(a, b);
        assertNotEquals(0, a.compareTo(b));
    }

    @Test
    void sortedByPagesFirst() {
        List<Book> books = new ArrayList<>(List.of(
                new Book("Thick", "X", 900, 2001),
                new Book("Thin", "X", 100, 2001)));
        books.sort(null);
        assertEquals("Thin", books.get(0).title());
    }

    @Test
    void invalidValuesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Book(" ", "X", 100, 2010));
        assertThrows(IllegalArgumentException.class, () -> new Book("A", "X", 0, 2010));
        assertThrows(NullPointerException.class, () -> new Book("A", null, 100, 2010));
    }
}