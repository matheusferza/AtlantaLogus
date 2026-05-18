package br.com.frutarivideira.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "sexo")
public class Sexo {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sexo_generator")
	@SequenceGenerator(name="sexo_generator", sequenceName = "sexo_seq", allocationSize=1)
	private int id;

	@Column(name = "descricao")
	private String descricao;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
}
