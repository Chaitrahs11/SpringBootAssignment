package com.example.LibraryManagement.service.Impl;

import com.example.LibraryManagement.exceptions.AlreadyBookBarrowed;
import com.example.LibraryManagement.exceptions.ResourceNotFoundException;
import com.example.LibraryManagement.model.Book;
import com.example.LibraryManagement.repository.BookRepository;
import com.example.LibraryManagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    BookRepository bookRepository;
    @Override
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBook() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(int id) {
       Optional<Book> book=bookRepository.findById(id);
       if(book.isPresent()){
           return book.get();
       }
    throw new ResourceNotFoundException("Book with id"+id+ "not found ");
    }




    @Override
    public boolean deleteBook(int id) {
        Optional<Book> book=bookRepository.findById(id);
        if (book.isPresent()){
            bookRepository.deleteById(id);
            return true;
        }
        throw new ResourceNotFoundException("Book with id"+id+ "not found ");
    }

    @Override
    public Book updateBook(int id, Book bookDetails) {
        Optional<Book> existingBookOpt = bookRepository.findById(id);

        if (existingBookOpt.isPresent()) {
            Book existingBook = existingBookOpt.get();

            // Update fields
            existingBook.setTitle(bookDetails.getTitle());
            existingBook.setAuthor(bookDetails.getAuthor());
            existingBook.setIsbn(bookDetails.getIsbn());
            existingBook.setBarrowed(bookDetails.isBarrowed());
            // Add more setters if your Book model has more fields

            return bookRepository.save(existingBook);
        }

        throw new ResourceNotFoundException("Book with id " + id + " not found ");
    }

    @Override
    public Book barrowBook(int id) {
        Optional<Book> books=bookRepository.findById(id);
        if(books.isPresent()){
            Book book=books.get();
            if(book.isBarrowed()){
                throw new AlreadyBookBarrowed("Book with id"+id+"already Barrowed");
            }
            book.setBarrowed(true);
            return bookRepository.save(book);
        }
        throw new ResourceNotFoundException("Book with id"+id+ "not found ");
    }

    @Override
    public Book returnBook(int id) {
        Optional<Book> books=bookRepository.findById(id);
        if(books.isPresent()){
            Book book=books.get();
            book.setBarrowed(false);
            return bookRepository.save(book);
        }

        throw new ResourceNotFoundException("Book with id"+id+ "not found ");
    }
}
