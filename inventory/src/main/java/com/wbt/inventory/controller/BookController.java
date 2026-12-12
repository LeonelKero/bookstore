package com.wbt.inventory.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wbt.inventory.dto.BookResponse;
import com.wbt.inventory.service.BookService;

@RestController
@RequestMapping(path = {"/api/books"})
public class BookController {
    private final BookService bookService;

    public BookController(final BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    //refactor to return response entity with pagination and sorting
    // add documentation for the endpoint
    /**
     * Get all books with pagination and sorting options.
     *
     * @param page the page number (default is 0)
     * @param size the number of items per page (default is 10)
     * @param sort the sorting criteria (default is "id")
     * @return a list of book responses
     */
    public List<BookResponse> getAllBooks(int page, int size, String sort) {
        return this.bookService.getAllBooks(page, size, sort);
    }

    // add endpoint to get a book by id 
    @GetMapping("/{id}")
    /**
     * Get a book by its ID.
     *
     * @param id the ID of the book
     * @return the book response
     */
    public BookResponse getBookById(final @PathVariable Long id) {
        return this.bookService.getBookById(id);
    }

    @GetMapping("/author/{authorName}")
    /**
     * Get books by author name.
     *
     * @param authorName the name of the author
     * @return a list of book responses
     */
    public List<BookResponse> getBooksByAuthor(@PathVariable String authorName) {
        // add logic to find books by author name
        throw new UnsupportedOperationException("Unimplemented method 'getBooksByAuthor'");
    }

    @DeleteMapping("/{id}")
    /**
     * Delete a book by its ID.
     * @param id the ID of the book to delete
     */
    public void deleteBookById(final @PathVariable Long id) {
        this.bookService.deleteBookById(id);
    }
}
