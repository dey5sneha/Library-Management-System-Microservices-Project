package com.sneha.library.controller;

import com.sneha.library.dto.BookDTO;
import com.sneha.library.dto.LibraryResponseDTO;
import com.sneha.library.dto.UserDTO;
import com.sneha.library.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/library")
@RequiredArgsConstructor
public class LibraryController {

    private final LibraryService libraryService;

    // Book-related endpoints

    @GetMapping("/books")
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        return ResponseEntity.ok(libraryService.getAllBooks());
    }

    @GetMapping("/books/{bookId}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable String bookId) {
        return ResponseEntity.ok(libraryService.getBookById(bookId));
    }

    @PostMapping("/books")
    public ResponseEntity<BookDTO> addBook(@RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(libraryService.addBook(bookDTO));
    }

    @PutMapping("/books/{bookId}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable String bookId, @RequestBody BookDTO bookDTO) {
        return ResponseEntity.ok(libraryService.updateBook(bookId, bookDTO));
    }

    @DeleteMapping("/books/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable String bookId) {
        libraryService.deleteBook(bookId);
        return ResponseEntity.noContent().build();
    }

    // User-related endpoints

    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(libraryService.getAllUsers());
    }

    @GetMapping("/users/{username}")
    public ResponseEntity<LibraryResponseDTO> getUserProfileWithBooks(@PathVariable String username) {
        return ResponseEntity.ok(libraryService.getUserLibrary(username));
    }

    @PostMapping("/users")
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(libraryService.createUser(userDTO));
    }

    @PutMapping("/users/{username}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable String username, @RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(libraryService.updateUser(username, userDTO));
    }

    @DeleteMapping("/users/{username}")
    public ResponseEntity<Void> deleteUser(@PathVariable String username) {
        libraryService.deleteUser(username);
        return ResponseEntity.noContent().build();
    }

    // Book issue/release

    @PostMapping("/users/{username}/books/{bookId}")
    public ResponseEntity<String> issueBook(@PathVariable String username, @PathVariable String bookId) {
        libraryService.issueBook(username, bookId);
        return ResponseEntity.ok("Book issued successfully.");
    }

    @DeleteMapping("/users/{username}/books/{bookId}")
    public ResponseEntity<String> releaseBook(@PathVariable String username, @PathVariable String bookId) {
        libraryService.releaseBook(username, bookId);
        return ResponseEntity.ok("Book released successfully.");
    }
}
