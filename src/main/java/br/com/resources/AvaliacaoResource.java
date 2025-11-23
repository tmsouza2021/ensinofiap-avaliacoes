package br.com.resources;

import java.util.List;
import java.util.UUID;

import br.com.entities.dto.AvaliacaoDto;
import br.com.entities.dto.DadosAvaliacaoDto;
import br.com.services.interfaces.IAvaliacaoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/ensino/avaliacoes")
public class AvaliacaoResource {

    @Inject
    private IAvaliacaoService avaliacaoService;

    @GET
    @Path("/{id}")
    public AvaliacaoDto buscarPorId(@PathParam("id") UUID id) {
        return avaliacaoService.buscarPorId(id);
    }

    @GET
    @Path("/cursos/{id-curso}")
    public List<AvaliacaoDto> buscarPorCurso(@PathParam("id-curso") UUID idCurso) {
        return avaliacaoService.buscarPorCurso(idCurso);
    }
    
    @POST
    public void cadastrar(DadosAvaliacaoDto avaliacao) {
    	avaliacaoService.salvar(avaliacao);
    }
}