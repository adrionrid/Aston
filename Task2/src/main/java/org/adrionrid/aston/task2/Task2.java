package org.adrionrid.aston.task2;

import java.util.List;

import org.adrionrid.aston.task2.comparator.BookPagesComparator;
import org.adrionrid.aston.task2.model.Book;
import org.adrionrid.aston.task2.model.Student;
import org.adrionrid.aston.task2.parser.CsvParsingStrategy;
import org.adrionrid.aston.task2.parser.StudentDataReader;
import org.adrionrid.aston.task2.validator.StudentValidationService;

public class Task2 {
    public static void main(String[] args) {
        var validationService = new StudentValidationService();
        var csvReader = new StudentDataReader(new CsvParsingStrategy(validationService));
        
        var result = csvReader.readStudents("students.txt");

        if (result.hasErrors()) {
            System.out.println("=== ОБНАРУЖЕНЫ ПРОБЛЕМЫ ПРИ ЧТЕНИИ ФАЙЛА ===");
            result.getErrors().forEach(System.out::println); 
            System.out.println(); 
        }

        System.out.println("=== РАБОТА СТРИМА И ВЫВОД РЕЗУЛЬТАТОВ ===");
        executeStreamPipeline(result.getData());
    }

    private static void executeStreamPipeline(List<Student> students) {
        students.stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .sorted(new BookPagesComparator())
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("\nРезультат стрима -> Год выпуска найденной книги: " + year),
                        () -> System.out.println("\nРезультат стрима -> Книга, выпущенная после 2000 года, отсутствует в списке")
                );
    }
}
