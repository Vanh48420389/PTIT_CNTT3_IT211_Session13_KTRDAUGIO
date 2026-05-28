package org.example.it211_session13_kiemtradaugio.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.it211_session13_kiemtradaugio.exception.BookNotFoundException;
import org.example.it211_session13_kiemtradaugio.model.entity.Book;
import org.example.it211_session13_kiemtradaugio.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        log.debug("Fetching all books from the database");
        List<Book> book = bookRepository.findAll();
        log.info("Found {} books", book.size());
        return book;
    }

    public Book getBookById(Long id) {
        log.debug("Fetching book with id: {}", id);
        return bookRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Book with id {} not found", id);
                    return new BookNotFoundException("Book not found");
                });
    }

    public Book createBook(Book book) {
        log.debug("Creating new book: {}", book);
        Book savedBook = bookRepository.save(book);
        log.info("Book created with id: {}", savedBook.getId());
        return savedBook;
    }

    public Book updateBook(Long id, Book bookDetails){
        log.debug("Updating book with id: {},data: {}", id, bookDetails);
        Book book =  getBookById(id);
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setCategory(bookDetails.getCategory());
        book.setQuantity(bookDetails.getQuantity());
        Book updatedBook = bookRepository.save(book);
        log.info("Book with id {} updated successfully", id);
        return updatedBook;
    }

    public Book patchBook(Long id, Map<String, Object> fields) {
        log.debug("Patching book with id: {}, fields: {}", id, fields);
        Book book = getBookById(id);
        fields.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(Book.class, key);
            if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, book, value);
            }
        });
        Book patchedBook = bookRepository.save(book);
        log.info("Successfully patched book with id: {}", id);
        return patchedBook;
    }

    public void deleteBook(Long id) {
        log.debug("Deleting book with id: {}", id);
        Book book = getBookById(id);
        bookRepository.delete(book);
        log.info("Book with id {} deleted successfully", id);
    }
}
