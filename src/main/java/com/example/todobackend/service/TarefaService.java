package com.example.todobackend.service;

import com.example.todobackend.model.Tarefa;
import com.example.todobackend.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository tarefaRepository;

    public List<Tarefa> findAll() {
        return tarefaRepository.findAll();
    }

    public Optional<Tarefa> findById(Long id) {
        return tarefaRepository.findById(id);
    }

    public Tarefa save(Tarefa tarefa) {
        return tarefaRepository.save(tarefa);
    }

    public void deleteById(Long id) {
        tarefaRepository.deleteById(id);
    }

    public Tarefa update(Long id, Tarefa tarefaDetails) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com id " + id));

        tarefa.setNome(tarefaDetails.getNome());
        tarefa.setDescricao(tarefaDetails.getDescricao());
        tarefa.setStatus(tarefaDetails.getStatus());
        tarefa.setObservacoes(tarefaDetails.getObservacoes());

        return tarefaRepository.save(tarefa);
    }
}

