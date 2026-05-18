package br.com.frutarivideira.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "formaPagamento")
public class FormaPagamento {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "formaPagamento_generator")
	@SequenceGenerator(name="formaPagamento_generator", sequenceName = "formaPagamento_seq", allocationSize=1)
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
