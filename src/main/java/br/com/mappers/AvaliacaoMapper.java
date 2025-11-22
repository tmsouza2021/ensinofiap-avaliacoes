package br.com.mappers;

import java.util.List;
import java.util.stream.Collectors;

import br.com.entities.db.Aluno;
import br.com.entities.db.Avaliacao;
import br.com.entities.db.Curso;
import br.com.entities.dto.AvaliacaoDto;
import br.com.entities.dto.DadosAvaliacaoDto;

public class AvaliacaoMapper {

	public static AvaliacaoDto toAvaliacaoDto(Avaliacao avaliacao) {
		return new AvaliacaoDto(avaliacao.getId(), avaliacao.getDescricao(), avaliacao.getIsUrgente(), avaliacao.getNota(), CursoMapper.toCursoDto(avaliacao.getCurso()), AlunoMapper.toAlunoDto(avaliacao.getAluno()));
	}

	public static List<AvaliacaoDto> toAvaliacoesDto(List<Avaliacao> avaliacoes) {
		return avaliacoes.stream().map(a -> AvaliacaoMapper.toAvaliacaoDto(a)).collect(Collectors.toList());
	}

	public static Avaliacao toAvaliacao(DadosAvaliacaoDto avaliacao, Curso curso, Aluno aluno) {
		return new Avaliacao(null, avaliacao.descricao(), avaliacao.isUrgente(), avaliacao.nota(), curso, aluno);
	}
}