package br.com.entities.db;

import java.util.List;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "avaliacao")
@Getter
@Setter
public class Avaliacao extends PanacheEntityBase{

    private UUID id;
    private String descricao;
    private Boolean isUrgente;
    private Integer nota;
    private Curso curso;
    private Aluno aluno;

    public static Avaliacao buscarPorId(UUID id) {
        return Avaliacao.findById(id);
    }

    public static List<Avaliacao> buscarPorCurso(UUID idCurso) {
        return Avaliacao.list("select from Avaliacao a where a.curso.id = ?1", idCurso);
    }

	public static void salvar(Avaliacao avaliacao) {
		Avaliacao.persist(avaliacao);
	}
}