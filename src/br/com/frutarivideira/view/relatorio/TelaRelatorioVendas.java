package br.com.frutarivideira.view.relatorio;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.table.TableColumn;
import javax.swing.text.MaskFormatter;

import br.com.frutarivideira.controller.VendaController;
import br.com.frutarivideira.model.ItemVenda;
import br.com.frutarivideira.model.Venda;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.util.ButtonEditor;
import br.com.frutarivideira.util.ButtonRenderer;
import br.com.frutarivideira.view.tablemodel.VendaManager;
import br.com.frutarivideira.view.tablemodel.VendaTableModel;
import br.com.frutarivideira.view.telacaixa.TelaGerente;
import br.com.frutarivideira.view.telacaixa.TelaInicial;
import br.com.frutarivideira.viewHelper.VendaViewHelper;

/**
 *
 * @author user
 */
public class TelaRelatorioVendas extends javax.swing.JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private TelaInicial inicial;
	private JTable tblProdutos;

	private JScrollPane sclTabelaProdutos;

	private JPanel pnPrincipal;

	private TelaGerente telaGerente;
	private JPanel pnDadosConsulta;
	private JLabel lblDataConsulta;
	private JButton btnPesquisa;

	private JFormattedTextField txtDataConsulta;

	private MaskFormatter dateMask;

	private ButtonEditor btnItemVenda;
	private	ButtonRenderer buttonRenderer;

	private VendaTableModel model;
	private static final DateFormat df = new SimpleDateFormat("dd/MM/yyyy");

	public TelaRelatorioVendas(TelaGerente telaGerente) {
		this.telaGerente = telaGerente;
		initComponents();
	}

	public TelaRelatorioVendas() {
		initComponents();
	}

	private void initComponents() {
		setResizable(false);
		setBounds(250, 0, 1000, 630);
		setTitle(AppInfo.APP_NAME + " - Relatório de Vendas");

		pnPrincipal = new JPanel();

		sclTabelaProdutos = new JScrollPane();
		tblProdutos = new JTable();

		tblProdutos.setBorder(new javax.swing.border.MatteBorder(null));
		sclTabelaProdutos.setViewportView(tblProdutos);
		
		buttonRenderer = new ButtonRenderer();
		btnItemVenda = new ButtonEditor(new JCheckBox());
		
		ClassLoader urlLoader = ClassLoader.getSystemClassLoader();
		buttonRenderer.setIcon(new ImageIcon(urlLoader.getResource("Icones/magnifier.png")));

		btnPesquisa = new JButton();
		btnPesquisa.setVerticalAlignment(SwingConstants.BOTTOM);
		btnPesquisa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarVendas();
			}
		});
		
		pnDadosConsulta = new JPanel();
		
		txtDataConsulta = new JFormattedTextField(df);
        try {
			dateMask = new MaskFormatter("##/##/####");
			dateMask.setPlaceholderCharacter('_');
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
        dateMask.install(txtDataConsulta);		
        txtDataConsulta.setText(df.format(new Date()));
        
        txtDataConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				listarVendas();
			}
		});
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addComponent(pnPrincipal, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 974, Short.MAX_VALUE)
						.addComponent(pnDadosConsulta, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 974, Short.MAX_VALUE))
					.addContainerGap())
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(Alignment.LEADING, groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(pnDadosConsulta, GroupLayout.PREFERRED_SIZE, 72, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 501, Short.MAX_VALUE)
					.addContainerGap())
		);
		lblDataConsulta = new JLabel("Informe a Data para Consulta");
		
		btnPesquisa.setIcon(new ImageIcon(urlLoader.getResource("Icones/magnifier.png"))); // NOI18N
		GroupLayout gl_pnDadosConsulta = new GroupLayout(pnDadosConsulta);
		gl_pnDadosConsulta.setHorizontalGroup(
			gl_pnDadosConsulta.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnDadosConsulta.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnDadosConsulta.createParallelGroup(Alignment.LEADING)
						.addComponent(lblDataConsulta, GroupLayout.PREFERRED_SIZE, 228, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_pnDadosConsulta.createSequentialGroup()
							.addComponent(txtDataConsulta, GroupLayout.PREFERRED_SIZE, 206, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(btnPesquisa, GroupLayout.PREFERRED_SIZE, 31, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(721, Short.MAX_VALUE))
		);
		gl_pnDadosConsulta.setVerticalGroup(
			gl_pnDadosConsulta.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnDadosConsulta.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblDataConsulta)
					.addGap(11)
					.addGroup(gl_pnDadosConsulta.createParallelGroup(Alignment.LEADING)
						.addComponent(btnPesquisa, GroupLayout.DEFAULT_SIZE, 25, Short.MAX_VALUE)
						.addComponent(txtDataConsulta, GroupLayout.DEFAULT_SIZE, 25, Short.MAX_VALUE))
					.addContainerGap())
		);
		pnDadosConsulta.setLayout(gl_pnDadosConsulta);

		GroupLayout gl_pnPrincipal = new GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addComponent(sclTabelaProdutos, GroupLayout.DEFAULT_SIZE, 681, Short.MAX_VALUE));

		gl_pnPrincipal.setVerticalGroup(gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addComponent(sclTabelaProdutos, GroupLayout.DEFAULT_SIZE, 474, Short.MAX_VALUE));

		pnPrincipal.setLayout(gl_pnPrincipal);
		getContentPane().setLayout(groupLayout);
	}

	public TelaInicial getInicial() {
		return inicial;
	}

	public void setInicial(TelaInicial inicial) {
		this.inicial = inicial;
	}

	public TelaGerente getTelaGerente() {
		return telaGerente;
	}

	public void setTelaGerente(TelaGerente telaGerente) {
		this.telaGerente = telaGerente;
	}

	public void mostraItemsVenda() {
		VendaController vController = new VendaController();
		
		int seleciona = tblProdutos.getSelectedRow();
		VendaViewHelper txtCodigo = (VendaViewHelper) tblProdutos.getModel().getValueAt(seleciona, 6);
		
		Venda vendaTemp = null;
		try {
			vendaTemp = vController.consultar(txtCodigo.getId());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		for (ItemVenda itemVenda : vendaTemp.getItemVenda()) {
			System.out.println(itemVenda.getProduto().getDescricao());
			System.out.println(itemVenda.getQuantidade());
			System.out.println(itemVenda.getValorUnitario());
			System.out.println(itemVenda.getValorTotal());
		}
	}
	
	public void listarVendas() {
		try {
			VendaController prodController = new VendaController();
			
			List<Venda> listaUsuario = prodController.listarByDate(txtDataConsulta.getText());

			VendaManager manager = new VendaManager();
			VendaViewHelper vendaTemp = new VendaViewHelper();

			for (Venda venda : listaUsuario) {
				vendaTemp = vendaTemp.vendaToVendaViewHelper(venda);
				manager.addVendaViewHelper(vendaTemp);
			}

			model = new VendaTableModel(manager);
			tblProdutos.setModel(model);

			TableColumn column = tblProdutos.getColumnModel().getColumn(6);

			column.setCellEditor(btnItemVenda);
			column.setCellRenderer(buttonRenderer);

			tblProdutos.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			
			tblProdutos.getColumnModel().getColumn(0).setPreferredWidth(86);
			tblProdutos.getColumnModel().getColumn(1).setPreferredWidth(160);
			tblProdutos.getColumnModel().getColumn(2).setPreferredWidth(160);
			tblProdutos.getColumnModel().getColumn(3).setPreferredWidth(160);
			tblProdutos.getColumnModel().getColumn(4).setPreferredWidth(160);
			tblProdutos.getColumnModel().getColumn(5).setPreferredWidth(160);
			tblProdutos.getColumnModel().getColumn(6).setPreferredWidth(80);
			
			tblProdutos.getTableHeader().resizeAndRepaint();
		} catch (Exception error) {
			System.out.println(error.getCause());
			System.out.println(error.getMessage());
			JOptionPane.showMessageDialog(null, error);
		}
	}
}
