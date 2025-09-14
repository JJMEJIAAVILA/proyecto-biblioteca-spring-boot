package com.biblioteca.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Revista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String editorial;
    private int anio;
}
