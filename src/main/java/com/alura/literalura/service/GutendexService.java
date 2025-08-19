package com.alura.literalura.service;

import com.alura.literalura.client.GutendexClient;
import com.alura.literalura.dto.AuthorDTO;
import com.alura.literalura.dto.BookDTO;
import com.alura.literalura.dto.GutendexResponse;
import com.alura.literalura.model.Author;
import com.alura.literalura.model.Book;
import com.alura.literalura.repository.AuthorRepository;
import com.alura.literalura.repository.BookRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

@Service
public class GutendexService {

    private final GutendexClient client;
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    private final ObjectMapper mapper = new ObjectMapper();

    public GutendexService(GutendexClient client, AuthorRepository authorRepository,
                           BookRepository bookRepository) {
        this.client = client;
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public GutendexResponse buscarLibros(String query) {
        String json = client.buscarLibros(query);
        try {
            return mapper.readValue(json, GutendexResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Error parseando JSON: " + e.getMessage(), e);
        }
    }

    public Book guardarLibro(BookDTO bookDTO) {
        Author author;
        if (!bookDTO.getAuthors().isEmpty()) {
            AuthorDTO authorDTO = bookDTO.getAuthors().get(0);
            author = authorRepository.findByName(authorDTO.getName());
            if (author == null) {
                author = new Author();
                author.setName(authorDTO.getName());
                author.setBirthYear(authorDTO.getBirthYear());  // asignar birthYear
                author.setDeathYear(authorDTO.getDeathYear());  // asignar deathYear
            }
        } else {
            author = new Author();
            author.setName("Desconocido");
        }

        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setDownloadCount(bookDTO.getDownloadCount());
        if (!bookDTO.getLanguages().isEmpty()) {
            book.setLanguage(bookDTO.getLanguages().get(0));
        }
        book.setAuthor(author);

        return bookRepository.save(book);
    }



}