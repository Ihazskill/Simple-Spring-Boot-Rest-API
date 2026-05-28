package com.codefinity.firstrestapibooks.controller;

import com.codefinity.firstrestapibooks.dto.BookRequestDTO;
import com.codefinity.firstrestapibooks.dto.BookResponseDTO;
import com.codefinity.firstrestapibooks.model.Book;
import com.codefinity.firstrestapibooks.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/books")
@Tag(name = "Book", description = "API for managing books")

public class BookController {
    private final BookService bookService;

    //End points
    @GetMapping
    @Operation(summary = "List all books")
    @ApiResponse(responseCode = "200", description = "Books successfully retrieved")
    public List<BookResponseDTO> findAllBooks() {
        return bookService.findAllBooks();
    }

    @PostMapping
    @Operation(summary = "Create a new book")
    @ApiResponse(responseCode = "200", description = "Book successfully created")
    public BookResponseDTO createBook(@RequestBody BookRequestDTO book) {
        return bookService.createBook(book);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing book by ID")
    @ApiResponse(responseCode = "200", description = "Book successfully updated")
    @ApiResponse(responseCode = "404", description = "Book not found")
    public BookResponseDTO updateBook(
            @Parameter(description = "ID of the book to update")
            @PathVariable String id,
            @RequestBody BookRequestDTO book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a book by ID")
    //Using ApiResponses
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Book successfully deleted"), @ApiResponse(responseCode = "404", description = "Book not found")})
    public void deleteBook(
            @Parameter(description = "ID of the book to delete")
            @PathVariable String id) {
        bookService.deleteBook(id);
    }

}
