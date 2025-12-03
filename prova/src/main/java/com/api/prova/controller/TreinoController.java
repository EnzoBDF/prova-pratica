package com.api.prova.controller;

import com.api.prova.entity.Treino;
import com.api.prova.service.TreinoService;
import com.api.prova.dto.TreinoRequest;
import com.api.prova.dto.TreinoExercicioRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/treinos")
@CrossOrigin(origins = "*")
public class TreinoController {

    private final TreinoService treinoService;

    public TreinoController(TreinoService treinoService){
        this.treinoService = treinoService;
    }

    @PostMapping
    public ResponseEntity<Treino> createTreino(@RequestBody TreinoRequest request){
        Treino treino = treinoService.createTreino(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(treino);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Treino> updateTreino(@PathVariable Long id,
                                               @RequestBody TreinoRequest request){
        Treino updated = treinoService.updateTreino(id, request);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{id}/exercicios")
    public ResponseEntity<Treino> updateTreinoExercicios(@PathVariable Long id,
                                                         @RequestBody List<TreinoExercicioRequest> exercicios){
        Treino updated = treinoService.updateTreinoExercicios(id, exercicios);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTreino(@PathVariable Long id){
        treinoService.deleteTreino(id);
        return ResponseEntity.noContent().build();
    }
}
