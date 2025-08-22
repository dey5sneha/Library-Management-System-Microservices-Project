package com.sneha.library.service;

import com.sneha.library.client.BookClient;
import com.sneha.library.client.UserClient;
import com.sneha.library.dto.BookDTO;
import com.sneha.library.dto.LibraryResponseDTO;
import com.sneha.library.dto.UserDTO;
import com.sneha.library.entity.Library;
import com.sneha.library.repository.LibraryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LibraryServiceImpl implements LibraryService {

    private final LibraryRepository libraryRepository;
    private final UserClient userClient;
    private final BookClient bookClient;

    @Override
    public LibraryResponseDTO getUserLibrary(String username) {
        UserDTO user = userClient.getUserByUsername(username);
        List<String> bookIds = libraryRepository.findByUsername(username)
                .stream()
                .map(Library::getBookId)
                .collect(Collectors.toList());

        List<BookDTO> books = bookIds.stream()
                .map(bookClient::getBookById)
                .collect(Collectors.toList());

        return LibraryResponseDTO.builder()
                .user(user)
                .issuedBooks(books)
                .build();
    }

    @Override
    public void issueBook(String username, String bookId) {
        long count = libraryRepository.countByUsername(username);
        if (count >= 3) {
            throw new RuntimeException("User cannot borrow more than 3 books.");
        }

        Library entity = Library.builder()
                .username(username)
                .bookId(bookId)
                .build();

        libraryRepository.save(entity);
    }

    @Override
    @Transactional
    public void releaseBook(String username, String bookId) {
        libraryRepository.deleteByUsernameAndBookId(username, bookId);
    }

    @Override
    public List<BookDTO> getAllBooks() {
        return bookClient.getAllBooks();
    }

    @Override
    public BookDTO getBookById(String bookId) {
        return bookClient.getBookById(bookId);
    }

    @Override
    public BookDTO addBook(BookDTO bookDTO) {
        return bookClient.addBook(bookDTO);
    }

    @Override
    public BookDTO updateBook(String bookId, BookDTO bookDTO) {
        return bookClient.updateBook(bookId, bookDTO);
    }

    @Override
    @Transactional
    public void deleteBook(String bookId) {
        libraryRepository.deleteAll(libraryRepository.findAll()
                .stream()
                .filter(l -> l.getBookId().equals(bookId))
                .toList());
        bookClient.deleteBook(bookId);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userClient.getAllUsers();
    }

    @Override
    public UserDTO getUserWithBooks(String username) {
        return getUserLibrary(username).getUser();
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        return userClient.createUser(userDTO);
    }

    @Override
    public UserDTO updateUser(String username, UserDTO userDTO) {
        return userClient.updateUser(username, userDTO);
    }

    @Override
    @Transactional
    public void deleteUser(String username) {
        libraryRepository.deleteAll(libraryRepository.findByUsername(username));
        userClient.deleteUser(username);
    }

}

