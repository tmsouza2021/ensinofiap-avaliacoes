package br.com.entities.dto;

import java.util.UUID;

public record DadosAvaliacaoDto(String descricao, Boolean isUrgente, Integer nota, UUID idAluno, UUID idCurso) {

}