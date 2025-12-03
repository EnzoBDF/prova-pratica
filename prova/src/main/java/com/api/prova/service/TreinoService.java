package com.api.prova.service;

import com.api.prova.dto.TreinoExercicioRequest;
import com.api.prova.dto.TreinoRequest;
import com.api.prova.entity.Exercicio;
import com.api.prova.entity.Treino;
import com.api.prova.entity.TreinoExercicio;
import com.api.prova.repository.ExercicioRepository;
import com.api.prova.repository.TreinoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TreinoService {

    private final TreinoRepository treinoRepository;
    private final ExercicioRepository exercicioRepository;

    public TreinoService(TreinoRepository treinoRepository,
                         ExercicioRepository exercicioRepository) {
        this.treinoRepository = treinoRepository;
        this.exercicioRepository = exercicioRepository;
    }

    public Treino createTreino(TreinoRequest request) {
        Treino treino = new Treino();
        treino.setNomeAluno(request.getNomeAluno());
        treino.setStatus(request.getStatus() != null ? request.getStatus() : "Ativo");
        treino.setCriadoEm(LocalDateTime.now());

        List<TreinoExercicio> exercicios = buildTreinoExercicios(treino, request.getExercicios());
        treino.setExercicios(exercicios);

        return treinoRepository.save(treino);
    }

    public Treino updateTreino(Long id, TreinoRequest request) {
        Treino treino = treinoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Treino não encontrado!"));

        treino.setNomeAluno(request.getNomeAluno());
        if (request.getStatus() != null) {
            treino.setStatus(request.getStatus());
        }

        return treinoRepository.save(treino);
    }

    public Treino updateTreinoExercicios(Long id, List<TreinoExercicioRequest> exercicioRequest) {
        Treino treino = treinoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Treino não encontrado!"));

        treino.getExercicios().clear();

        List<TreinoExercicio> novoExercicios = buildTreinoExercicios(treino, exercicioRequest);
        treino.getExercicios().addAll(novoExercicios);

        return treinoRepository.save(treino);
    }

    public void deleteTreino(Long id) {
        if (!treinoRepository.existsById(id)) {
            throw new RuntimeException("Treino não encontrado");
        }
        treinoRepository.deleteById(id);
    }

    private List<TreinoExercicio> buildTreinoExercicios(Treino treino,
                                                        List<TreinoExercicioRequest> exercicioRequest) {
        List<TreinoExercicio> exercicios = new ArrayList<>();
        if (exercicioRequest == null) {
            return exercicios;
        }

        for (TreinoExercicioRequest exeReq : exercicioRequest) {
            Exercicio exercicio = exercicioRepository.findById(exeReq.getExercicioId())
                    .orElseThrow(() -> new RuntimeException("Exercício não encontrado!"));

            TreinoExercicio treinoExercicio = new TreinoExercicio();
            treinoExercicio.setTreino(treino);
            treinoExercicio.setExercicio(exercicio);
            treinoExercicio.setSeries(exeReq.getSeries());
            treinoExercicio.setRepeticoes(exeReq.getRepeticoes());
            treinoExercicio.setTempoDescanso(exeReq.getTempoDescanso());

            exercicios.add(treinoExercicio);
        }

        return exercicios;
    }
}
