package ru.aston.hometask;

import java.util.Comparator;
import java.util.Objects;

public record Book(String title, String author, int pages, int year) implements Comparable<Book> {

    // сначала страницы, затем остальные поля: compareTo == 0 только если книги равны по equals
    private static final Comparator<Book> NATURAL_ORDER = Comparator
            .comparingInt(Book::pages)
            .thenComparing(Book::title)
            .thenComparing(Book::author)
            .thenComparingInt(Book::year);

    public Book {
        requireText(title, "title");
        requireText(author, "author");
        if (pages <= 0) {
            throw new IllegalArgumentException("pages должно быть больше 0: " + pages);
        }
        if (year <= 0) {
            throw new IllegalArgumentException("year должен быть больше 0: " + year);
        }
    }

    @Override
    public int compareTo(Book other) {
        return NATURAL_ORDER.compare(this, other);
    }

    @Override
    public String toString() {
        return "Book{" + title + ", " + author + ", " + pages + " стр., " + year + "}";
    }

    private static void requireText(String value, String field) {
        Objects.requireNonNull(value, field + " не может быть null");
        if (value.isBlank()) {
            throw new IllegalArgumentException(field + " не может быть пустым");
        }
    }
}