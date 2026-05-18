package br.com.frutarivideira.view.tablemodel;

import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;
import javax.swing.ComboBoxModel;

import br.com.frutarivideira.enums.CaixaEnum;
import br.com.frutarivideira.model.DescricaoCaixa;
 
public class DescricaoCaixaComboModel extends AbstractListModel<Object> implements ComboBoxModel<Object> {
 
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<DescricaoCaixa> listDescricaoCaixa;
    private DescricaoCaixa selectedDescricaoCaixa;
    private final static int FIRSTINDEX = 0;
 
    public DescricaoCaixaComboModel() {
        this.listDescricaoCaixa = new ArrayList<DescricaoCaixa>();
    }
     
    public DescricaoCaixaComboModel(List<DescricaoCaixa> listDescricaoCaixa) {
        this();
        this.listDescricaoCaixa.addAll(listDescricaoCaixa);
        if (getSize() > 0) {
            setSelectedItem(this.listDescricaoCaixa.get(FIRSTINDEX));
        }
    }

    public DescricaoCaixaComboModel(CaixaEnum[] pListDescricaoCaixa) {
        this();
        for (int i = 0; i < pListDescricaoCaixa.length; i++) {
        	CaixaEnum descricaoCaixaEnum = pListDescricaoCaixa[i];
        	DescricaoCaixa descricaoCaixaTemp = new DescricaoCaixa();
        	descricaoCaixaTemp.setId(i +1);
        	descricaoCaixaTemp.setDescricao(descricaoCaixaEnum.getSexo(i).name());
        	this.listDescricaoCaixa.add(descricaoCaixaTemp);
		}
        if (getSize() > 0) {
            setSelectedItem(this.listDescricaoCaixa.get(FIRSTINDEX));
        }
	}
    
    @Override
    public Object getElementAt(int index) {
        return listDescricaoCaixa.get(index);
    }
 
    @Override
    public int getSize() {
        return listDescricaoCaixa.size();
    }
 
    @Override
    public Object getSelectedItem() {
        return selectedDescricaoCaixa;
    }
 
    @Override
    public void setSelectedItem(Object anItem) {
        selectedDescricaoCaixa = (DescricaoCaixa) anItem;
    }
     
    public void addDescricaoCaixa(DescricaoCaixa descricaoCaixa) {
        listDescricaoCaixa.add(descricaoCaixa);
        fireIntervalAdded(this, getSize() - 1, getSize() - 1);
        setSelectedItem(listDescricaoCaixa.get(getSize() - 1));
    }
     
    public void addListDescricaoCaixa(List<DescricaoCaixa> descricaoCaixa) {
        int primeiraLinha = getSize();
        listDescricaoCaixa.addAll(descricaoCaixa);
        fireIntervalAdded(this, primeiraLinha, primeiraLinha  + descricaoCaixa.size());
        setSelectedItem(listDescricaoCaixa.get(getSize() - 1));
    }
     
    public void removeDescricaoCaixa() {
        listDescricaoCaixa.remove(getSelectedItem());
        fireIntervalRemoved(this, FIRSTINDEX, getSize() - 1);
        setSelectedItem(listDescricaoCaixa.get(FIRSTINDEX));
    }
     
    public void clear() {
        listDescricaoCaixa.clear();
        fireContentsChanged(this, FIRSTINDEX, getSize() - 1);
    }
}