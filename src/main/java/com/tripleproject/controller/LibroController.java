package com.tripleproject.controller;

import com.tripleproject.model.Autor;
import com.tripleproject.model.Libro;
import com.tripleproject.repository.AutorRepository;
import com.tripleproject.repository.LibroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para manejar las peticiones HTTP de Libro.
 * Emplea las mismas anotaciones de Spring MVC que AutorController.
 */
@RestController
@RequestMapping("/api/libros")
public class LibroController {

    // Necesitamos ambos repositorios: Libro para su CRUD y Autor para asociarlos
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    /**
     * Inyección por constructor de múltiples dependencias.
     */
    public LibroController(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    /**
     * [GET] /api/libros - Listar todos los libros.
     */
    @GetMapping
    public ResponseEntity<List<Libro>> listarTodos() {
        return new ResponseEntity<>(libroRepository.findAll(), HttpStatus.OK);
    }

    /**
     * [GET] /api/libros/{id} - Obtener un libro específico.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerPorId(@PathVariable Long id) {
        Optional<Libro> libroOp = libroRepository.findById(id);

        return libroOp.map(libro -> new ResponseEntity<>(libro, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * [POST] /api/libros/autor/{autorId} - Crear libro vinculado a un autor.
     * Nota: En lugar de crear un libro aislado y esperar que el cliente mande el
     * autor id
     * dentro del JSON body, un enfoque REST común es proveer el ID del autor en la
     * ruta
     * o buscarlo a partir de un DTO, dado que "Un libro pertenece forzosamente a un
     * autor".
     */
    @PostMapping("/autor/{autorId}")
    public ResponseEntity<Libro> crearParaAutor(@PathVariable Long autorId, @RequestBody Libro libro) {

        Optional<Autor> autorOp = autorRepository.findById(autorId);

        if (autorOp.isPresent()) {
            Autor autor = autorOp.get();
            // Vinculamos el libro al autor
            libro.setAutor(autor);
            // Guardamos el libro (Spring extrae e inserta la FK del autor gracias a la
            // asociación JPA)
            Libro nuevoLibro = libroRepository.save(libro);
            return new ResponseEntity<>(nuevoLibro, HttpStatus.CREATED);
        } else {
            // No podemos crear el libro si el autor propuesto no existe
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * [PUT] /api/libros/{id} - Actualizar libro.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(@PathVariable Long id, @RequestBody Libro libroActualizado) {
        Optional<Libro> libroOp = libroRepository.findById(id);

        if (libroOp.isPresent()) {
            Libro libroExistente = libroOp.get();
            libroExistente.setTitulo(libroActualizado.getTitulo());
            libroExistente.setAnioPublicacion(libroActualizado.getAnioPublicacion());

            // Opcional: Permitir cambio de autor (se omitirá aquí para simplificar)
            // Si estuviéramos recibiendo el autorId en el JSON, también podríamos buscar el
            // nuevo autor
            // y hacer: libroExistente.setAutor(nuevoAutor);

            Libro guardado = libroRepository.save(libroExistente);
            return new ResponseEntity<>(guardado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * [DELETE] /api/libros/{id} - Eliminar un libro.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (libroRepository.existsById(id)) {
            libroRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
