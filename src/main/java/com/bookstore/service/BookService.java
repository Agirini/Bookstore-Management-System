package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    public Page<Book> getAllBooks(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public Book getBookById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }

    public Book addBook(Book book) {
        return repo.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book existing = getBookById(id);
        existing.setPrice(book.getPrice());
        existing.setStock(book.getStock());
        return repo.save(existing);
    }

    public void deleteBook(Long id) {
        repo.deleteById(id);
    }
}
