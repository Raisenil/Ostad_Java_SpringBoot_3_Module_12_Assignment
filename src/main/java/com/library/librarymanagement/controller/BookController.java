package com.library.librarymanagement.controller;

import com.library.librarymanagement.dto.PublicationSummaryDTO;
import com.library.librarymanagement.entity.Book;
import com.library.librarymanagement.entity.Genre;
import com.library.librarymanagement.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // POST
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    // GET All
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // GET By ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    // PUT
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "Book deleted successfully";
    }

    // Find by Author
    @GetMapping("/author/{authorName}")
    public List<Book> findByAuthor(@PathVariable String authorName) {
        return bookService.findByAuthor(authorName);
    }

    // Find by Genre
    @GetMapping("/genre/{genre}")
    public List<Book> findByGenre(@PathVariable Genre genre) {
        return bookService.findByGenre(genre);
    }

    // Find by Publication
    @GetMapping("/publication/{publication}")
    public List<Book> findByPublication(@PathVariable String publication) {
        return bookService.findByPublication(publication);
    }

    // Publication Summary
    @GetMapping("/publication/{publication}/summary")
    public PublicationSummaryDTO getPublicationSummary(@PathVariable String publication) {
        return bookService.getPublicationSummary(publication);
    }
}
