package br.com.services.interfaces;

import java.util.List;
import java.util.UUID;

import br.com.entities.dto.AvaliacaoDto;
import br.com.entities.dto.DadosAvaliacaoDto;

public interface IAvaliacaoService {
    AvaliacaoDto buscarPorId(UUID id);
    List<AvaliacaoDto> buscarPorCurso(UUID idCurso);
	void salvar(DadosAvaliacaoDto avaliacao);
}