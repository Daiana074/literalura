package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DatosLibro {

    @JsonAlias("title")
    private String titulo;

    @JsonAlias("authors")
    private List<Autor> autores;

    @JsonAlias("languages")
    private List<String> idiomas;

    @JsonAlias("download_count")
    private Integer numeroDescargas;

    public String getTitulo() {
        return titulo;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public Integer getNumeroDescargas() {
        return numeroDescargas;
    }

    @Override
    public String toString() {
        return """
                -----------------------
                Libro: %s
                Autor(es): %s
                Idioma: %s
                Descargas: %s
                -----------------------
                """.formatted(titulo, autores, idiomas, numeroDescargas);
    }
}