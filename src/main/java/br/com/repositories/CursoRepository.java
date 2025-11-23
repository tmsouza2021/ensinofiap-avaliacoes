package br.com.repositories;

import br.com.repositories.interfaces.ICursoRepository;
import jakarta.enterprise.context.RequestScoped;
import br.com.entities.db.Curso;
import java.util.UUID;

@RequestScoped
public class CursoRepository implements ICursoRepository{
    @Override
    public Curso buscarPorId(UUID idCurso) {
        return Curso.findById(idCurso);
    }
}