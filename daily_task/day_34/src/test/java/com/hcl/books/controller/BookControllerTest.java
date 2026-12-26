package com.hcl.books.controller;

import com.hcl.books.entity.Book;
import com.hcl.books.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
@Import(com.hcl.books.config.SecurityConfig.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Test
    @WithMockUser(roles = "MENTEE")
    void getBooksReturns200() throws Exception {
        when(bookService.getAllBooks()).thenReturn(
                List.of(new Book(1L, "Effective Java", "Joshua Bloch", 650.0)));

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Effective Java"))
                .andExpect(jsonPath("$[0].price").value(650.0));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createBookReturns201() throws Exception {
        when(bookService.createBook(any(Book.class)))
                .thenReturn(new Book(2L, "Spring in Action", "Craig Walls", 700.0));

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Spring in Action",
                                  "author": "Craig Walls",
                                  "price": 700
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.title").value("Spring in Action"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void invalidBookReturns400() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "",
                                  "author": "Craig Walls",
                                  "price": -10
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unauthenticatedRequestReturns401() throws Exception {
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "MENTEE")
    void nonAdminCannotCreateBookReturns403() throws Exception {
        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "title": "Spring",
                                  "author": "Craig",
                                  "price": 500
                                }
                                """))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "MENTEE")
    void missingBookReturns404() throws Exception {
        when(bookService.getBookById(999L))
                .thenThrow(new org.springframework.web.server.ResponseStatusException(
                        org.springframework.http.HttpStatus.NOT_FOUND, "Book not found"));

        mockMvc.perform(get("/api/books/999"))
                .andExpect(status().isNotFound());
    }
}
