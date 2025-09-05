package com.example.LibraryManagement.service.Impl;

import com.example.LibraryManagement.exceptions.ResourceNotFoundException;
import com.example.LibraryManagement.model.Book;
import com.example.LibraryManagement.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


public class BookServiceInMemory implements BookService {
    private static List<Book> books = new ArrayList<>();
    private static int bookCount = 3;

    static {
        books.add(new Book(1, "Clean Code", "Robert C. Martin", "9780132350884", false));
        books.add(new Book(2, "Effective Java", "Joshua Bloch", "9780134685991", false));
        books.add(new Book(3, "Spring in Action", "Craig Walls", "9781617294945", false));
    }


    @Override
    public Book saveBook(Book book) {
        if (book.getTitle() == null || book.getAuthor() == null) {
            return null;
        }
        book.setId(++bookCount);
        books.add(book);
        return book;
    }

    @Override
    public List<Book> getAllBook() {
        return books;
    }

    @Override
    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        throw new ResourceNotFoundException("Book with id " + id + " not found");
    }

    @Override
    public boolean deleteBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                books.remove(book);
                return true;
            }
        }
        return false;
    }

    @Override
    public Book updateBook(int id, Book bookDetails) {
        return null;
    }

    @Override
    public Book barrowBook(int id) {
        Book book = getBookById(id);
        if (book.isBarrowed()) {
            throw new RuntimeException("Book with id " + id + " is already borrowed");
        }
        book.setBarrowed(true);
        return book;
    }

    @Override
    public Book returnBook(int id) {
        Book book = getBookById(id);
        book.setBarrowed(false);
        return book;
    }
}
