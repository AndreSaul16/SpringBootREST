package com.tripleproject.repository;

import com.tripleproject.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Libro.
 * 
 * Al igual que AutorRepository, extiende JpaRepository para obtener gratis
 * todos los métodos CRUD estándar. El primer tipo genérico (Libro) es la
 * entidad,
 * y el segundo (Long) es el tipo de la clave primaria (@Id).
 */
@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}
