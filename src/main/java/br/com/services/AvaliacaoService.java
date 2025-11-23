package br.com.services;

import java.util.List;
import java.util.UUID;
import jakarta.enterprise.context.RequestScoped;

import br.com.entities.db.Aluno;
import br.com.entities.db.Curso;
import br.com.entities.dto.AvaliacaoDto;
import br.com.entities.dto.DadosAvaliacaoDto;
import br.com.mappers.AvaliacaoMapper;
import br.com.repositories.interfaces.IAvaliacaoRepository;
import br.com.services.interfaces.IAlunoService;
import br.com.services.interfaces.IAvaliacaoService;
import br.com.services.interfaces.ICursoService;
import jakarta.inject.Inject;

@RequestScoped
public class AvaliacaoService implements IAvaliacaoService{
    
    @Inject
    private IAvaliacaoRepository avaliacaoRepository;

    @Inject
    private IAlunoService alunoService;
    
    @Inject
    private ICursoService cursoService;
    
    @Override
    public AvaliacaoDto buscarPorId(UUID id) {
        return AvaliacaoMapper.toAvaliacaoDto(avaliacaoRepository.buscarPorId(id));
    }

    @Override
    public List<AvaliacaoDto> buscarPorCurso(UUID idCurso) {
        return  AvaliacaoMapper.toAvaliacoesDto(avaliacaoRepository.buscarPorCurso(idCurso));
    }

	@Override
	public void salvar(DadosAvaliacaoDto avaliacao) {
		avaliacaoRepository.salvar(AvaliacaoMapper.toAvaliacao(avaliacao, buscarCurso(avaliacao.idCurso()), buscarAluno(avaliacao.idAluno())));
	}
	
	private void validarAluno() {
		
	}
	
	private Aluno buscarAluno(UUID idAluno) {
		return alunoService.buscarPorId(idAluno);
	}
	
	private Curso buscarCurso(UUID idCurso) {
		return cursoService.buscarPorId(idCurso);
	}
}