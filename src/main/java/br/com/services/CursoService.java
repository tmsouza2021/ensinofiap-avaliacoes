package br.com.services;

import br.com.services.interfaces.ICursoService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import br.com.entities.db.Curso;
import br.com.repositories.interfaces.ICursoRepository;
import java.util.UUID;

@RequestScoped
public class CursoService implements ICursoService{

    @Inject
    private ICursoRepository cursoRepository;

    @Override
    public Curso buscarPorId(UUID idCurso) {
        return cursoRepository.buscarPorId(idCurso);
    }
}