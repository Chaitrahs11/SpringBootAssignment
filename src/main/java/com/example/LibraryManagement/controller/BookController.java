package com.example.LibraryManagement.controller;

import com.example.LibraryManagement.exceptions.ResourceNotFoundException;
import com.example.LibraryManagement.model.Book;
import com.example.LibraryManagement.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/book")
public class BookController {
    private static final Logger logger = LoggerFactory.getLogger(BookController.class);
    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<Book> saveBook(@RequestBody Book book) {
        if (book == null) {
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<Book>(bookService.saveBook(book), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Book> getAllBook() {
        return bookService.getAllBook();

    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        try {
            return bookService.getBookById(id);
        } catch (ResourceNotFoundException resourceNotFoundException) {
            logger.warn(resourceNotFoundException.getMessage());
            throw resourceNotFoundException;
        }
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<Book> updateTodo(@PathVariable int id, @RequestBody Book book){

        return new ResponseEntity<Book>(bookService.updateBook(id,book), HttpStatus.OK);
    }

    @PutMapping("/{id}/borrow")
    public ResponseEntity<Book> borrowBook(@PathVariable int id) {
        logger.info("Book succesfully barrowed");
        return new ResponseEntity<>(bookService.barrowBook(id), HttpStatus.OK);

    }




    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBookById(@PathVariable int id) {
        bookService.deleteBook(id);
        return new ResponseEntity<>("removed succesfully", HttpStatus.OK);

    }


    @PutMapping("/{id}/return")
    public ResponseEntity<Book> returnBook(@PathVariable int id) {

        return new ResponseEntity<>(bookService.returnBook(id), HttpStatus.OK);
    }
}
