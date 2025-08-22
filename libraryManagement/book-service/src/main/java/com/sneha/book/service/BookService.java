package com.sneha.book.service;


import com.sneha.book.dto.BookRequestDTO;
import com.sneha.book.dto.BookResponseDTO;

import java.util.List;

public interface BookService {

    List<BookResponseDTO> getAllBooks();

    BookResponseDTO getBookById(Long id);

    BookResponseDTO addBook(BookRequestDTO bookRequestDTO);

    BookResponseDTO updateBook(Long id, BookRequestDTO bookRequestDTO);

    void deleteBook(Long id);
}

