package org.adrionrid.aston.task2.validator;

import org.adrionrid.aston.task2.model.Student;

public final class StudentValidationService {
    private static final int DEFAULT_MIN_BOOKS = 5;

    public String getValidationError(Student student) {
        if (student.getBooks().size() < DEFAULT_MIN_BOOKS) {
            return String.format("Студент '%s' имеет %d книг(и). Минимальный лимит: %d", 
                student.getName(), student.getBooks().size(), DEFAULT_MIN_BOOKS);
        }
        return null; 
    }
}
