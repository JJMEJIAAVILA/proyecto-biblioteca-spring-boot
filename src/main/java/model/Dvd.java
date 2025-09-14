package com.biblioteca.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Dvd {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String director;
    private int anio;
}
