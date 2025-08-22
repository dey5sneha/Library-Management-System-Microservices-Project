package com.sneha.book.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRequestDTO {
    private String name;
    private String publisher;
    private String author;


}

