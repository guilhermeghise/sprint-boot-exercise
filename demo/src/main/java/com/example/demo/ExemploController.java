package com.example.demo;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/biblioteca")
public class ExemploController {

    private List<Livro> livros;

    public ExemploController() {
        livros = new ArrayList<>();
        livros.add(new Livro(1, "Livro 1", "Autor 1", 2008));
        livros.add(new Livro(2, "Livro 2", "Autoe 2", 1999));
        livros.add(new Livro(3, "Livro 3", "Autor 3", 1994));
    }

    @GetMapping("/")
    public String getMensagemInicial() {
        return "Aplicacao Spring-Boot funcionando!";
    }

    @GetMapping("/livros")
    public List<Livro> getLivros() {
        return livros;
    }

    @GetMapping("/titulos")
    public List<String> getTitulos() {
        List<String> titulos = new ArrayList<>();
     for (Livro l : livros) titulos.add(l.getTitulo());
        return titulos;
    }

    @GetMapping("/autores")
    public List<String> getAutores() {
        List<String> autores = new ArrayList<>();
        for (Livro l : livros) autores.add(l.getAutor());
        return autores;
    }
}