package com.api.prova.controller;

import com.api.prova.entity.Exercicio;
import com.api.prova.service.ExercicioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercicios")
@CrossOrigin(origins = "*")
public class ExercicioController {

    private final ExercicioService exercicioService;

    public ExercicioController(ExercicioService exercicioService){
        this.exercicioService = exercicioService;
    }

    @GetMapping
    public ResponseEntity<List<Exercicio>> getAllExercicios(){
        return ResponseEntity.ok(exercicioService.findAll());
    }

    @PostMapping
    public ResponseEntity<Exercicio> createExercicio(@RequestBody Exercicio exercicio){
        Exercicio saved = exercicioService.create(exercicio);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exercicio> getExercicioById(@PathVariable Long id){
        Exercicio exercicio = exercicioService.findById(id);
        return ResponseEntity.ok(exercicio);
    }
}

