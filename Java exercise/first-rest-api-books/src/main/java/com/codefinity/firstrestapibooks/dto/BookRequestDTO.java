package com.codefinity.firstrestapibooks.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// Once client adds a book, it will be sent in this format. NO ID as its generated on the server side
public class BookRequestDTO {
    private String name;
    private String author;
    private String price;
}
