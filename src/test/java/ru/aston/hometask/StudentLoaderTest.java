package ru.aston.hometask;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentLoaderTest {

    @Test
    void loadsStudentsWithAtLeastFiveBooks() throws IOException {
        List<Student> students = StudentLoader.load("students.json");
        assertFalse(students.isEmpty());
        assertTrue(students.stream().allMatch(s -> s.books().size() >= Student.MIN_BOOKS));
    }

    @Test
    void missingFileGivesReadableError() {
        IOException e = assertThrows(IOException.class, () -> StudentLoader.load("nope.json"));
        assertTrue(e.getMessage().contains("nope.json"));
    }
}