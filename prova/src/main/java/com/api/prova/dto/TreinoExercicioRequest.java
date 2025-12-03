package com.api.prova.dto;

import lombok.Data;

@Data
public class TreinoExercicioRequest {

    private Long exercicioId;
    private Integer series;
    private Integer repeticoes;
    private Integer tempoDescanso;
}
