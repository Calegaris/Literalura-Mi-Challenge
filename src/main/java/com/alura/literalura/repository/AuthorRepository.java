package com.alura.literalura.repository;

import com.alura.literalura.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    Author findByName(String name); // buscar autor por nombre

    // Derived Query para encontrar autores vivos en cierto año
    List<Author> findByBirthYearLessThanEqualAndDeathYearGreaterThanEqual(Integer year1, Integer year2);

    // Opción considerando autores que aún viven (deathYear == null)
    // Este método ahora funciona porque birthYear y deathYear existen en Author
    List<Author> findByBirthYearLessThanEqualAndDeathYearIsNull(Integer year);




}
