package org.adrionrid.aston.task2.model;

import java.util.List;
import java.util.Objects;

public final class Student {
    private final String name;
    private final List<Book> books; 

    public Student(String name, List<Book> books) {
        this.name = Objects.requireNonNull(name, "Имя студента не может быть null");
        this.books = List.copyOf(books); 
    }

    public String getName() { return name; }
    public List<Book> getBooks() { return books; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        var student = (Student) o;
        return Objects.equals(name, student.name) && Objects.equals(books, student.books);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, books);
    }

    @Override
    public String toString() {
        return "Студент: " + name + ", Книги: " + books;
    }
}
