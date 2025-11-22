package br.com.mappers;

import br.com.entities.db.Curso;
import br.com.entities.dto.CursoDto;

public class CursoMapper {

	public static CursoDto toCursoDto(Curso curso) {
		return new CursoDto(curso.getId(), curso.getNome());
	}
}