package com.api.prova.service;

import com.api.prova.entity.Exercicio;
import com.api.prova.repository.ExercicioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExercicioService {

    private final ExercicioRepository exercicioRepository;

    public ExercicioService(ExercicioRepository exercicioRepository){
        this.exercicioRepository = exercicioRepository;
    }

    public List<Exercicio> findAll(){
        return exercicioRepository.findAll();
    }

    public Exercicio create(Exercicio exercicio){
        return exercicioRepository.save(exercicio);
    }

    public Exercicio findById(Long id){
        return exercicioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercício não encontrado!"));
    }
}

