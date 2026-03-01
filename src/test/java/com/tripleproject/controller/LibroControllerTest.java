package com.tripleproject.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tripleproject.model.Autor;
import com.tripleproject.model.Libro;
import com.tripleproject.repository.AutorRepository;
import com.tripleproject.repository.LibroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LibroController.class)
public class LibroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private LibroRepository libroRepository;

    @MockBean
    private AutorRepository autorRepository;

    private Libro libroPrueba;
    private Autor autorPrueba;

    @BeforeEach
    void setUp() {
        autorPrueba = new Autor("Autor Prueba", "Nacionalidad Prueba");
        autorPrueba.setId(1L);
        libroPrueba = new Libro("Libro Prueba", 2023);
        libroPrueba.setId(1L);
        libroPrueba.setAutor(autorPrueba);
    }

    @Test
    void debeListarTodosLosLibros() throws Exception {
        Mockito.when(libroRepository.findAll()).thenReturn(Arrays.asList(libroPrueba));

        mockMvc.perform(get("/api/libros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].titulo", is("Libro Prueba")));
    }

    @Test
    void debeCrearLibroConAutor() throws Exception {
        Mockito.when(autorRepository.findById(1L)).thenReturn(Optional.of(autorPrueba));
        Mockito.when(libroRepository.save(any(Libro.class))).thenReturn(libroPrueba);

        mockMvc.perform(post("/api/libros/autor/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(libroPrueba)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titulo", is("Libro Prueba")));
    }

    @Test
    void debeRetornar404AlCrearLibroConAutorInexistente() throws Exception {
        Mockito.when(autorRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(post("/api/libros/autor/99")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(libroPrueba)))
                .andExpect(status().isNotFound());
    }

    @Test
    void debeEliminarUnLibro() throws Exception {
        Mockito.when(libroRepository.existsById(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/libros/1"))
                .andExpect(status().isNoContent());
    }
}
