package br.com.repositories;

import java.util.List;
import java.util.UUID;

import br.com.entities.db.Avaliacao;
import br.com.repositories.interfaces.IAvaliacaoRepository;
import jakarta.enterprise.context.RequestScoped;

@RequestScoped
public class AvaliacaoRepository implements IAvaliacaoRepository{

	@Override
	public Avaliacao buscarPorId(UUID id) {
		return Avaliacao.buscarPorId(id);
	}

	@Override
	public List<Avaliacao> buscarPorCurso(UUID idCurso) {
		return Avaliacao.buscarPorCurso(idCurso);
	}

	@Override
	public void salvar(Avaliacao avaliacao) {
		Avaliacao.salvar(avaliacao);
	}
}