package ru.aston.hometask;

import java.io.IOException;
import java.util.List;

public class Main {

    private static final int YEAR_THRESHOLD = 2000;
    private static final int BOOKS_LIMIT = 3;

    public static void main(String[] args) throws IOException {
        StudentLoader.load("students.json").stream()
                .peek(System.out::println)                           // каждый студент (toString)
                .map(Student::books)                                 // список книг студента
                .flatMap(List::stream)                               // книги
                .sorted()                                            // по страницам (и далее по полям)
                .distinct()                                          // уникальные (equals/hashCode)
                .filter(book -> book.year() > YEAR_THRESHOLD)        // после 2000 года
                .limit(BOOKS_LIMIT)                                  // 3 элемента
                .map(Book::year)                                     // годы выпуска
                .findFirst()                                         // короткое замыкание -> Optional<Integer>
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Книга, выпущенная после " + YEAR_THRESHOLD + " года, отсутствует"));
    }
}