package br.com.frutarivideira.view.relatorio;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTable;

import br.com.frutarivideira.controller.ProdutoController;
import br.com.frutarivideira.model.Produto;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.view.tablemodel.ProdutoTableModel;
import br.com.frutarivideira.view.telacadastro.TelaCadastroProduto;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.GroupLayout;

/**
 *
 * @author user
 */
public class TelaPesquisarProduto extends javax.swing.JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private javax.swing.JButton btnCancelar;
	private javax.swing.JButton btnEditar;
	private javax.swing.JLabel lblPesquisa;
	private javax.swing.JPanel pnPrincipal;
	private javax.swing.JScrollPane sclTabelaProdutos;
	private javax.swing.JTable tblProdutos;
	private javax.swing.JTextField txtPesquisar;

	private Produto produto;
	
	public TelaPesquisarProduto() {
		setTitle(AppInfo.APP_NAME + " - Pesquisar Produtos");
		initComponents();
		listarProdutos();
	}

	public void visualizarListarProdutos(List<Produto> listaUsuario) {
		try {
			ProdutoTableModel model = new ProdutoTableModel();
			JTable jTableUsuarios = new JTable(model);

			for (Produto produto : listaUsuario) {
				Produto proTemp = produto;
				model.addProduto(proTemp);
			}
			tblProdutos.setModel(jTableUsuarios.getModel());
			tblProdutos.getTableHeader().resizeAndRepaint();
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}
	
	public void listarProdutos() {
		try {
			ProdutoController prodController = new ProdutoController();

			List<Produto> listaUsuario = prodController.listar();

			ProdutoTableModel model = new ProdutoTableModel();
			JTable jTableUsuarios = new JTable(model);

			for (Produto produto : listaUsuario) {
				Produto proTemp = produto;
				model.addProduto(proTemp);
			}
			tblProdutos.setModel(jTableUsuarios.getModel());
			tblProdutos.getTableHeader().resizeAndRepaint();
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}

	public void pesquisarProdutos() {
		try {
			ProdutoController produtoController = new ProdutoController();

			List<Produto> listaProduto = produtoController.listarByNome(txtPesquisar.getText());

			ProdutoTableModel model = new ProdutoTableModel();
			JTable jTableProdutos = new JTable(model);

			for (Produto produto : listaProduto) {
				model.addProduto(produto);
			}
			tblProdutos.setModel(jTableProdutos.getModel());
			tblProdutos.getTableHeader().resizeAndRepaint();
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}

	public void deletar() {
		int row = tblProdutos.getSelectedRow();
		String valor = tblProdutos.getValueAt(row, 0).toString();

		Object[] options = { "Confirmar", "Cancelar" };
		switch (JOptionPane.showOptionDialog(null, "Deseja mesmo excluir?", "Informação", JOptionPane.DEFAULT_OPTION,
				JOptionPane.WARNING_MESSAGE, null, options, options[0])) {
		case 0:
			try {
				ProdutoController prodController = new ProdutoController();
				Produto produto = new Produto();
				produto.setId(Integer.parseInt(valor));
				
				prodController.alterar(produto);
			} catch (Exception error) {
				JOptionPane.showMessageDialog(null, error);
			}
			break;
		}
	}

	private void initComponents() {
		setResizable(false);
		setBounds(250, 160, 1045, 550);
		
		//jScrollPane1 = new javax.swing.JScrollPane();
		pnPrincipal = new javax.swing.JPanel();
		txtPesquisar = new javax.swing.JTextField();
		sclTabelaProdutos = new javax.swing.JScrollPane();
		tblProdutos = new javax.swing.JTable();
		btnEditar = new javax.swing.JButton();
		btnCancelar = new javax.swing.JButton();
		lblPesquisa = new javax.swing.JLabel();

		setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

		pnPrincipal.setBackground(new java.awt.Color(255, 255, 255));

		txtPesquisar.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
		
		txtPesquisar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				if (txtPesquisar.getText().length() >= 4) {
					txtPesquisarActionPerformed(evt);
				}
			}
		});
		
		txtPesquisar.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyReleased(java.awt.event.KeyEvent evt) {
				if (txtPesquisar.getText().length() >= 4) {
					txtPesquisarKeyReleased(evt);
				}
			}
		});

		tblProdutos.setBorder(new javax.swing.border.MatteBorder(null));
		tblProdutos.setModel(new javax.swing.table.DefaultTableModel(new Object[][] { { null, null, null, null, null } },
						new String[] { "Título 1", "Título 2", "Título 3", "Título 4", "Título 5" }));
		sclTabelaProdutos.setViewportView(tblProdutos);

		btnEditar.setText("Editar");
		btnEditar.setMaximumSize(new java.awt.Dimension(105, 23));
		btnEditar.setMinimumSize(new java.awt.Dimension(105, 23));
		btnEditar.setPreferredSize(new java.awt.Dimension(105, 23));
		btnEditar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				if (tblProdutos.getSelectedRow() != -1) {
					buttonEditarActionPerformed(evt);
				} else {
					getMensagem("Selecione um Produto da Lista");
				}
			}
		});

		btnCancelar.setText("Cancelar");
		btnCancelar.setMaximumSize(new java.awt.Dimension(105, 23));
		btnCancelar.setMinimumSize(new java.awt.Dimension(105, 23));
		btnCancelar.setPreferredSize(new java.awt.Dimension(105, 23));
		btnCancelar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				ButtonCancelarActionPerformed(evt);
			}
		});
		ClassLoader urlLoader = ClassLoader.getSystemClassLoader();
		lblPesquisa.setIcon(new ImageIcon(urlLoader.getResource("Icones/magnifier.png"))); // NOI18N

		javax.swing.GroupLayout gl_pnPrincipal = new javax.swing.GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
						.addComponent(sclTabelaProdutos, GroupLayout.DEFAULT_SIZE, 996, Short.MAX_VALUE)
						.addGroup(gl_pnPrincipal.createSequentialGroup()
							.addComponent(btnEditar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED, 786, Short.MAX_VALUE)
							.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_pnPrincipal.createSequentialGroup()
							.addComponent(txtPesquisar, GroupLayout.PREFERRED_SIZE, 970, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(lblPesquisa)))
					.addContainerGap())
		);
		gl_pnPrincipal.setVerticalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.TRAILING)
						.addComponent(txtPesquisar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblPesquisa))
					.addGap(5)
					.addComponent(sclTabelaProdutos, GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE)
					.addGap(13)
					.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnEditar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		pnPrincipal.setLayout(gl_pnPrincipal);

		//jScrollPane1.setViewportView(pnPrincipal);

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		layout.setHorizontalGroup(
			layout.createParallelGroup(Alignment.TRAILING)
				.addGroup(layout.createSequentialGroup()
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addComponent(pnPrincipal, GroupLayout.PREFERRED_SIZE, 1016, GroupLayout.PREFERRED_SIZE)
					.addContainerGap())
		);
		layout.setVerticalGroup(
			layout.createParallelGroup(Alignment.LEADING)
				.addGroup(layout.createSequentialGroup()
					.addContainerGap(5, Short.MAX_VALUE)
					.addComponent(pnPrincipal, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
		);
		getContentPane().setLayout(layout);
	}

	private void txtPesquisarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_txtPesquisarActionPerformed
		pesquisarProdutos();
	}

	private void ButtonCancelarActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_ButtonCancelarActionPerformed
		setVisible(false);
	}

	private void txtPesquisarKeyReleased(java.awt.event.KeyEvent evt) {// GEN-FIRST:event_txtPesquisarKeyReleased
		pesquisarProdutos();
	}

	private void buttonEditarActionPerformed(java.awt.event.ActionEvent evt) {
		this.dispose();
		int seleciona = tblProdutos.getSelectedRow();

		Produto produtoTemp = ((ProdutoTableModel) tblProdutos.getModel()).getProduto(seleciona);
		setProduto(produtoTemp);

		TelaCadastroProduto enditarProduto = null;
		try {
			enditarProduto = new TelaCadastroProduto();
		} catch (ClassNotFoundException ex) {
			Logger.getLogger(TelaPesquisarFuncionario.class.getName()).log(Level.SEVERE, null, ex);
		}
		enditarProduto.setVisible(true);
		enditarProduto.editarProduto(getProduto());
	}
	
	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	private void getMensagem(String mensagem) {
		JOptionPane oPane = new JOptionPane(mensagem);
		
		JDialog dialog = oPane.createDialog(oPane, mensagem);
		dialog.setModal(true);
		dialog.setVisible(true);
	}
}
