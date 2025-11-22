package br.com.entities.db;

import java.util.UUID;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "usuario")
@Getter
@Setter
public class Aluno extends PanacheEntity{
    @Id
    private UUID id;
    private String nome;
	private String email;
	private Boolean ativo;
	private Perfil perfil;	
	
	public static Aluno buscarPorId(UUID idAluno) {
		return Aluno.list("select a from Aluno where a.perfil.id = 2 and a.ativo = true and a.id = ?1", idAluno);
	}
}