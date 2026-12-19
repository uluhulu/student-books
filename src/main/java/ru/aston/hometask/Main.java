package ru.aston.hometask;

import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        StudentLoader.load("students.json").stream()
                .peek(System.out::println)                       
                .map(Student::getBooks)                          
                .flatMap(List::stream)                           
                .sorted()                                        
                .distinct()                                      
                .filter(book -> book.getYear() > 2000)          
                .limit(3)                                        
                .map(Book::getYear)                              
                .findFirst()                                     
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Книга, выпущенная после 2000 года, отсутствует"));
    }
}