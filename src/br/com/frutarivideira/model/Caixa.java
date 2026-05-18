package br.com.frutarivideira.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Entity
@Table(name = "caixa")
public class Caixa {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "caixa_generator")
	@SequenceGenerator(name = "caixa_generator", sequenceName = "caixa_seq", allocationSize = 1)
	private int id;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "data_hora_abertura")
	private Date dataHoraAbertura;
	
	@Column(name = "valor_abertura")
	private BigDecimal troco;
	
	@Column(name = "valor_fechamento")
	private BigDecimal saldoCaixa;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "data_hora_fechamento")
	private Date dataHoraFechamento;

	@ManyToOne
	private DescricaoCaixa descricao;

	@ManyToOne
	@JoinColumn(name = "status_id", referencedColumnName = "id")
	private Status status;

	@OneToOne
	private Funcionario funcionario;

	@OneToMany(mappedBy = "caixa")
	@Fetch(FetchMode.JOIN)
	private List<Venda> venda;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Date getDataHoraAbertura() {
		return dataHoraAbertura;
	}

	public void setDataHoraAbertura(Date dataHoraAbertura) {
		this.dataHoraAbertura = dataHoraAbertura;
	}

	public BigDecimal getTroco() {
		return troco;
	}

	public void setTroco(BigDecimal troco) {
		this.troco = troco;
	}

	public BigDecimal getSaldoCaixa() {
		return saldoCaixa;
	}

	public void setSaldoCaixa(BigDecimal saldoCaixa) {
		this.saldoCaixa = saldoCaixa;
	}

	public Date getDataHoraFechamento() {
		return dataHoraFechamento;
	}

	public void setDataHoraFechamento(Date dataHoraFechamento) {
		this.dataHoraFechamento = dataHoraFechamento;
	}

	public DescricaoCaixa getDescricao() {
		return descricao;
	}

	public void setDescricao(DescricaoCaixa descricao) {
		this.descricao = descricao;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Funcionario getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(Funcionario funcionario) {
		this.funcionario = funcionario;
	}

	public List<Venda> getVenda() {
		return venda;
	}

	public void setVenda(List<Venda> venda) {
		this.venda = venda;
	}
}
