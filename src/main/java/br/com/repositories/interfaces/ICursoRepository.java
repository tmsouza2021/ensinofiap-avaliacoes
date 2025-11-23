package br.com.repositories.interfaces;

import br.com.entities.db.Curso;
import java.util.UUID;

public interface ICursoRepository {
    Curso buscarPorId(UUID idCurso);
}