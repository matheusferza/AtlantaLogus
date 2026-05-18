package br.com.frutarivideira.viewHelper;

import java.beans.PropertyChangeSupport;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import br.com.frutarivideira.model.Caixa;
import br.com.frutarivideira.model.FormaPagamento;
import br.com.frutarivideira.model.ItemVenda;
import br.com.frutarivideira.model.Venda;
import br.com.frutarivideira.util.ButtonEditor;
import br.com.frutarivideira.view.tablemodel.VendaManager;

public class VendaViewHelper {
	private int id;

	private int codigoNotaFiscal;

	private BigDecimal totalVenda;

	private Date dataVenda;

	private FormaPagamento formaPagamento;

	private Caixa caixa;

	private List<ItemVenda> itemVenda;

	private VendaManager manager;

	private ButtonEditor button;

	private boolean selecionado;

	private PropertyChangeSupport propertyChangeSupport = new PropertyChangeSupport(this);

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

	public VendaManager getManager() {
		return manager;
	}

	public void setManager(VendaManager manager) {
		this.manager = manager;
	}

	public ButtonEditor getButton() {
		return button;
	}

	public void setButton(ButtonEditor button) {
		this.button = button;
	}

	public boolean getSelecionado() {
		return selecionado;
	}

	public void setSelecionado(boolean pSelecionado) {
		if (this.selecionado != pSelecionado) {
			this.selecionado = pSelecionado;
			if (pSelecionado) {
				manager.setAsSelecionado(this);
			}
			propertyChangeSupport.firePropertyChange("selecionado", !pSelecionado, pSelecionado);
		}
	}

	public PropertyChangeSupport getPropertyChangeSupport() {
		return propertyChangeSupport;
	}

	public void setPropertyChangeSupport(PropertyChangeSupport propertyChangeSupport) {
		this.propertyChangeSupport = propertyChangeSupport;
	}

	public BigDecimal totalVenda() {
		BigDecimal total = new BigDecimal("0.00");
		for (int i = 0; i < itemVenda.size(); i++) {
			total = total.add(itemVenda.get(i).getValorTotal());
		}
		return total;
	}

	public VendaViewHelper vendaToVendaViewHelper(Venda venda) {
		VendaViewHelper vendaViewHelper = new VendaViewHelper();

		vendaViewHelper.setId(venda.getId());
		vendaViewHelper.setCodigoNotaFiscal(venda.getCodigoNotaFiscal());
		vendaViewHelper.setTotalVenda(venda.getTotalVenda());
		vendaViewHelper.setDataVenda(venda.getDataVenda());
		vendaViewHelper.setFormaPagamento(venda.getFormaPagamento());
		vendaViewHelper.setCaixa(venda.getCaixa());
		vendaViewHelper.setItemVenda(venda.getItemVenda());
		return vendaViewHelper;
	}
}
