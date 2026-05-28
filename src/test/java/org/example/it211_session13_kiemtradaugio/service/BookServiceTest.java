package org.example.it211_session13_kiemtradaugio.service;

import org.example.it211_session13_kiemtradaugio.exception.BookNotFoundException;
import org.example.it211_session13_kiemtradaugio.model.entity.Book;
import org.example.it211_session13_kiemtradaugio.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getAllBooks_returnList() {
        List<Book> mockBooks = Arrays.asList(new Book(), new Book());
        when(bookRepository.findAll()).thenReturn(mockBooks);

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void getBookById_found() {
        Book book = new Book(1L, "Title", "Author", "IT", 10);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertNotNull(result);
        assertEquals("Title", result.getTitle());
    }

    @Test
    void getBookById_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.getBookById(1L));
    }

    @Test
    void createBook_success() {
        Book bookToSave = new Book(null, "Title", "Author", "IT", 10);
        Book savedBook = new Book(1L, "Title", "Author", "IT", 10);
        when(bookRepository.save(bookToSave)).thenReturn(savedBook);

        Book result = bookService.createBook(bookToSave);

        assertNotNull(result.getId());
        assertEquals(1L, result.getId());
        verify(bookRepository, times(1)).save(bookToSave);
    }

    @Test
    void deleteBook_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.deleteBook(1L));
        verify(bookRepository, never()).delete(any(Book.class));
    }
}