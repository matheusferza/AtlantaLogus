package br.com.frutarivideira.model;

import java.math.BigDecimal;
import java.util.Locale;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "itemVenda")
public class ItemVenda {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "itemVenda_generator")
	@SequenceGenerator(name = "itemVenda_generator", sequenceName = "itemVenda_seq", allocationSize = 1)
	private int id;

	@Column(name = "codigo")
	private int codigo;

	@Column(name = "quantidade")
	private BigDecimal quantidade;

	@Column(name = "valorUnitario")
	private BigDecimal valorUnitario;

	@Column(name = "valorTotal")
	private BigDecimal valorTotal;

	@OneToOne
	private Produto produto;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "venda_id", nullable = false)
	private Venda venda;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public BigDecimal getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(BigDecimal quantidade) {
		this.quantidade = quantidade;
	}

	public BigDecimal getValorUnitario() {
		return valorUnitario;
	}

	public void setValorUnitario(BigDecimal valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(BigDecimal valorTotal) {
		this.valorTotal = valorTotal;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Venda getVenda() {
		return venda;
	}

	public void setVenda(Venda venda) {
		this.venda = venda;
	}

	public BigDecimal totalItem(BigDecimal pPrecoVenda, BigDecimal pQtdPeso) {		
		BigDecimal multiplicacao = pPrecoVenda.multiply(pQtdPeso);
		
		return precisaoCasaDecimais(2, multiplicacao);
	}

	private BigDecimal precisaoCasaDecimais(int pCasaDecimais, BigDecimal qtdPeso) {
		String qtdCasas = "%."+pCasaDecimais+"f", textoValor = "0";
		
		textoValor = String.format(Locale.getDefault(), qtdCasas, qtdPeso);
		
		return new BigDecimal(textoValor.replace(",", "."));
	}
}
