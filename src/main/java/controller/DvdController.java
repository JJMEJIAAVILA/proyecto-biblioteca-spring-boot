package com.biblioteca.controller;

import com.biblioteca.model.Dvd;
import org.springframework.web.bind.annotation.*;
import com.biblioteca.repository.DvdRepository;

import java.util.List;

@RestController
@RequestMapping("/dvds")
public class DvdController {

    private final DvdRepository repo;

    public DvdController(DvdRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Dvd> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Dvd crear(@RequestBody Dvd dvd) {
        return repo.save(dvd);
    }
}
