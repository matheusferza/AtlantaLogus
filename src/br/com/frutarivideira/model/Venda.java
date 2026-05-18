package br.com.frutarivideira.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Entity
@Table(name = "venda")
public class Venda {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "venda_generator")
	@SequenceGenerator(name = "venda_generator", sequenceName = "venda_seq", allocationSize = 1)
	private int id;

	@Column(name = "codigoNotaFiscal")
	private int codigoNotaFiscal;

	@Column(name = "totalVenda")
	private BigDecimal totalVenda;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "dataVenda")
	private Date dataVenda;

	@ManyToOne
	@JoinColumn(name = "formaPagamento_id")
	private FormaPagamento formaPagamento;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "caixa_id", nullable = false)
	private Caixa caixa;

	@OneToMany(cascade={CascadeType.ALL},mappedBy = "venda")
	@Fetch(FetchMode.JOIN)
	private List<ItemVenda> itemVenda = new ArrayList<ItemVenda>();

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCodigoNotaFiscal() {
		return codigoNotaFiscal;
	}

	public void setCodigoNotaFiscal(int codigoNotaFiscal) {
		this.codigoNotaFiscal = codigoNotaFiscal;
	}

	public BigDecimal getTotalVenda() {
		return totalVenda;
	}

	public void setTotalVenda(BigDecimal totalVenda) {
		this.totalVenda = totalVenda;
	}

	public Date getDataVenda() {
		return dataVenda;
	}

	public void setDataVenda(Date dataVenda) {
		this.dataVenda = dataVenda;
	}

	public FormaPagamento getFormaPagamento() {
		return formaPagamento;
	}

	public void setFormaPagamento(FormaPagamento formaPagamento) {
		this.formaPagamento = formaPagamento;
	}

	public Caixa getCaixa() {
		return caixa;
	}

	public void setCaixa(Caixa caixa) {
		this.caixa = caixa;
	}

	public List<ItemVenda> getItemVenda() {
		return itemVenda;
	}

	public void setItemVenda(List<ItemVenda> itemVenda) {
		this.itemVenda = itemVenda;
	}

	public BigDecimal totalVenda() {
		BigDecimal total = new BigDecimal("0.00");
		for (int i = 0; i < itemVenda.size(); i++) {
			total = total.add(itemVenda.get(i).getValorTotal());
		}
		return total;
	}
}
