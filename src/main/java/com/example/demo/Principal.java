package com.example.demo;

import com.example.demo.model.Autor;
import com.example.demo.model.DatosLibro;
import com.example.demo.model.DatosRespuesta;
import com.example.demo.model.Libro;
import com.example.demo.repository.AutorRepository;
import com.example.demo.repository.LibroRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Scanner;

import java.util.Map;
import java.util.stream.Collectors;


public class Principal {

    private Scanner teclado = new Scanner(System.in);

    private String URL_BASE = "https://gutendex.com/books/?search=";

    private HttpClient client = HttpClient.newHttpClient();
    private ObjectMapper mapper = new ObjectMapper();

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public void buscarLibroPorTitulo() {

        try {

            System.out.println("Ingrese el título del libro:");
            String titulo = teclado.nextLine();

            String url = URL_BASE + titulo.replace(" ", "%20");

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            DatosRespuesta datos = mapper.readValue(response.body(), DatosRespuesta.class);

            if (datos.getResultados().isEmpty()) {
                System.out.println("Libro no encontrado.");
                return;
            }

            DatosLibro datosLibro = datos.getResultados().get(0);

            String tituloLibro = datosLibro.getTitulo();
            String idioma = datosLibro.getIdiomas().get(0);
            Integer descargas = datosLibro.getNumeroDescargas();

            var datosAutor = datosLibro.getAutores().get(0);

            Autor autor = autorRepository
                    .findByNombre(datosAutor.getNombre())
                    .orElseGet(() -> {
                        Autor nuevoAutor = new Autor(
                                datosAutor.getNombre(),
                                datosAutor.getAnioNacimiento(),
                                datosAutor.getAnioFallecimiento()
                        );
                        return autorRepository.save(nuevoAutor);
                    });
            autorRepository.save(autor);

            Libro libro = new Libro();
            libro.setTitulo(tituloLibro);
            libro.setIdioma(idioma);
            libro.setNumeroDescargas(descargas);
            libro.setAutor(autor);

            libroRepository.save(libro);

            System.out.println("Libro guardado:");
            System.out.println(libro);

        } catch (Exception e) {
            System.out.println("Error al buscar libro");
            e.printStackTrace();
        }
    }

    public void listarLibros() {

        List<Libro> libros = libroRepository.findAll();

        if (libros.isEmpty()) {
            System.out.println("No hay libros guardados.");
            return;
        }

        System.out.println("----- LIBROS GUARDADOS -----");

        libros.forEach(System.out::println);
    }

    public void listarAutores() {

        List<Autor> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
            return;
        }

        System.out.println("----- AUTORES REGISTRADOS -----");

        autores.forEach(System.out::println);
    }

    public void listarAutoresVivos() {

        System.out.println("Ingrese el año:");
        int anio = teclado.nextInt();
        teclado.nextLine();

        List<Autor> autores = autorRepository
                .findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(anio, anio);

        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
            return;
        }

        System.out.println("----- AUTORES VIVOS EN " + anio + " -----");

        autores.forEach(System.out::println);
    }

    public void mostrarLibrosPorIdioma() {

        List<Libro> libros = libroRepository.findAll();

        Map<String, Long> conteo = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getIdioma,
                        Collectors.counting()
                ));

        conteo.forEach((idioma, cantidad) ->
                System.out.println(idioma + ": " + cantidad + " libros")
        );
    }
    public void top10LibrosMasDescargados() {

        List<Libro> libros = libroRepository.findTop10ByOrderByNumeroDescargasDesc();

        System.out.println("----- TOP 10 LIBROS MÁS DESCARGADOS -----");

        libros.forEach(libro ->
                System.out.println(libro.getTitulo() + " - Descargas: " + libro.getNumeroDescargas())
        );
    }
    public void buscarAutorPorNombre() {

        System.out.println("Ingrese el nombre del autor:");
        String nombre = teclado.nextLine();

        autorRepository.findByNombre(nombre)
                .ifPresentOrElse(
                        autor -> System.out.println(autor),
                        () -> System.out.println("Autor no encontrado.")
                );
    }

}