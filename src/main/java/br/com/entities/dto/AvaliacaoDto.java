package br.com.entities.dto;

import java.util.UUID;

public record AvaliacaoDto(UUID id, String descricao, Boolean isUrgente, Integer nota, CursoDto curso, AlunoDto aluno) {

}