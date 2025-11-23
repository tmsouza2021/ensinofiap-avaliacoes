package br.com.entities.db;

import java.util.List;
import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import br.com.entities.db.Perfil;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usuario")
@Getter
@Setter
public class Aluno extends PanacheEntityBase {
	@Id
    private UUID id;
    private String nome;
	private String email;
	private Boolean ativo;

	@ManyToOne
	@JoinColumn(name = "id_perfil", columnDefinition = "int")
	private Perfil perfil;
	
	public static Aluno buscarPorId(UUID idAluno) {
		List<Aluno> alunos = Aluno.list("select a from Aluno a where a.perfil.id = 1 and a.ativo = true and a.id = ?1", idAluno);
		
		return alunos.get(0);
	}
}