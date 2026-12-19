package ru.aston.hometask;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private List<Book> books = new ArrayList<>();

    public Student() { }   // нужен Jackson

    public Student(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public String getName() { return name; }
    public List<Book> getBooks() { return books; }

    public void setName(String name) { this.name = name; }
    public void setBooks(List<Book> books) { this.books = books; }

    @Override
    public String toString() {
        return "Student{name='" + name + "', books=" + books + "}";
    }
}