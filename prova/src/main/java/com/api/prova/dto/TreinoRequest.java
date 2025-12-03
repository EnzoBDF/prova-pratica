package com.api.prova.dto;

import lombok.Data;

import java.util.List;

@Data
public class TreinoRequest {

    private String nomeAluno;
    private String status;
    private List<TreinoExercicioRequest> exercicios;
}
