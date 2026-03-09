package com.example.demo;

import com.example.demo.repository.AutorRepository;
import com.example.demo.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public DemoApplication(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Principal principal = new Principal(libroRepository, autorRepository);
        mostrarMenu(principal);
    }

    private void mostrarMenu(Principal principal) {

        Scanner teclado = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {

            System.out.println("""
                    
                    ===== MENÚ =====
                    
                    1 - Buscar libro por título
                    2 - Listar libros buscados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en determinado año
                    5 - Listar libros por idioma
                    6 - Top 10 libros más descargados
                    0 - Salir
                    
                    Seleccione una opción:
                    """);

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    principal.buscarLibroPorTitulo();
                    break;

                case 2:
                    principal.listarLibros();
                    break;

                case 3:
                    principal.listarAutores();
                    break;

                case 4:
                    principal.listarAutoresVivos();
                    break;

                case 5:
                    principal.mostrarLibrosPorIdioma();
                    break;

                case 6:
                    principal.top10LibrosMasDescargados();
                    break;

                case 0:
                    System.out.println("Cerrando aplicación...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }
}