package br.com.frutarivideira.util;

import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

import br.com.frutarivideira.model.Sexo;
 
public class SexoCellRenderer extends DefaultListCellRenderer {
 
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    public Component getListCellRendererComponent(JList<? extends Object> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
         
        if (value instanceof Sexo) {
            Sexo sexo = (Sexo) value;
            setText(sexo.getDescricao());
        }
        return this;
    }
}