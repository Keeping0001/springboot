package com.example.domin;

import lombok.Data;

@Data
public class Book {
    private Integer id;
    private String name;
    private String author;
    private Integer price;
    private String description;
}
