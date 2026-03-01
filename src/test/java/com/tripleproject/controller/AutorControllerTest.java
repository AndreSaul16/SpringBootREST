package com.tripleproject.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tripleproject.model.Autor;
import com.tripleproject.repository.AutorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas unitarias para AutorController utilizando Spring Boot Test, JUnit 5 y
 * Mockito.
 * 
 * @WebMvcTest(AutorController.class): Carga únicamente el contexto web
 * necesario
 * para probar el controlador especificado (AutorController), sin levantar toda
 * la BD.
 */
@WebMvcTest(AutorController.class)
public class AutorControllerTest {

    @Autowired
    private MockMvc mockMvc; // Permite simular peticiones HTTP sin arrancar el servidor embebido

    @Autowired
    private ObjectMapper objectMapper; // Para convertir objetos Java a JSON y viceversa

    /**
     * @MockBean: Crea un mock (objeto simulado) del repositorio y lo inyecta en el
     *            contexto
     *            de Spring. Así AutorController utilizará este mock en lugar de
     *            intentar ir a la base de datos real.
     */
    @MockBean
    private AutorRepository autorRepository;

    private Autor autorPrueba;

    @BeforeEach
    void setUp() {
        // Inicializamos datos de prueba antes de cada test
        autorPrueba = new Autor("Gabriel Garcia Marquez", "Colombiana");
        autorPrueba.setId(1L);
    }

    /**
     * Test para verificar el endpoint GET de listar todos
     */
    @Test
    void debeListarTodosLosAutores() throws Exception {
        // 1. Preparar o establecer el comportamiento del mock (Given)
        List<Autor> listaEsperada = Arrays.asList(autorPrueba);
        Mockito.when(autorRepository.findAll()).thenReturn(listaEsperada);

        // 2. Ejecutar la petición HTTP simulada y 3. Verificar resultados (When & Then)
        mockMvc.perform(get("/api/autores")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) // Esperamos un 200 OK
                .andExpect(jsonPath("$", hasSize(1))) // El JSON devuelto debe ser un array de 1 elemento
                .andExpect(jsonPath("$[0].id", is(1))) // Verificamos el primer elemento ID
                .andExpect(jsonPath("$[0].nombre", is("Gabriel Garcia Marquez")));
    }

    /**
     * Test para verificar el endpoint POST de crear un nuevo autor
     */
    @Test
    void debeCrearUnNuevoAutor() throws Exception {
        // 1. Preparar el mock (Given)
        Autor autorAEnviar = new Autor("Isabel Allende", "Chilena");
        Autor autorGuardadoMock = new Autor("Isabel Allende", "Chilena");
        autorGuardadoMock.setId(2L);

        // Cuando al mockRepository se le llame el 'save' con cualquier entidad tipo
        // Autor, retornará autorGuardadoMock
        Mockito.when(autorRepository.save(any(Autor.class))).thenReturn(autorGuardadoMock);

        // 2. Ejecutar y 3. Verificar (When & Then)
        mockMvc.perform(post("/api/autores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(autorAEnviar))) // Convertimos el objeto en JSON String
                .andExpect(status().isCreated()) // Esperamos un 201 Created
                .andExpect(jsonPath("$.id", is(2))) // Verificamos campos asignados tras "guardar"
                .andExpect(jsonPath("$.nombre", is("Isabel Allende")))
                .andExpect(jsonPath("$.nacionalidad", is("Chilena")));
    }

    /**
     * Test para verificar el endpoint PUT de actualizar un autor
     */
    @Test
    void debeActualizarUnAutor() throws Exception {
        // 1. Preparar el mock (Given)
        Autor autorActualizado = new Autor("Gabriel Garcia Marquez", "Colombiana");
        autorActualizado.setId(1L);

        Mockito.when(autorRepository.findById(1L)).thenReturn(Optional.of(autorPrueba));
        Mockito.when(autorRepository.save(any(Autor.class))).thenReturn(autorActualizado);

        // 2. Ejecutar y 3. Verificar (When & Then)
        mockMvc.perform(put("/api/autores/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(autorActualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre", is("Gabriel Garcia Marquez")));
    }

    /**
     * Test para verificar el endpoint DELETE de eliminar un autor
     */
    @Test
    void debeEliminarUnAutor() throws Exception {
        // 1. Preparar el mock (Given)
        Mockito.when(autorRepository.existsById(1L)).thenReturn(true);

        // 2. Ejecutar y 3. Verificar (When & Then)
        mockMvc.perform(delete("/api/autores/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    /**
     * Test para verificar el error 404 al obtener un autor inexistente
     */
    @Test
    void debeRetornar404CuandoAutorNoExiste() throws Exception {
        Mockito.when(autorRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/autores/99")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
