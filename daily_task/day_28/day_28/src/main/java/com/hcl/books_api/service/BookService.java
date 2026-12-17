package com.hcl.books_api.service;

import com.hcl.books_api.dto.BookRequest;
import com.hcl.books_api.dto.BookResponse;
import com.hcl.books_api.exception.BookNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookService {
    private final Map<Long, BookResponse> books = new LinkedHashMap<>();
    private long nextId = 1;

    public BookService() {
        // A couple of starter records for quick GET/search testing.
        BookResponse first = new BookResponse(nextId++, "Java Fundamentals", "Herbert Schildt",
                new java.math.BigDecimal("650.00"), "9780071809252");
        BookResponse second = new BookResponse(nextId++, "Effective Java", "Joshua Bloch",
                new java.math.BigDecimal("850.00"), "9780134685991");
        books.put(first.id(), first);
        books.put(second.id(), second);
    }

    public BookResponse create(BookRequest request) {
        BookResponse book = new BookResponse(nextId++, request.title(), request.author(),
                request.price(), request.isbn());
        books.put(book.id(), book);
        return book;
    }

    public List<BookResponse> getAll() {
        return new ArrayList<>(books.values());
    }

    public BookResponse getById(Long id) {
        BookResponse book = books.get(id);
        if (book == null) throw new BookNotFoundException(id);
        return book;
    }

    public BookResponse update(Long id, BookRequest request) {
        if (!books.containsKey(id)) throw new BookNotFoundException(id);
        BookResponse updated = new BookResponse(id, request.title(), request.author(),
                request.price(), request.isbn());
        books.put(id, updated);
        return updated;
    }

    public void delete(Long id) {
        if (books.remove(id) == null) throw new BookNotFoundException(id);
    }

    public List<BookResponse> searchByTitle(String title) {
        return books.values().stream()
                .filter(book -> book.title().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }
}
