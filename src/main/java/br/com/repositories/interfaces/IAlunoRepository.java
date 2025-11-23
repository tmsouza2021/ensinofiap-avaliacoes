package br.com.repositories.interfaces;

import br.com.entities.db.Aluno;
import java.util.UUID;

public interface IAlunoRepository {
    Aluno buscarPorId(UUID idAluno);
}