package com.library.librarymanagement.service;

import com.library.librarymanagement.dto.PublicationSummaryDTO;
import com.library.librarymanagement.entity.Book;
import com.library.librarymanagement.entity.Genre;
import com.library.librarymanagement.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // Add Book
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // Get All Books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get Book By ID
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    // Update Book
    public Book updateBook(Long id, Book updatedBook) {
        Book existing = getBookById(id);

        existing.setTitle(updatedBook.getTitle());
        existing.setAuthor(updatedBook.getAuthor());
        existing.setPublication(updatedBook.getPublication());
        existing.setPublicationYear(updatedBook.getPublicationYear());
        existing.setAvailableCopies(updatedBook.getAvailableCopies());
        existing.setGenre(updatedBook.getGenre());

        return bookRepository.save(existing);
    }

    // Delete Book
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    // Find By Author (Stream API)
    public List<Book> findByAuthor(String authorName) {
        return bookRepository.findAll()
                .stream()
                // guard against null author in the entity to avoid NPE
                .filter(book -> book.getAuthor() != null && book.getAuthor().equalsIgnoreCase(authorName))
                .toList();
    }

    // Find By Genre (Stream API)
    public List<Book> findByGenre(Genre genre) {
        return bookRepository.findAll()
                .stream()
                .filter(book -> book.getGenre() == genre)
                .toList();
    }

    // Find By Publication (Stream API)
    public List<Book> findByPublication(String publication) {
        return bookRepository.findAll()
                .stream()
                // guard against null publication in the entity to avoid NPE
                .filter(book -> book.getPublication() != null && book.getPublication().equalsIgnoreCase(publication))
                .toList();
    }

    // Publication Summary (Stream API)
    public PublicationSummaryDTO getPublicationSummary(String publication) {

        List<Book> books = findByPublication(publication);

        long totalBooks = books.size();

        int totalCopies = books.stream()
                // treat null availableCopies as 0 to avoid NPE from unboxing
                .mapToInt(book -> book.getAvailableCopies() != null ? book.getAvailableCopies() : 0)
                .sum();

        return new PublicationSummaryDTO(publication, totalBooks, totalCopies);
    }
}
