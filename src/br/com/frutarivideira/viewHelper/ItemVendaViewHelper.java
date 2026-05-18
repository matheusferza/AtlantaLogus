package br.com.frutarivideira.viewHelper;

import java.beans.PropertyChangeSupport;
import java.math.BigDecimal;

import br.com.frutarivideira.model.ItemVenda;
import br.com.frutarivideira.model.Produto;
import br.com.frutarivideira.model.Venda;
import br.com.frutarivideira.view.tablemodel.ItemVendaManager;

public class ItemVendaViewHelper {
	private int id;

	private int codigo;

	private BigDecimal quantidade;

	private BigDecimal valorUnitario;

	private BigDecimal valorTotal;

	private Produto produto;

	private Venda venda;

	private ItemVendaManager manager;
	
	private PropertyChangeSupport propertyChangeSupport = new PropertyChangeSupport(this);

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

	public BigDecimal totalItem(BigDecimal valor, BigDecimal quantidade) {
		return valor.multiply(quantidade);
	}

	public ItemVendaManager getManager() {
		return manager;
	}

	public void setManager(ItemVendaManager manager) {
		this.manager = manager;
	}
	
	public PropertyChangeSupport getPropertyChangeSupport() {
		return propertyChangeSupport;
	}

	public void setPropertyChangeSupport(PropertyChangeSupport propertyChangeSupport) {
		this.propertyChangeSupport = propertyChangeSupport;
	}

	public ItemVendaViewHelper vendaToVendaViewHelper(ItemVenda itemVenda) {
		ItemVendaViewHelper vendaViewHelper = new ItemVendaViewHelper();
		
		vendaViewHelper.setId(itemVenda.getId());
		vendaViewHelper.setCodigo(itemVenda.getCodigo());
		vendaViewHelper.setProduto(itemVenda.getProduto());
		vendaViewHelper.setQuantidade(itemVenda.getQuantidade());
		vendaViewHelper.setValorUnitario(itemVenda.getValorUnitario());
		vendaViewHelper.setValorTotal(itemVenda.getValorTotal());
		vendaViewHelper.setVenda(itemVenda.getVenda());
		
		return vendaViewHelper;
	}
}
