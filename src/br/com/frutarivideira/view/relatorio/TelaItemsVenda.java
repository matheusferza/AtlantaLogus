package br.com.frutarivideira.view.relatorio;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import br.com.frutarivideira.model.ItemVenda;
import br.com.frutarivideira.model.Venda;
import br.com.frutarivideira.view.tablemodel.ItemVendaManager;
import br.com.frutarivideira.view.tablemodel.ItemVendaTableModel;
import br.com.frutarivideira.viewHelper.ItemVendaViewHelper;

public class TelaItemsVenda extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JScrollPane sclItemVenda;
	private JTable tblItemVenda;
	private ItemVendaTableModel model;

	/**
	 * Create the application.
	 */
	public TelaItemsVenda() {
		setResizable(false);
		initialize();
	}

	public void listarItemVenda(Venda pVendaTemp) {
		ItemVendaManager manager = new ItemVendaManager();
		ItemVendaViewHelper vendaTemp = new ItemVendaViewHelper();

		for (ItemVenda itemVenda : pVendaTemp.getItemVenda()) {
			vendaTemp = vendaTemp.vendaToVendaViewHelper(itemVenda);
			manager.addItemVenda(vendaTemp);
		}
		model = new ItemVendaTableModel(manager);
		tblItemVenda.setModel(model);
		
		tblItemVenda.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		
		tblItemVenda.getColumnModel().getColumn(0).setPreferredWidth(69);
		tblItemVenda.getColumnModel().getColumn(1).setPreferredWidth(70);
		tblItemVenda.getColumnModel().getColumn(2).setPreferredWidth(200);
		tblItemVenda.getColumnModel().getColumn(3).setPreferredWidth(70);
		tblItemVenda.getColumnModel().getColumn(4).setPreferredWidth(130);
		tblItemVenda.getColumnModel().getColumn(5).setPreferredWidth(130);
		
		tblItemVenda.getTableHeader().resizeAndRepaint();
	}

	/**
	 * Initialize the contents of the 
	 */
	private void initialize() {
		setBounds(250, 0, 731, 479);
		
		tblItemVenda = new JTable();
		
		tblItemVenda.setBackground(new java.awt.Color(255, 250, 194));
		tblItemVenda.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
		tblItemVenda.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
		
		JPanel pnPrincipal = new JPanel();
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 414, Short.MAX_VALUE)
					.addContainerGap())
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
					.addContainerGap())
		);
		
		sclItemVenda = new JScrollPane();
		GroupLayout gl_pnPrincipal = new GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addContainerGap()
					.addComponent(sclItemVenda, GroupLayout.PREFERRED_SIZE, 675, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(60, Short.MAX_VALUE))
		);
		gl_pnPrincipal.setVerticalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addContainerGap()
					.addComponent(sclItemVenda, GroupLayout.PREFERRED_SIZE, 395, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(31, Short.MAX_VALUE))
		);
		
		sclItemVenda.setViewportView(tblItemVenda);
		pnPrincipal.setLayout(gl_pnPrincipal);
		getContentPane().setLayout(groupLayout);
	}
}
