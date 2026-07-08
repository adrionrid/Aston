package org.adrionrid.aston.task2.comparator;

import java.util.Comparator;

import org.adrionrid.aston.task2.model.Book;

public class BookPagesComparator implements Comparator<Book> {
    @Override
    public int compare(Book b1, Book b2) {
        return Comparator.comparingInt(Book::getPages).compare(b1, b2);
    }
}
