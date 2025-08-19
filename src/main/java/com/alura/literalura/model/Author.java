package com.alura.literalura.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer birthYear;  // campo agregado
    private Integer deathYear;  // campo agregado

    // Constructor vacío
    public Author() {}

    // Constructor completo
    public Author(String name, Integer birthYear, Integer deathYear) {
        this.name = name;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
    }

    // OneToMany opcional para navegar desde autor a libros
    @OneToMany(mappedBy = "author")
    private List<Book> books;

    // Getters, setters y toString()
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getBirthYear() { return birthYear; }
    public void setBirthYear(Integer birthYear) { this.birthYear = birthYear; }

    public Integer getDeathYear() { return deathYear; }
    public void setDeathYear(Integer deathYear) { this.deathYear = deathYear; }


    @Override
    public String toString() {
        return "Author{id=" + id +
                ", name='" + name + '\'' +
                ", birthYear=" + birthYear +
                ", deathYear=" + (deathYear != null ? deathYear : "presente") +
                '}';
    }
}
