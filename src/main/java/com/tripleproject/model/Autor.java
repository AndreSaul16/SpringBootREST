package com.tripleproject.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA que representa a un Autor.
 * Un Autor puede tener muchos Libros asociados (relación uno a muchos).
 */
@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String nacionalidad;

    /**
     * Relación uno a muchos: un Autor tiene muchos Libros.
     * - mappedBy: indica que la entidad Libro es la dueña de la relación (tiene la
     * FK).
     * - cascade ALL: las operaciones (persist, merge, remove) se propagan a los
     * Libros.
     * - orphanRemoval: si un Libro se elimina de la lista, se borra de la BD.
     * - fetch LAZY: los libros se cargan bajo demanda para optimizar rendimiento.
     */
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Libro> libros = new ArrayList<>();

    // =============================================
    // Constructores
    // =============================================

    public Autor() {
    }

    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    // =============================================
    // Getters y Setters
    // =============================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }

    // =============================================
    // Métodos de utilidad
    // =============================================

    /**
     * Agrega un libro a la lista del autor y establece la relación bidireccional.
     *
     * @param libro el libro a agregar
     */
    public void addLibro(Libro libro) {
        libros.add(libro);
        libro.setAutor(this);
    }

    /**
     * Elimina un libro de la lista del autor y rompe la relación bidireccional.
     *
     * @param libro el libro a eliminar
     */
    public void removeLibro(Libro libro) {
        libros.remove(libro);
        libro.setAutor(null);
    }
}
