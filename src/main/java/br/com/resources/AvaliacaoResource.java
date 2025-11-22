package br.com.resources;

import java.util.List;
import java.util.UUID;

import br.com.entities.dto.AvaliacaoDto;
import br.com.entities.dto.DadosAvaliacaoDto;
import br.com.services.interfaces.IAvaliacaoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Path;

@Path("/avaliacoes")
public class AvaliacaoResource {

    @Inject
    private IAvaliacaoService avaliacaoService;

    public AvaliacaoDto buscarPorId(UUID id) {
        return avaliacaoService.buscarPorId(id);
    }

    public List<AvaliacaoDto> buscarPorCurso(UUID idCurso) {
        return avaliacaoService.buscarPorCurso(idCurso);
    }
    
    public void cadastrar(DadosAvaliacaoDto avaliacao) {
    	avaliacaoService.salvar(avaliacao);
    }
}