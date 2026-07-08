package org.adrionrid.aston.task2.parser;

import java.io.IOException;
import java.util.List;

import org.adrionrid.aston.task2.common.ParsingResult;
import org.adrionrid.aston.task2.model.Student;

public final class StudentDataReader {
    private final FileParsingStrategy strategy;

    public StudentDataReader(FileParsingStrategy strategy) {
        this.strategy = strategy;
    }

    public ParsingResult<Student> readStudents(String filePath) {
        if (filePath == null || filePath.isBlank()) {
            return new ParsingResult<>(List.of(), List.of("Путь к файлу пуст или null!"));
        }

        try {
            return strategy.parse(filePath);
        } catch (IOException e) {
            return new ParsingResult<>(List.of(), List.of("Критическая ошибка ввода-вывода при доступе к файлу: " + e.getMessage()));
        }
    }
}
