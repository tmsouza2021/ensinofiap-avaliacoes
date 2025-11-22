package br.com.services.interfaces;

import java.util.UUID;

import br.com.entities.db.Aluno;

public interface IAlunoService {

	Aluno buscarPorId(UUID idAluno);
}