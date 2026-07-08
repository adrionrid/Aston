package org.adrionrid.aston.task2.parser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import org.adrionrid.aston.task2.common.ParsingResult;
import org.adrionrid.aston.task2.model.Book;
import org.adrionrid.aston.task2.model.Student;
import org.adrionrid.aston.task2.validator.StudentValidationService;

public class CsvParsingStrategy implements FileParsingStrategy {
    private final StudentValidationService validationService;
    
    private static final Pattern CSV_PATTERN = Pattern.compile("""
        ,                  # Находим разделительную запятую
        (?=                # Начало опережающей проверки (lookahead)
          (?:[^"]*"[^"]*") # Ищем исключительно чётное количество кавычек
          *[^"]*$          # вплоть до самого конца строки
        )                  # Результат: запятая внутри кавычек будет проигнорирована
        """, Pattern.COMMENTS);

    public CsvParsingStrategy(StudentValidationService validationService) {
        this.validationService = validationService;
    }

    @Override
    public ParsingResult<Student> parse(String fileName) throws IOException {
        var students = new ArrayList<Student>();
        var errors = new ArrayList<String>(); 
        
        try (var is = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) throw new IOException("Файл не найден в ресурсах: " + fileName);
            try (var reader = new BufferedReader(new InputStreamReader(is))) {
                String line;
                int lineNumber = 0;
                while ((line = reader.readLine()) != null) {
                    lineNumber++;
                    parseLine(line, lineNumber, students, errors);
                }
            }
        }
        return new ParsingResult<>(students, errors);
    }

    private void parseLine(String line, int lineNum, List<Student> students, List<String> errors) {
        if (line.isBlank()) return;

        var studentParts = line.split(",", 2);
        var name = studentParts[0].trim();
        var books = new ArrayList<Book>();

        if (studentParts.length == 2 && !studentParts[1].isBlank()) {
            var booksArray = studentParts[1].split(";");
            for (var bookData : booksArray) {
                parseSingleBook(bookData, lineNum, books, errors);
            }
        }

        try {
            var student = new Student(name, books);
            var validationError = validationService.getValidationError(student);
            
            if (validationError == null) {
                students.add(student);
            } else {
                errors.add(String.format("Строка %d: %s", lineNum, validationError));
            }
        } catch (Exception e) {
            errors.add(String.format("Строка %d: Критическая ошибка создания студента -> %s", lineNum, e.getMessage()));
        }
    }

    private void parseSingleBook(String bookData, int lineNum, List<Book> books, List<String> errors) {
        var bookParts = CSV_PATTERN.split(bookData);
        
        if (bookParts.length < 3) {
            errors.add(String.format("Строка %d: Неверный формат книги '%s'. Ожидалось: Название,Страницы,Год", lineNum, bookData.trim()));
            return;
        }

        try {
            var title = bookParts[0].trim().replaceAll("^\"|\"$", "");
            var pages = Integer.parseInt(bookParts[1].trim());
            var year = Integer.parseInt(bookParts[2].trim());
            books.add(new Book(title, pages, year));
        } catch (NumberFormatException e) {
            String errorMsg = String.format("Числовые поля книги содержат буквы в записи '%s'", bookData.trim());
            errors.add(String.format("Строка %d: %s", lineNum, errorMsg));
        } catch (IllegalArgumentException e) {
            errors.add(String.format("Строка %d: Ошибка свойств книги -> %s", lineNum, e.getMessage()));
        }
    }
}
