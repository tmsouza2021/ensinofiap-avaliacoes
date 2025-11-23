package br.com.services;

import br.com.services.interfaces.IAlunoService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import br.com.entities.db.Aluno;
import br.com.repositories.interfaces.IAlunoRepository;
import java.util.UUID;

@RequestScoped
public class AlunoService implements IAlunoService {

    @Inject
    private IAlunoRepository alunoRepository;

    @Override
    public Aluno buscarPorId(UUID idAluno) {
        return alunoRepository.buscarPorId(idAluno);
    }
}