package br.com.mappers;

import br.com.entities.db.Aluno;
import br.com.entities.dto.AlunoDto;

public class AlunoMapper {

	public static AlunoDto toAlunoDto(Aluno aluno) {
		return new AlunoDto(aluno.getId(), aluno.getNome(), aluno.getEmail());
	}
}