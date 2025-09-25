package com.example.todobackend.service;

import com.example.todobackend.model.Tarefa;
import com.example.todobackend.repository.TarefaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TarefaServiceTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    private Tarefa tarefa1;
    private Tarefa tarefa2;

    @BeforeEach
    void setUp() {
        tarefa1 = new Tarefa(1L, "Tarefa 1", "Desc 1", "PENDENTE", "Obs 1", LocalDateTime.now(), LocalDateTime.now());
        tarefa2 = new Tarefa(2L, "Tarefa 2", "Desc 2", "CONCLUIDA", "Obs 2", LocalDateTime.now(), LocalDateTime.now());
    }

    @Test
    void findAllShouldReturnAllTarefas() {
        when(tarefaRepository.findAll()).thenReturn(Arrays.asList(tarefa1, tarefa2));

        List<Tarefa> tarefas = tarefaService.findAll();

        assertNotNull(tarefas);
        assertEquals(2, tarefas.size());
        verify(tarefaRepository, times(1)).findAll();
    }

    @Test
    void findByIdShouldReturnTarefaWhenFound() {
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa1));

        Optional<Tarefa> foundTarefa = tarefaService.findById(1L);

        assertTrue(foundTarefa.isPresent());
        assertEquals(tarefa1.getNome(), foundTarefa.get().getNome());
        verify(tarefaRepository, times(1)).findById(1L);
    }

    @Test
    void findByIdShouldReturnEmptyWhenNotFound() {
        when(tarefaRepository.findById(3L)).thenReturn(Optional.empty());

        Optional<Tarefa> foundTarefa = tarefaService.findById(3L);

        assertFalse(foundTarefa.isPresent());
        verify(tarefaRepository, times(1)).findById(3L);
    }

    @Test
    void saveShouldReturnSavedTarefa() {
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(tarefa1);

        Tarefa savedTarefa = tarefaService.save(tarefa1);

        assertNotNull(savedTarefa);
        assertEquals(tarefa1.getNome(), savedTarefa.getNome());
        verify(tarefaRepository, times(1)).save(tarefa1);
    }

    @Test
    void deleteByIdShouldCallRepositoryDelete() {
        doNothing().when(tarefaRepository).deleteById(1L);

        tarefaService.deleteById(1L);

        verify(tarefaRepository, times(1)).deleteById(1L);
    }

    @Test
    void updateShouldReturnUpdatedTarefaWhenFound() {
        Tarefa updatedDetails = new Tarefa(1L, "Tarefa Atualizada", "Desc Atualizada", "CONCLUIDA", "Obs Atualizada", LocalDateTime.now(), LocalDateTime.now());
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefa1));
        when(tarefaRepository.save(any(Tarefa.class))).thenReturn(updatedDetails);

        Tarefa result = tarefaService.update(1L, updatedDetails);

        assertNotNull(result);
        assertEquals("Tarefa Atualizada", result.getNome());
        assertEquals("CONCLUIDA", result.getStatus());
        verify(tarefaRepository, times(1)).findById(1L);
        verify(tarefaRepository, times(1)).save(any(Tarefa.class));
    }

    @Test
    void updateShouldThrowRuntimeExceptionWhenNotFound() {
        Tarefa updatedDetails = new Tarefa(3L, "Tarefa Inexistente", "Desc Inexistente", "PENDENTE", "Obs Inexistente", LocalDateTime.now(), LocalDateTime.now());
        when(tarefaRepository.findById(3L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            tarefaService.update(3L, updatedDetails);
        });

        assertEquals("Tarefa não encontrada com id 3", exception.getMessage());
        verify(tarefaRepository, times(1)).findById(3L);
        verify(tarefaRepository, never()).save(any(Tarefa.class));
    }
}

