package com.wbt.inventory.service;

import java.util.List;

import com.wbt.inventory.dto.BookResponse;

public interface BookService {
    List<BookResponse> getAllBooks(int page, int size, String sort);

    BookResponse getBookById(Long id);

    void deleteBookById(Long id);
}
