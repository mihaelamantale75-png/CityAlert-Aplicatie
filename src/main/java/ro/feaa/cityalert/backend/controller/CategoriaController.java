package ro.feaa.cityalert.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ro.feaa.cityalert.backend.model.Categoria;
import ro.feaa.cityalert.backend.repository.CategoriaRepository;

import java.util.List;

@RestController
@RequestMapping("/api/categorii")
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping
    public List<Categoria> preiaToateCategoriile() {
        // Aceasta functie va returna toate categoriile din baza de date, in format JSON
        return categoriaRepository.findAll();
    }
}
