package br.com.frutarivideira.model;

import java.math.BigDecimal;
import java.util.Locale;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "produto")
public class Produto {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "produto_generator")
	@SequenceGenerator(name = "produto_generator", sequenceName = "produto_seq", allocationSize = 1)
	private int id;

	@Column(name = "codigobarras")
	private String codigobarras;

	@Column(name = "descricao")
	private String descricao;

	@Column(name = "precoCompra")
	private BigDecimal precoCompra;

	@Column(name = "precoVenda")
	private BigDecimal precoVenda;

	@Column(name = "quantidade")
	private BigDecimal quantidade;

	@Column(name = "marca")
	private String marca;

	@ManyToOne
	@JoinColumn(name = "id_unidadeMedida", referencedColumnName = "id")
	private UnidadeMedida unidadeMedida;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodigobarras() {
		return codigobarras;
	}

	public void setCodigobarras(String codigobarras) {
		this.codigobarras = codigobarras;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public BigDecimal getPrecoCompra() {
		return precoCompra;
	}

	public void setPrecoCompra(BigDecimal precoCompra) {
		this.precoCompra = precoCompra;
	}

	public BigDecimal getPrecoVenda() {
		return precoVenda;
	}

	public void setPrecoVenda(BigDecimal precoVenda) {
		this.precoVenda = precoVenda;
	}

	public BigDecimal getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(BigDecimal quantidade) {
		this.quantidade = quantidade;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public UnidadeMedida getUnidadeMedida() {
		return unidadeMedida;
	}

	public void setUnidadeMedida(UnidadeMedida unidadeMedida) {
		this.unidadeMedida = unidadeMedida;
	}
	
	public BigDecimal subtrairBigDecimal(BigDecimal pPrecoVenda, BigDecimal pQtdPeso) {
		BigDecimal multiplicacao = pPrecoVenda.subtract(pQtdPeso);
		
		return precisaoCasaDecimais(3, multiplicacao);
	}

	private BigDecimal precisaoCasaDecimais(int pCasaDecimais, BigDecimal qtdPeso) {
		String qtdCasas = "%."+pCasaDecimais+"f", textoValor = "0";
		
		textoValor = String.format(Locale.getDefault(), qtdCasas, qtdPeso);
		
		return new BigDecimal(textoValor.replace(",", "."));
	}
}
