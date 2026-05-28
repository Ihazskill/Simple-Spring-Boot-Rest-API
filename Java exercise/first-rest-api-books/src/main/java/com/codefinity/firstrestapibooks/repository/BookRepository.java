package com.codefinity.firstrestapibooks.repository;
import com.codefinity.firstrestapibooks.model.Book;

import java.util.List;

public interface BookRepository {

    List<Book> getAllBooks();

    Book addBook(Book book);

    Book updateBook(String id, Book book);

    boolean deleteBook(String id);


}
