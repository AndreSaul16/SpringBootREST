package com.tripleproject.repository;

import com.tripleproject.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Autor.
 * 
 * Al extender JpaRepository, Spring Data JPA proporciona automáticamente
 * la implementación para las operaciones CRUD básicas (save, findById, findAll,
 * delete, etc.)
 * y paginación.
 * 
 * La anotación @Repository le indica a Spring que esta interfaz es un
 * componente
 * de la capa de persistencia (acceso a datos), lo que permite que Spring la
 * detecte
 * y controle sus excepciones específicas de base de datos.
 */
@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    // Aquí se pueden agregar métodos de consulta personalizados si es necesario,
    // Spring Data los implementará automáticamente basándose en el nombre, e.g.:
    // List<Autor> findByNacionalidad(String nacionalidad);
}
