package com.sneha.library.client;

import com.sneha.library.dto.BookDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "book-service")
public interface BookClient {

    @GetMapping("/books")
    List<BookDTO> getAllBooks();

    @GetMapping("/books/{bookId}")
    BookDTO getBookById(@PathVariable("bookId") String bookId);

    @PostMapping("/books")
    BookDTO addBook(@RequestBody BookDTO bookDTO);

    @PutMapping("/books/{bookId}")
    BookDTO updateBook(@PathVariable("bookId") String bookId, @RequestBody BookDTO bookDTO);

    @DeleteMapping("/books/{bookId}")
    void deleteBook(@PathVariable("bookId") String bookId);
}

