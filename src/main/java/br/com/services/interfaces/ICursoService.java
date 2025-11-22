package br.com.services.interfaces;

import java.util.UUID;

import br.com.entities.db.Curso;

public interface ICursoService {

	Curso buscarPorId(UUID idCurso);
}