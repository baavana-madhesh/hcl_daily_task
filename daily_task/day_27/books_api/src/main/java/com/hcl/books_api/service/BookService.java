
package com.hcl.books_api.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.hcl.books_api.dto.BookRequest;
import com.hcl.books_api.dto.BookResponse;
@Service
public class BookService {

    private final Map<Long, BookResponse> books = new HashMap<>();

    private Long nextId = 1L;

    public BookResponse createBook(BookRequest request) {

        Long id = nextId++;

        BookResponse book = new BookResponse(
                id,
                request.title(),
                request.author(),
                request.price()
        );

        books.put(id, book);

        return book;
    }

public List<BookResponse> getAllBooks() {
    return new ArrayList<>(books.values());
}

public Optional<BookResponse> getBookById(Long id) {
    return Optional.ofNullable(books.get(id));
}

public Optional<BookResponse> updateBook(Long id, BookRequest request) {

    if (!books.containsKey(id)) {
        return Optional.empty();
    }

    BookResponse updatedBook = new BookResponse(
            id,
            request.title(),
            request.author(),
            request.price()
    );

    books.put(id, updatedBook);

    return Optional.of(updatedBook);
}

public boolean deleteBook(Long id) {
    return books.remove(id) != null;
}

public List<BookResponse> searchBooks(String title) {

    return books.values()
            .stream()
            .filter(book -> book.title()
                    .toLowerCase()
                    .contains(title.toLowerCase()))
            .toList();
}

}
