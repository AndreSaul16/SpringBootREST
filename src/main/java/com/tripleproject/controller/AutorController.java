package com.tripleproject.controller;

import com.tripleproject.model.Autor;
import com.tripleproject.repository.AutorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para manejar las peticiones HTTP relacionadas con la entidad
 * Autor.
 * 
 * RestController: Indica que esta clase es un controlador que maneja
 * solicitudes web.
 * RequestMapping("/api/autores"): Especifica que todas las rutas dentro de este
 * controlador
 * comenzarán con el prefijo "/api/autores".
 */
@RestController
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorRepository autorRepository;

    public AutorController(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    /**
     * =============================================
     * 1. LISTAR TODOS (GET)
     * =============================================
     */
    @GetMapping
    public ResponseEntity<List<Autor>> listarTodos() {
        List<Autor> autores = autorRepository.findAll();
        return new ResponseEntity<>(autores, HttpStatus.OK);
    }

    /**
     * =============================================
     * 2. OBTENER POR ID (GET)
     * =============================================
     */
    @GetMapping("/{id}")
    public ResponseEntity<Autor> obtenerPorId(@PathVariable Long id) {
        Optional<Autor> autorOp = autorRepository.findById(id);

        if (autorOp.isPresent()) {
            return new ResponseEntity<>(autorOp.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * =============================================
     * 3. CREAR NUEVO (POST)
     * =============================================
     */
    @PostMapping
    public ResponseEntity<Autor> crear(@RequestBody Autor autor) {
        Autor nuevoAutor = autorRepository.save(autor);
        return new ResponseEntity<>(nuevoAutor, HttpStatus.CREATED);
    }

    /**
     * =============================================
     * 4. ACTUALIZAR EXISTENTE (PUT)
     * =============================================
     */
    @PutMapping("/{id}")
    public ResponseEntity<Autor> actualizar(@PathVariable Long id, @RequestBody Autor autorActualizado) {
        Optional<Autor> autorOp = autorRepository.findById(id);

        if (autorOp.isPresent()) {
            Autor autorExistente = autorOp.get();
            autorExistente.setNombre(autorActualizado.getNombre());
            autorExistente.setNacionalidad(autorActualizado.getNacionalidad());

            Autor autorGuardado = autorRepository.save(autorExistente);
            return new ResponseEntity<>(autorGuardado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * =============================================
     * 5. ELIMINAR (DELETE)
     * =============================================
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (autorRepository.existsById(id)) {
            autorRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
