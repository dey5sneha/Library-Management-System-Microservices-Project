package com.sneha.library.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "library")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Library {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String bookId;
}

