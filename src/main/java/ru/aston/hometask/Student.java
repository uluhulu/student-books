package ru.aston.hometask;

import java.util.List;
import java.util.Objects;

public record Student(String name, List<Book> books) {

    public static final int MIN_BOOKS = 5;

    public Student {
        Objects.requireNonNull(name, "name не может быть null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name не может быть пустым");
        }
        Objects.requireNonNull(books, "books не может быть null");
        if (books.size() < MIN_BOOKS) {
            throw new IllegalArgumentException(
                    "У студента " + name + " должно быть минимум " + MIN_BOOKS + " книг, а не " + books.size());
        }
        books = List.copyOf(books);   // защитная копия, список неизменяемый
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', books=" + books + "}";
    }
}