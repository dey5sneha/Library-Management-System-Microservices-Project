package com.sneha.library.service;

import com.sneha.library.dto.BookDTO;
import com.sneha.library.dto.LibraryResponseDTO;
import com.sneha.library.dto.UserDTO;

import java.util.List;

public interface LibraryService {
    List<BookDTO> getAllBooks();
    BookDTO getBookById(String bookId);
    BookDTO addBook(BookDTO bookDTO);
    BookDTO updateBook(String bookId, BookDTO bookDTO);
    void deleteBook(String bookId);

    List<UserDTO> getAllUsers();
    UserDTO getUserWithBooks(String username);
    UserDTO createUser(UserDTO userDTO);
    UserDTO updateUser(String username, UserDTO userDTO);
    void deleteUser(String username);

    LibraryResponseDTO getUserLibrary(String username);

    void issueBook(String username, String bookId);
    void releaseBook(String username, String bookId);
}

