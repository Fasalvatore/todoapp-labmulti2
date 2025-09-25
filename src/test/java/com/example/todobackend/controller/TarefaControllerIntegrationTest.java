package com.example.todobackend.controller;

import com.example.todobackend.model.Tarefa;
import com.example.todobackend.repository.TarefaRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class TarefaControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TarefaRepository tarefaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        tarefaRepository.deleteAll(); // Limpa o banco de dados antes de cada teste
    }

    @Test
    void createTarefaShouldReturnCreatedTarefa() throws Exception {
        Tarefa novaTarefa = new Tarefa(null, "Estudar Spring Boot", "Aprender sobre REST APIs", "PENDENTE", "Semana que vem", LocalDateTime.now(), LocalDateTime.now());

        mockMvc.perform(post("/api/tarefas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(novaTarefa)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome", is("Estudar Spring Boot")))
                .andExpect(jsonPath("$.status", is("PENDENTE")));
    }

    @Test
    void getAllTarefasShouldReturnListOfTarefas() throws Exception {
        Tarefa tarefa1 = new Tarefa(null, "Tarefa A", "Desc A", "PENDENTE", "Obs A", LocalDateTime.now(), LocalDateTime.now());
        Tarefa tarefa2 = new Tarefa(null, "Tarefa B", "Desc B", "CONCLUIDA", "Obs B", LocalDateTime.now(), LocalDateTime.now());
        tarefaRepository.save(tarefa1);
        tarefaRepository.save(tarefa2);

        mockMvc.perform(get("/api/tarefas")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", is(2)))
                .andExpect(jsonPath("$[0].nome", is("Tarefa A")));
    }

    @Test
    void getTarefaByIdShouldReturnTarefaWhenFound() throws Exception {
        Tarefa tarefa = new Tarefa(null, "Tarefa Unica", "Desc Unica", "PENDENTE", "Obs Unica", LocalDateTime.now(), LocalDateTime.now());
        Tarefa savedTarefa = tarefaRepository.save(tarefa);

        mockMvc.perform(get("/api/tarefas/{id}", savedTarefa.getId())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome", is("Tarefa Unica")));
    }

    @Test
    void getTarefaByIdShouldReturnNotFoundWhenNotFound() throws Exception {
        mockMvc.perform(get("/api/tarefas/{id}", 999L)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateTarefaShouldReturnUpdatedTarefa() throws Exception {
        Tarefa tarefa = new Tarefa(null, "Tarefa Original", "Desc Original", "PENDENTE", "Obs Original", LocalDateTime.now(), LocalDateTime.now());
        Tarefa savedTarefa = tarefaRepository.save(tarefa);

        Tarefa updatedDetails = new Tarefa(null, "Tarefa Modificada", "Desc Modificada", "CONCLUIDA", "Obs Modificada", LocalDateTime.now(), LocalDateTime.now());

        mockMvc.perform(put("/api/tarefas/{id}", savedTarefa.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedDetails)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome", is("Tarefa Modificada")))
                .andExpect(jsonPath("$.status", is("CONCLUIDA")));
    }

    @Test
    void updateTarefaShouldReturnNotFoundWhenTarefaDoesNotExist() throws Exception {
        Tarefa updatedDetails = new Tarefa(null, "Tarefa Modificada", "Desc Modificada", "CONCLUIDA", "Obs Modificada", LocalDateTime.now(), LocalDateTime.now());

        mockMvc.perform(put("/api/tarefas/{id}", 999L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedDetails)))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteTarefaShouldReturnNoContent() throws Exception {
        Tarefa tarefa = new Tarefa(null, "Tarefa para Deletar", "Desc Deletar", "PENDENTE", "Obs Deletar", LocalDateTime.now(), LocalDateTime.now());
        Tarefa savedTarefa = tarefaRepository.save(tarefa);

        mockMvc.perform(delete("/api/tarefas/{id}", savedTarefa.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/tarefas/{id}", savedTarefa.getId()))
                .andExpect(status().isNotFound());
    }
}

