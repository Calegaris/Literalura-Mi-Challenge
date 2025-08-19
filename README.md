# Literalura App

Literalura es una aplicación de consola que permite buscar libros en la API de Gutendex, almacenarlos en una base de datos local y consultar información de libros y autores. Está desarrollada en **Java** con **Spring Boot**, **Hibernate** y **JPA**.

---

## Funcionalidades

1. **Buscar libro por título:**
    - Consulta la API de Gutendex y permite guardar el libro y su autor en la base de datos local.
    - Soporta múltiples autores y lenguajes.

2. **Listar libros registrados:**
    - Muestra todos los libros guardados en la base de datos con título, autor, idioma y cantidad de descargas.

3. **Listar autores registrados:**
    - Muestra todos los autores guardados, incluyendo año de nacimiento y muerte (si se conocen).

4. **Listar autores vivos en un determinado año:**
    - Permite filtrar autores que estaban vivos en un año específico.

5. **Listar libros por idioma:**
    - Filtra y muestra libros según el idioma seleccionado (códigos ISO: `en`, `es`, `fr`, `pt`).

---

## Tecnologías utilizadas

- **Java 17**
- **Spring Boot**
- **Hibernate / JPA**
- **HTTP Client de Java 11**
- **Jackson** (para parsear JSON)
- **Gutendex API** (https://gutendex.com/)

Notas

Se almacenan únicamente el primer autor y el primer idioma del libro por simplicidad.

La aplicación maneja correctamente campos nulos (birthYear o deathYear) y los muestra como presente si no hay valor.

Se utiliza la API pública de Gutendex, por lo que la disponibilidad de datos depende de esta.


Autor

Luis Calegari

Licenciatura en Informática y Tecnicatura Universitaria en Tecnologías Web

Alura