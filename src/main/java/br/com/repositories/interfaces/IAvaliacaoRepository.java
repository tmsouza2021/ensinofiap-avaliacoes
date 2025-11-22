package br.com.repositories.interfaces;

import java.util.List;
import java.util.UUID;

import br.com.entities.db.Avaliacao;

public interface IAvaliacaoRepository {
	Avaliacao buscarPorId(UUID id);
	List<Avaliacao> buscarPorCurso(UUID idCurso);
	void salvar(Avaliacao avaliacao);
}