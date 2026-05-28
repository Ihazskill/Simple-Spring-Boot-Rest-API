package com.codefinity.firstrestapibooks.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// Once client adds a book, it will be returned in this format including the generated ID.
public class BookResponseDTO {
    private String id;
    private String name;
    private String author;
    private String price;
}
