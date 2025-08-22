package com.sneha.book.service;

import com.sneha.book.dto.BookRequestDTO;
import com.sneha.book.dto.BookResponseDTO;
import com.sneha.book.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import com.sneha.book.entity.Book;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {


    private final BookRepository bookRepository;

    @Override
    public List<BookResponseDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BookResponseDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        return convertToResponseDTO(book);
    }

    @Override
    public BookResponseDTO addBook(BookRequestDTO dto) {
        Book book = Book.builder()
                .name(dto.getName())
                .publisher(dto.getPublisher())
                .author(dto.getAuthor())
                .build();
        return convertToResponseDTO(bookRepository.save(book));
    }

    @Override
    public BookResponseDTO updateBook(Long id, BookRequestDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        book.setName(dto.getName());
        book.setPublisher(dto.getPublisher());
        book.setAuthor(dto.getAuthor());
        return convertToResponseDTO(bookRepository.save(book));
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    private BookResponseDTO convertToResponseDTO(Book book) {
        return BookResponseDTO.builder()
                .id(book.getId())
                .name(book.getName())
                .publisher(book.getPublisher())
                .author(book.getAuthor())
                .build();
    }
}

