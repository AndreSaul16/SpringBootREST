package com.tripleproject;

import com.tripleproject.model.Autor;
import com.tripleproject.model.Libro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class TripleProjectIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void flujoCompletoIntegracion() {
        // 1. Crear Autor
        Autor autor = new Autor("Miguel de Cervantes", "Española");
        ResponseEntity<Autor> responseAutor = restTemplate.postForEntity("/api/autores", autor, Autor.class);

        assertThat(responseAutor.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Autor autorCreado = responseAutor.getBody();
        assertThat(autorCreado.getId()).isNotNull();

        // 2. Crear Libro asociado
        Libro libro = new Libro("El Quijote", 1605);
        ResponseEntity<Libro> responseLibro = restTemplate.postForEntity("/api/libros/autor/" + autorCreado.getId(),
                libro, Libro.class);

        assertThat(responseLibro.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(responseLibro.getBody().getTitulo()).isEqualTo("El Quijote");

        // 3. Listar Autores y verificar
        ResponseEntity<Autor[]> responseListar = restTemplate.getForEntity("/api/autores", Autor[].class);
        assertThat(responseListar.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(responseListar.getBody()).isNotEmpty();
    }
}
