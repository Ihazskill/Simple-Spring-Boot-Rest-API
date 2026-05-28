package com.codefinity.firstrestapibooks.service.impl;

import com.codefinity.firstrestapibooks.dto.BookRequestDTO;
import com.codefinity.firstrestapibooks.dto.BookResponseDTO;
import com.codefinity.firstrestapibooks.exception.ApiException;
import com.codefinity.firstrestapibooks.mapper.MapperBook;
import com.codefinity.firstrestapibooks.service.BookService;
import com.codefinity.firstrestapibooks.model.Book;
import com.codefinity.firstrestapibooks.repository.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor

public class BookServiceimpl implements BookService {

    private final BookRepository bookRepository;

    public List<BookResponseDTO> findAllBooks() {
        return bookRepository.getAllBooks().stream().map(MapperBook::modelToResponseDtp).toList();
    }

    public BookResponseDTO createBook(BookRequestDTO book) {
        Book modelBook = MapperBook.dtoRequestToModel(book);
        Book repositoryBook = bookRepository.addBook(modelBook);
        return MapperBook.modelToResponseDtp(repositoryBook);
    }

    public BookResponseDTO updateBook(String id, BookRequestDTO book) {
        Book modelbook = MapperBook.dtoRequestToModel(book);
        Book repositoryBook = bookRepository.updateBook(id, modelbook);

        if(repositoryBook == null) {
            throw new ApiException("Book not found" + id, HttpStatus.NOT_FOUND);
        }
        return MapperBook.modelToResponseDtp(repositoryBook);
    }

    public void deleteBook(String id) {
        boolean deleted = bookRepository.deleteBook(id);
        if(!deleted) {
            throw new ApiException("Book with id: " + id + " does not exist", HttpStatus.NOT_FOUND);
        }
    }
    }

