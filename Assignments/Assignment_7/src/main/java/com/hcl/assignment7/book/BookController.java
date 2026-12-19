package com.hcl.assignment7.book;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository books;
    public BookController(BookRepository books) { this.books = books; }

    public record BookRequest(String title, String author) {}

    @GetMapping public List<Book> getAll() { return books.findAll(); }

    @GetMapping("/{id}") public Book getOne(@PathVariable Long id) {
        return books.findById(id).orElseThrow(() -> new java.util.NoSuchElementException("Book not found"));
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody BookRequest request) {
        return books.save(new Book(request.title(), request.author()));
    }

    @PutMapping("/{id}") public Book update(@PathVariable Long id, @RequestBody BookRequest request) {
        Book book = getOne(id); book.update(request.title(), request.author()); return books.save(book);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { books.delete(getOne(id)); }
}
