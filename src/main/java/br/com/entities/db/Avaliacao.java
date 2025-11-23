package br.com.entities.db;

import java.util.List;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;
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
    @Id
    @GeneratedValue(generator = "UUID")
    private UUID id;
    private String descricao;

    @Column(name = "is_urgente")
    private Boolean isUrgente;
    private Integer nota;

    @ManyToOne
	@JoinColumn(name = "id_curso", columnDefinition = "uniqueidentifier")
    private Curso curso;

    @ManyToOne
	@JoinColumn(name = "id_aluno", columnDefinition = "uniqueidentifier")
    private Aluno aluno;

    public static Avaliacao buscarPorId(UUID id) {
        return Avaliacao.findById(id);
    }

    public static List<Avaliacao> buscarPorCurso(UUID idCurso) {
        return Avaliacao.list("select a from Avaliacao a where a.curso.id = ?1", idCurso);
    }

    @Transactional
	public static void salvar(Avaliacao avaliacao) {
		Avaliacao.persist(avaliacao);
	}
}