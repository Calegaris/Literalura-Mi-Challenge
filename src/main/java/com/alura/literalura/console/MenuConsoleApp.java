package com.alura.literalura.console;

import com.alura.literalura.dto.BookDTO;
import com.alura.literalura.dto.GutendexResponse;
import com.alura.literalura.model.Author;
import com.alura.literalura.model.Book;
import com.alura.literalura.repository.AuthorRepository;
import com.alura.literalura.repository.BookRepository;
import com.alura.literalura.service.GutendexService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class MenuConsoleApp implements CommandLineRunner {

    private final GutendexService gutendexService;
    private final Scanner sc = new Scanner(System.in);
    private final List<BookDTO> catalogo = new ArrayList<>();
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public MenuConsoleApp(GutendexService gutendexService, BookRepository bookRepository, AuthorRepository authorRepository) {
        this.gutendexService = gutendexService;
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public void run(String... args) {
        mostrarMenu();
    }

    private void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\nElija la opción a través de su número:");
            System.out.println("1- Buscar libro por título");
            System.out.println("2- Listar libros registrados");
            System.out.println("3- Listar autores registrados");
            System.out.println("4- Listar autores vivos en un determinado año");
            System.out.println("5- Listar libros por idioma");
            System.out.println("0- Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> buscarLibroPorTitulo();
                case 2 -> listarLibros();
                case 3 -> listarAutores();
                case 4 -> listarAutoresVivosEnAnio();
                case 5 -> mostrarEstadisticasPorIdioma();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida, intente nuevamente.");
            }

        } while (opcion != 0);
    }

    private void buscarLibroPorTitulo() {
        System.out.print("Ingrese el título del libro a buscar: ");
        String titulo = sc.nextLine();

        try {
            GutendexResponse response = gutendexService.buscarLibros(titulo);

            if (response.getResults() == null || response.getResults().isEmpty()) {
                System.out.println("No se encontraron libros con ese título.");
                return;
            }

            BookDTO libroApi = response.getResults().get(0);

            Book libroGuardado = gutendexService.guardarLibro(libroApi);

            System.out.println("✅ Libro guardado en la base de datos:");
            System.out.println(libroGuardado);

        } catch (Exception e) {
            System.out.println("❌ Error al buscar el libro: " + e.getMessage());
        }
    }

    private void listarLibros() {
        List<Book> libros = bookRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la base de datos.");
        } else {
            libros.forEach(System.out::println);
        }
    }

    private void listarAutores() {
        List<Author> autores = authorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores en la base de datos.");
        } else {
            autores.forEach(System.out::println);
        }
    }

    private void listarAutoresVivosEnAnio() {
        System.out.print("Ingrese el año: ");
        int year = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // buscar con deathYear >= year
        List<Author> vivos = authorRepository
                .findByBirthYearLessThanEqualAndDeathYearGreaterThanEqual(year, year);

        // buscar con deathYear == null (aún vivos)
        vivos.addAll(authorRepository
                .findByBirthYearLessThanEqualAndDeathYearIsNull(year));

        if (vivos.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
        } else {
            vivos.forEach(System.out::println);
        }
    }

    private void mostrarEstadisticasPorIdioma() {
        System.out.println("Seleccione un idioma para ver estadísticas:");
        System.out.println("es - Español");
        System.out.println("en - Inglés");
        System.out.println("fr - Francés");
        System.out.println("pt - Portugués");
        System.out.print("Ingrese el código del idioma: ");
        String idioma = sc.nextLine().trim();

        // Usando derived query
        List<Book> libros = bookRepository.findByLanguage(idioma);

        if (libros.isEmpty()) {
            System.out.println("No hay libros en este idioma.");
        } else {
            // Cantidad de libros
            long cantidad = libros.size();

            // Opcional: mostrar títulos usando Stream
            System.out.println("Cantidad de libros en " + idioma + ": " + cantidad);
            System.out.println("Lista de libros:");
            libros.stream()
                    .map(Book::getTitle)
                    .forEach(titulo -> System.out.println("- " + titulo));
        }
    }
}
