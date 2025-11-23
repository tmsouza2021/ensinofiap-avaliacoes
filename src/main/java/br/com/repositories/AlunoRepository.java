package br.com.repositories;

import br.com.repositories.interfaces.IAlunoRepository;
import jakarta.enterprise.context.RequestScoped;
import br.com.entities.db.Aluno;
import java.util.UUID;

@RequestScoped
public class AlunoRepository implements IAlunoRepository{
    @Override
    public Aluno buscarPorId(UUID idAluno) {
        return Aluno.buscarPorId(idAluno);
    }
}