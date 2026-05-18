package br.com.frutarivideira.util;

import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

import br.com.frutarivideira.model.DescricaoCaixa;
 
public class DescricaoCaixaCellRenderer extends DefaultListCellRenderer {
 
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    public Component getListCellRendererComponent(JList<? extends Object> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
         
        if (value instanceof DescricaoCaixa) {
            DescricaoCaixa descricaoCaixa = (DescricaoCaixa) value;
            setText(descricaoCaixa.getDescricao());
        }
        return this;
    }
}