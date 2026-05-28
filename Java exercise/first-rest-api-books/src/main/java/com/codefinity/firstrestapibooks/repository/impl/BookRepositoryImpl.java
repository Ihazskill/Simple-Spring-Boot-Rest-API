package com.codefinity.firstrestapibooks.repository.impl;
import com.codefinity.firstrestapibooks.model.Book;
import com.codefinity.firstrestapibooks.repository.BookRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepositoryImpl implements BookRepository {
    private List<Book> books = new ArrayList<>();

    public List<Book> getAllBooks() {
        return books;
    }

    public Book addBook(Book book) {
        String id = UUID.randomUUID().toString();
        book.setId(id);
        books.add(book);
        return book;
    }

    public Book updateBook(String id, Book book) {
        Optional<Book> bookOptional = books.stream()
                .filter(bookStream -> bookStream.getId().equals(id))
                .findFirst();
        Book result = null;

        if (bookOptional.isPresent()) {

            result = bookOptional.get();
            result.setName(book.getName());
            result.setAuthor(book.getAuthor());
            result.setPrice(book.getPrice());
        }
        return result;
    }

    public boolean deleteBook(String id) {
        Optional<Book> bookOptional = books.stream()
                .filter(bookStream -> bookStream.getId().equals(id))
                .findFirst();
        if (bookOptional.isPresent()) {
            books.remove(bookOptional.get());
            return true;
        }
        return false;
    }


}
