package org.adrionrid.aston.task2.model;

import java.util.Objects;

public final class Book {
    private final String title;
    private final int pages;
    private final int year;

    public Book(String title, int pages, int year) {
        this.title = Objects.requireNonNull(title, "Название книги не может быть null");
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть больше 0: " + pages);
        }
        this.pages = pages;
        this.year = year;
    }

    public String getTitle() { return title; }
    public int getPages() { return pages; }
    public int getYear() { return year; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        var book = (Book) o;
        return pages == book.pages && year == book.year && Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, pages, year);
    }

    @Override
    public String toString() {
        return String.format("'%s' (%d стр., %d г.)", title, pages, year);
    }
}
