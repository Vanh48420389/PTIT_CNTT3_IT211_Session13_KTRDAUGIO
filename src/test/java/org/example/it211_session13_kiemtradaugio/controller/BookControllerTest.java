package org.example.it211_session13_kiemtradaugio.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.it211_session13_kiemtradaugio.exception.BookNotFoundException;
import org.example.it211_session13_kiemtradaugio.model.entity.Book;
import org.example.it211_session13_kiemtradaugio.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BookService bookService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllBooks_returns200AndJsonList() throws Exception {
        when(bookService.getAllBooks()).thenReturn(Arrays.asList(new Book(), new Book()));

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getBookById_found_returns200AndJson() throws Exception {
        Book book = new Book(1L, "Title", "Author", "IT", 10);
        when(bookService.getBookById(1L)).thenReturn(book);

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Title"));
    }

    @Test
    void getBookById_notFound_returns404() throws Exception {
        when(bookService.getBookById(99L)).thenThrow(new BookNotFoundException("Not found"));

        mockMvc.perform(get("/api/books/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }

    @Test
    void createBook_returns201AndCreatedObject() throws Exception {
        Book bookInput = new Book(null, "Title", "Author", "IT", 10);
        Book bookOutput = new Book(1L, "Title", "Author", "IT", 10);

        when(bookService.createBook(any(Book.class))).thenReturn(bookOutput);

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(bookInput)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.title").value("Title"));
    }
}