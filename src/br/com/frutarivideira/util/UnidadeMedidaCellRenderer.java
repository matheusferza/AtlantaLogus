package br.com.frutarivideira.util;

import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

import br.com.frutarivideira.model.UnidadeMedida;
 
public class UnidadeMedidaCellRenderer extends DefaultListCellRenderer {
 
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    public Component getListCellRendererComponent(JList<? extends Object> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
         
        if (value instanceof UnidadeMedida) {
            UnidadeMedida unidadeMedida = (UnidadeMedida) value;
            setText(unidadeMedida.getDescricao());
        }
        return this;
    }
}