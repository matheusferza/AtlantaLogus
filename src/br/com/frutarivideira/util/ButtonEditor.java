package br.com.frutarivideira.util;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultCellEditor;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTable;

public class ButtonEditor extends DefaultCellEditor {
	private static final long serialVersionUID = 1L;

	protected JButton btnPesquisa;
	private String label;
	private boolean isPushed;

	public ButtonEditor(JCheckBox checkBox) {
		super(checkBox);
		btnPesquisa = new JButton();
		
		ClassLoader urlLoader = ClassLoader.getSystemClassLoader();
		
		btnPesquisa.setIcon(new ImageIcon(urlLoader.getResource("Icones/magnifier.png")));

		btnPesquisa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				fireEditingStopped();
			}
		});
	}

	public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
		ClassLoader urlLoader = ClassLoader.getSystemClassLoader();
		btnPesquisa.setIcon(new ImageIcon(urlLoader.getResource("Icones/magnifier.png")));
		if (isSelected) {
			btnPesquisa.setForeground(table.getSelectionForeground());
			btnPesquisa.setBackground(table.getSelectionBackground());
		} else {
			btnPesquisa.setForeground(table.getForeground());
			btnPesquisa.setBackground(table.getBackground());
		}
		label = (value == null) ? "" : value.toString();
		btnPesquisa.setText(label);
		isPushed = true;
		return btnPesquisa;
	}

	public Object getCellEditorValue() {
		if (isPushed) {
			//JOptionPane.showMessageDialog(btnPesquisa, "Abre lista de Items");
		}
		isPushed = false;
		return new String(label);
	}

	public boolean stopCellEditing() {
		isPushed = false;
		return super.stopCellEditing();
	}

	protected void fireEditingStopped() {
		super.fireEditingStopped();
	}
}