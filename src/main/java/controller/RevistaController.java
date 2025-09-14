package com.biblioteca.controller;

import com.biblioteca.model.Revista;
import com.biblioteca.repository.RevistaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/revistas")
public class RevistaController {

    private final RevistaRepository repo;

    public RevistaController(RevistaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Revista> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Revista crear(@RequestBody Revista revista) {
        return repo.save(revista);
    }
}
