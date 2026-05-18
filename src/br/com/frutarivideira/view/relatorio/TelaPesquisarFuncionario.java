package br.com.frutarivideira.view.relatorio;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.LayoutStyle.ComponentPlacement;

import br.com.frutarivideira.controller.FuncionarioController;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.view.tablemodel.FuncionarioTableModel;
import br.com.frutarivideira.view.telacadastro.TelaCadastroFuncionario;

/**
 *
 * @author user
 */
public class TelaPesquisarFuncionario extends javax.swing.JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JButton btnCancelar;
	private javax.swing.JButton btnEditar;
	private javax.swing.JLabel lblPesquisar;
	private javax.swing.JPanel pnPrincipal;
	//private javax.swing.JScrollPane jScrollPane1;
	private javax.swing.JScrollPane sclPanel;
	private javax.swing.JTable tblFuncionarios;
	private javax.swing.JTextField txtPesquisar;
	
	private Funcionario funcionario;
	// End of variables declaration//GEN-END:variables
	
	public TelaPesquisarFuncionario() throws ClassNotFoundException {
		initComponents();
		listarFuncionarios();
	}

	public void listarFuncionarios() throws ClassNotFoundException {
		try {
			FuncionarioController funcController = new FuncionarioController();
			List<Funcionario> listaFuncionario = funcController.listarByNome(txtPesquisar.getText());

			FuncionarioTableModel model = new FuncionarioTableModel();
			JTable jTableFuncionarios = new JTable(model);
			for (Funcionario funcionario : listaFuncionario) {
				model.addFuncionario(funcionario);
			}
			tblFuncionarios.setModel(jTableFuncionarios.getModel());
			tblFuncionarios.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			tblFuncionarios.getColumnModel().getColumn(0).setPreferredWidth(30);
			tblFuncionarios.getColumnModel().getColumn(1).setPreferredWidth(185);
			tblFuncionarios.getColumnModel().getColumn(2).setPreferredWidth(110);
			tblFuncionarios.getColumnModel().getColumn(3).setPreferredWidth(70);
			tblFuncionarios.getColumnModel().getColumn(4).setPreferredWidth(100);
			tblFuncionarios.getColumnModel().getColumn(5).setPreferredWidth(100);
			tblFuncionarios.getColumnModel().getColumn(6).setPreferredWidth(70);
			tblFuncionarios.getColumnModel().getColumn(7).setPreferredWidth(70);
			tblFuncionarios.getColumnModel().getColumn(8).setPreferredWidth(190);
			tblFuncionarios.getTableHeader().resizeAndRepaint();
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}

	public void pesquisarFuncionarios() {
		try {
			FuncionarioController funcController = new FuncionarioController();
			List<Funcionario> listaFuncionario = funcController.listarByNome(txtPesquisar.getText());

			FuncionarioTableModel model = new FuncionarioTableModel();
			JTable jTableFuncionarios = new JTable(model);

			for (Funcionario funcionario : listaFuncionario) {
				model.addFuncionario(funcionario);
			}
			tblFuncionarios.setModel(jTableFuncionarios.getModel());
			tblFuncionarios.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			tblFuncionarios.getColumnModel().getColumn(0).setPreferredWidth(30);
			tblFuncionarios.getColumnModel().getColumn(1).setPreferredWidth(185);
			tblFuncionarios.getColumnModel().getColumn(2).setPreferredWidth(110);
			tblFuncionarios.getColumnModel().getColumn(3).setPreferredWidth(70);
			tblFuncionarios.getColumnModel().getColumn(4).setPreferredWidth(100);
			tblFuncionarios.getColumnModel().getColumn(5).setPreferredWidth(100);
			tblFuncionarios.getColumnModel().getColumn(6).setPreferredWidth(70);
			tblFuncionarios.getColumnModel().getColumn(7).setPreferredWidth(70);
			tblFuncionarios.getColumnModel().getColumn(8).setPreferredWidth(190);
			tblFuncionarios.getTableHeader().resizeAndRepaint();
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}

	private void initComponents() {
		setResizable(false);
		setBounds(250, 160, 1025, 530);

		//jScrollPane1 = new javax.swing.JScrollPane();
		pnPrincipal = new javax.swing.JPanel();
		sclPanel = new javax.swing.JScrollPane();
		tblFuncionarios = new javax.swing.JTable();
		txtPesquisar = new javax.swing.JTextField();
		btnEditar = new javax.swing.JButton();
		btnCancelar = new javax.swing.JButton();
		lblPesquisar = new javax.swing.JLabel();

		setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

		pnPrincipal.setBackground(new java.awt.Color(255, 255, 255));

		tblFuncionarios.setBorder(new javax.swing.border.MatteBorder(null));

		sclPanel.setViewportView(tblFuncionarios);

		txtPesquisar.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyReleased(java.awt.event.KeyEvent evt) {
				if (txtPesquisar.getText().length() >= 4) {
					txtPesquisarKeyReleased(evt);
				}
			}
		});

		btnEditar.setBackground(new java.awt.Color(255, 255, 255));
		btnEditar.setText("Editar");
		btnEditar.setMaximumSize(new java.awt.Dimension(105, 23));
		btnEditar.setMinimumSize(new java.awt.Dimension(105, 23));
		btnEditar.setPreferredSize(new java.awt.Dimension(105, 23));
		btnEditar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				if (tblFuncionarios.getSelectedRow() != -1) {
					buttonEditarActionPerformed(evt);
				} else {
					getMensagem("Selecione um Funcionário da Lista");
				}
			}
		});

		btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
		btnCancelar.setText("Cancelar");
		btnCancelar.setMaximumSize(new java.awt.Dimension(105, 23));
		btnCancelar.setMinimumSize(new java.awt.Dimension(105, 23));
		btnCancelar.setName(""); // NOI18N
		btnCancelar.setPreferredSize(new java.awt.Dimension(105, 23));
		btnCancelar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				ButtonCancelarActionPerformed(evt);
			}
		});
		ClassLoader urlLoader = ClassLoader.getSystemClassLoader();
		lblPesquisar.setIcon(new ImageIcon(urlLoader.getResource("Icones/magnifier.png"))); // NOI18N

		javax.swing.GroupLayout gl_pnPrincipal = new javax.swing.GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addGap(25)
					.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnPrincipal.createSequentialGroup()
							.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.TRAILING)
								.addComponent(sclPanel, GroupLayout.DEFAULT_SIZE, 945, Short.MAX_VALUE)
								.addGroup(gl_pnPrincipal.createSequentialGroup()
									.addComponent(btnEditar, GroupLayout.PREFERRED_SIZE, 105, GroupLayout.PREFERRED_SIZE)
									.addPreferredGap(ComponentPlacement.RELATED, 735, Short.MAX_VALUE)
									.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 105, GroupLayout.PREFERRED_SIZE)))
							.addGap(22))
						.addGroup(gl_pnPrincipal.createSequentialGroup()
							.addComponent(txtPesquisar, 939, 939, 939)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(lblPesquisar)
							.addGap(24))))
		);
		gl_pnPrincipal.setVerticalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.TRAILING)
						.addComponent(txtPesquisar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblPesquisar))
					.addGap(17)
					.addComponent(sclPanel, GroupLayout.DEFAULT_SIZE, 394, Short.MAX_VALUE)
					.addGap(22)
					.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnEditar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(12))
		);
		pnPrincipal.setLayout(gl_pnPrincipal);

		//jScrollPane1.setViewportView(jPanel1);

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(layout.createSequentialGroup().addComponent(pnPrincipal).addGap(0, 0, 0)));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(layout.createSequentialGroup().addComponent(pnPrincipal).addGap(0, 0, 0)));

	}

	private void buttonEditarActionPerformed(java.awt.event.ActionEvent evt) {
		this.dispose();
		int seleciona = tblFuncionarios.getSelectedRow();
		
		Funcionario funcionarioTemp = ((FuncionarioTableModel) tblFuncionarios.getModel()).getFuncionario(seleciona);
		setFuncionario(funcionarioTemp);
		
		TelaCadastroFuncionario enditarFuncionario;
		enditarFuncionario = null;
		try {
			enditarFuncionario = new TelaCadastroFuncionario();
		} catch (ClassNotFoundException ex) {
			Logger.getLogger(TelaPesquisarFuncionario.class.getName()).log(Level.SEVERE, null, ex);
		}
		enditarFuncionario.setVisible(true);
		enditarFuncionario.editarFuncionario(getFuncionario());
	}

	private void ButtonCancelarActionPerformed(java.awt.event.ActionEvent evt) {
		this.dispose();
	}

	private void txtPesquisarKeyReleased(java.awt.event.KeyEvent evt) {
		pesquisarFuncionarios();
	}

	public Funcionario getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(Funcionario funcionario) {
		this.funcionario = funcionario;
	}
	
	private void getMensagem(String mensagem) {
		JOptionPane oPane = new JOptionPane(mensagem);
		
		JDialog dialog = oPane.createDialog(oPane, mensagem);
		dialog.setModal(true);
		dialog.setVisible(true);
	}
	
//	public static void main(String args[]) {
//		try {
//			for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//				if ("Nimbus".equals(info.getName())) {
//					javax.swing.UIManager.setLookAndFeel(info.getClassName());
//					break;
//				}
//			}
//		} catch (ClassNotFoundException ex) {
//			java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//		} catch (InstantiationException ex) {
//			java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//		} catch (IllegalAccessException ex) {
//			java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//		} catch (javax.swing.UnsupportedLookAndFeelException ex) {
//			java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//		}
//
//		java.awt.EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					new TelaPesquisarFuncionario().setVisible(true);
//				} catch (ClassNotFoundException ex) {
//					Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, null, ex);
//				}
//			}
//		});
//	}
}
