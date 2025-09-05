package com.example.LibraryManagement.service;

import com.example.LibraryManagement.model.Book;

import java.util.List;

public interface BookService {


    Book saveBook(Book book);
    List<Book> getAllBook();
    Book getBookById(int id);
    boolean deleteBook(int id);

    Book updateBook(int id, Book bookDetails);

    Book barrowBook(int id);
    Book returnBook(int id);

}
