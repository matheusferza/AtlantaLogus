package br.com.frutarivideira.view.relatorio;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

import br.com.frutarivideira.controller.ProdutoController;
import br.com.frutarivideira.model.Produto;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.view.tablemodel.ProdutoTableModel;

/**
 *
 * @author user
 */
public class TelaControleEstoque extends javax.swing.JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private javax.swing.JButton btnCancelar;
	private javax.swing.JButton btnEntrada;
	private javax.swing.JLabel lblPesquisa;
	private javax.swing.JPanel pnPrincipal;
	private javax.swing.JScrollPane sclTabelaProdutos;
	private javax.swing.JTable tblProdutos;
	private javax.swing.JTextField txtPesquisar;
	private JPanel pnTitulo;
	private JLabel lblControleDeEstoque;
	private JPanel pnListaEstoque;
	private JPanel pnPesquisa;
	private JPanel pnProdutoEstoque;
	private JLabel lblNomeCompleto;
	private JTextField txtCodigo;
	private JLabel lblDataNascimento;
	private JTextField txtDescricao;
	private JLabel lblCPF;
	private JTextField txtPrecoCompra;
	private JTextField txtEstoqueAtual;
	private JLabel lblQuantidadeEntrada;
	private JLabel lblRG;
	private JPanel pnBotoes;
	private JTextField txtPrecoVenda;
	private JTextField txtQuantidadeEntrada;

	private List<Produto> listaProduto;

	public TelaControleEstoque() throws ClassNotFoundException {
		setTitle(AppInfo.APP_NAME + " - Controle de Estoque");
		initComponents();
		listarProdutos();
	}

	public void visualizarListarProdutos(List<Produto> listaUsuario) throws ClassNotFoundException {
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

	public void listarProdutos() throws ClassNotFoundException {
		try {
			ProdutoController prodController = new ProdutoController();

			listaProduto = prodController.listar();

			ProdutoTableModel model = new ProdutoTableModel();
			JTable jTableUsuarios = new JTable(model);

			for (Produto produto : listaProduto) {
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

	public void deletar() throws ClassNotFoundException {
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

				Produto prodTemp = prodController.alterar(produto);
				System.out.println(prodTemp.getDescricao());
				listarProdutos();
			} catch (Exception error) {
				JOptionPane.showMessageDialog(null, error);
			}
			break;
		}
	}

	private void initComponents() {
		setResizable(false);
		setBounds(200, 0, 1026, 725);

		pnPrincipal = new javax.swing.JPanel();

		setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

		pnPrincipal.setBackground(new java.awt.Color(255, 255, 255));

		pnTitulo = new JPanel();

		lblControleDeEstoque = new JLabel();
		lblControleDeEstoque.setText("Controle de Estoque de Produto");
		lblControleDeEstoque.setHorizontalAlignment(SwingConstants.CENTER);
		lblControleDeEstoque.setForeground(Color.BLACK);
		lblControleDeEstoque.setFont(new Font("Arial Black", Font.PLAIN, 30));

		pnListaEstoque = new JPanel();

		pnPesquisa = new JPanel();

		pnProdutoEstoque = new JPanel();
		pnProdutoEstoque.setBorder(new TitledBorder(
				new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(128, 128, 128)),
				"Entrada no Estoque", TitledBorder.CENTER, TitledBorder.ABOVE_TOP, null, new Color(0, 0, 0)));

		lblNomeCompleto = new JLabel();
		lblNomeCompleto.setText("Código");
		lblNomeCompleto.setFont(new Font("Arial", Font.PLAIN, 12));

		txtCodigo = new JTextField();
		txtCodigo.setEnabled(false);

		lblDataNascimento = new JLabel();
		lblDataNascimento.setText("Descrição");
		lblDataNascimento.setFont(new Font("Arial", Font.PLAIN, 12));

		txtDescricao = new JTextField();
		txtDescricao.setEnabled(false);

		lblCPF = new JLabel();
		lblCPF.setText("Preço Compra");
		lblCPF.setFont(new Font("Arial", Font.PLAIN, 12));

		txtPrecoCompra = new JTextField();

		txtEstoqueAtual = new JTextField();
		txtEstoqueAtual.setEnabled(false);

		lblQuantidadeEntrada = new JLabel();
		lblQuantidadeEntrada.setText("Quantidade Entrada");
		lblQuantidadeEntrada.setFont(new Font("Arial", Font.PLAIN, 12));

		lblRG = new JLabel();
		lblRG.setText("Estoque Atual");
		lblRG.setFont(new Font("Arial", Font.PLAIN, 12));

		JLabel lblPreoVenda = new JLabel();
		lblPreoVenda.setText("Preço Venda");
		lblPreoVenda.setFont(new Font("Arial", Font.PLAIN, 12));

		txtPrecoVenda = new JTextField();

		txtQuantidadeEntrada = new JTextField();

		JButton btnNewButton = new JButton("Add Estoque");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				entradaEstoque();
			}
		});
		GroupLayout gl_pnProdutoEstoque = new GroupLayout(pnProdutoEstoque);
		gl_pnProdutoEstoque.setHorizontalGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnProdutoEstoque.createSequentialGroup().addContainerGap().addGroup(gl_pnProdutoEstoque
						.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnProdutoEstoque.createSequentialGroup()
								.addGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING)
										.addComponent(lblNomeCompleto, GroupLayout.PREFERRED_SIZE, 99,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtCodigo, GroupLayout.PREFERRED_SIZE, 91,
												GroupLayout.PREFERRED_SIZE))
								.addGap(18)
								.addGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING)
										.addComponent(lblDataNascimento, GroupLayout.PREFERRED_SIZE, 106,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtDescricao, GroupLayout.PREFERRED_SIZE, 451,
												GroupLayout.PREFERRED_SIZE))
								.addPreferredGap(ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
								.addGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING)
										.addComponent(lblCPF, GroupLayout.PREFERRED_SIZE, 103,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtPrecoCompra, GroupLayout.PREFERRED_SIZE, 138,
												GroupLayout.PREFERRED_SIZE))
								.addGap(33)
								.addGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING, false)
										.addComponent(lblPreoVenda, GroupLayout.PREFERRED_SIZE, 103,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtPrecoVenda, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 138,
												Short.MAX_VALUE)
										.addComponent(btnNewButton, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE,
												GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
								.addGap(35))
						.addGroup(gl_pnProdutoEstoque.createSequentialGroup()
								.addGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING)
										.addComponent(lblRG, GroupLayout.PREFERRED_SIZE, 108,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtEstoqueAtual, GroupLayout.PREFERRED_SIZE, 88,
												GroupLayout.PREFERRED_SIZE))
								.addPreferredGap(ComponentPlacement.UNRELATED)
								.addGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING, false)
										.addComponent(txtQuantidadeEntrada).addComponent(lblQuantidadeEntrada,
												GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
								.addContainerGap(730, Short.MAX_VALUE)))));
		gl_pnProdutoEstoque.setVerticalGroup(
				gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING).addGroup(gl_pnProdutoEstoque
						.createSequentialGroup().addContainerGap().addGroup(
								gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_pnProdutoEstoque.createSequentialGroup().addComponent(lblCPF)
												.addPreferredGap(ComponentPlacement.RELATED)
												.addComponent(txtPrecoCompra, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
										.addGroup(gl_pnProdutoEstoque
												.createSequentialGroup().addGroup(gl_pnProdutoEstoque
														.createParallelGroup(Alignment.LEADING)
														.addGroup(gl_pnProdutoEstoque.createSequentialGroup()
																.addComponent(lblNomeCompleto).addPreferredGap(
																		ComponentPlacement.RELATED)
																.addComponent(
																		txtCodigo, GroupLayout.PREFERRED_SIZE,
																		GroupLayout.DEFAULT_SIZE,
																		GroupLayout.PREFERRED_SIZE))
														.addGroup(gl_pnProdutoEstoque.createSequentialGroup()
																.addComponent(lblDataNascimento)
																.addPreferredGap(ComponentPlacement.RELATED)
																.addComponent(txtDescricao, GroupLayout.PREFERRED_SIZE,
																		GroupLayout.DEFAULT_SIZE,
																		GroupLayout.PREFERRED_SIZE)))
												.addPreferredGap(ComponentPlacement.UNRELATED)
												.addGroup(gl_pnProdutoEstoque.createParallelGroup(Alignment.LEADING)
														.addGroup(gl_pnProdutoEstoque.createSequentialGroup()
																.addComponent(lblQuantidadeEntrada)
																.addPreferredGap(ComponentPlacement.RELATED)
																.addGroup(gl_pnProdutoEstoque
																		.createParallelGroup(Alignment.BASELINE)
																		.addComponent(txtQuantidadeEntrada,
																				GroupLayout.PREFERRED_SIZE,
																				GroupLayout.DEFAULT_SIZE,
																				GroupLayout.PREFERRED_SIZE)
																		.addComponent(btnNewButton)))
														.addGroup(gl_pnProdutoEstoque
																.createSequentialGroup().addComponent(lblRG)
																.addPreferredGap(ComponentPlacement.RELATED)
																.addComponent(txtEstoqueAtual,
																		GroupLayout.PREFERRED_SIZE,
																		GroupLayout.DEFAULT_SIZE,
																		GroupLayout.PREFERRED_SIZE))))
										.addGroup(gl_pnProdutoEstoque.createSequentialGroup().addComponent(lblPreoVenda)
												.addGap(6).addComponent(txtPrecoVenda, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
						.addContainerGap(16, Short.MAX_VALUE)));
		gl_pnProdutoEstoque.setHonorsVisibility(false);
		pnProdutoEstoque.setLayout(gl_pnProdutoEstoque);

		pnBotoes = new JPanel();

		javax.swing.GroupLayout gl_pnPrincipal = new javax.swing.GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(gl_pnPrincipal.createParallelGroup(Alignment.LEADING).addGroup(
				Alignment.TRAILING,
				gl_pnPrincipal.createSequentialGroup().addContainerGap().addGroup(gl_pnPrincipal
						.createParallelGroup(Alignment.TRAILING)
						.addComponent(pnListaEstoque, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 980, Short.MAX_VALUE)
						.addComponent(pnBotoes, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 980, Short.MAX_VALUE)
						.addComponent(pnTitulo, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 980, Short.MAX_VALUE)
						.addComponent(pnProdutoEstoque, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 980,
								Short.MAX_VALUE)
						.addComponent(pnPesquisa, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 980, Short.MAX_VALUE))
						.addContainerGap()));
		gl_pnPrincipal.setVerticalGroup(gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup().addGap(10)
						.addComponent(pnTitulo, GroupLayout.PREFERRED_SIZE, 42, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(pnPesquisa, GroupLayout.PREFERRED_SIZE, 34, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(pnProdutoEstoque, GroupLayout.PREFERRED_SIZE, 145, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(pnListaEstoque, GroupLayout.DEFAULT_SIZE, 368, Short.MAX_VALUE)
						.addPreferredGap(ComponentPlacement.UNRELATED)
						.addComponent(pnBotoes, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
						.addContainerGap()));
		GroupLayout gl_pnTitulo = new GroupLayout(pnTitulo);
		gl_pnTitulo.setHorizontalGroup(
				gl_pnTitulo.createParallelGroup(Alignment.LEADING).addGroup(gl_pnTitulo.createSequentialGroup()
						.addGap(224).addComponent(lblControleDeEstoque).addContainerGap(245, Short.MAX_VALUE)));
		gl_pnTitulo.setVerticalGroup(gl_pnTitulo.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnTitulo.createSequentialGroup().addGap(5)
						.addComponent(lblControleDeEstoque, GroupLayout.PREFERRED_SIZE, 32, Short.MAX_VALUE)
						.addContainerGap()));
		pnTitulo.setLayout(gl_pnTitulo);
		btnCancelar = new javax.swing.JButton();

		btnCancelar.setText("Cancelar");
		btnCancelar.setMaximumSize(new java.awt.Dimension(105, 23));
		btnCancelar.setMinimumSize(new java.awt.Dimension(105, 23));
		btnCancelar.setPreferredSize(new java.awt.Dimension(105, 23));
		btnCancelar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				ButtonCancelarActionPerformed(evt);
			}
		});
		btnEntrada = new javax.swing.JButton();

		btnEntrada.setText("Selecionar Produto");
		btnEntrada.setMaximumSize(new java.awt.Dimension(105, 23));
		btnEntrada.setMinimumSize(new java.awt.Dimension(105, 23));
		btnEntrada.setPreferredSize(new java.awt.Dimension(105, 23));
		btnEntrada.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				ButtonEditarActionPerformed(evt);
			}
		});
		GroupLayout gl_pnBotoes = new GroupLayout(pnBotoes);
		gl_pnBotoes.setHorizontalGroup(gl_pnBotoes.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnBotoes.createSequentialGroup().addContainerGap()
						.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
								GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED, 720, Short.MAX_VALUE)
						.addComponent(btnEntrada, GroupLayout.PREFERRED_SIZE, 135, GroupLayout.PREFERRED_SIZE)
						.addContainerGap()));
		gl_pnBotoes.setVerticalGroup(gl_pnBotoes.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnBotoes.createSequentialGroup().addContainerGap()
						.addGroup(gl_pnBotoes.createParallelGroup(Alignment.BASELINE)
								.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE)
								.addComponent(btnEntrada, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE))
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		pnBotoes.setLayout(gl_pnBotoes);
		txtPesquisar = new javax.swing.JTextField();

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
		lblPesquisa = new javax.swing.JLabel();
		ClassLoader urlLoader = ClassLoader.getSystemClassLoader();
		lblPesquisa.setIcon(new ImageIcon(urlLoader.getResource("Icones/magnifier.png")));
		GroupLayout gl_pnPesquisa = new GroupLayout(pnPesquisa);
		gl_pnPesquisa.setHorizontalGroup(gl_pnPesquisa.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPesquisa.createSequentialGroup().addGap(4)
						.addComponent(txtPesquisar, GroupLayout.PREFERRED_SIZE, 928, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.UNRELATED).addComponent(lblPesquisa)
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		gl_pnPesquisa
				.setVerticalGroup(gl_pnPesquisa.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnPesquisa.createSequentialGroup()
								.addGroup(gl_pnPesquisa.createParallelGroup(Alignment.LEADING)
										.addComponent(lblPesquisa, GroupLayout.PREFERRED_SIZE, 20,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtPesquisar))
								.addContainerGap()));
		pnPesquisa.setLayout(gl_pnPesquisa);
		sclTabelaProdutos = new javax.swing.JScrollPane();
		tblProdutos = new javax.swing.JTable();

		tblProdutos.setBorder(new javax.swing.border.MatteBorder(null));
		tblProdutos
				.setModel(new javax.swing.table.DefaultTableModel(new Object[][] { { null, null, null, null, null } },
						new String[] { "Título 1", "Título 2", "Título 3", "Título 4", "Título 5" }));
		sclTabelaProdutos.setViewportView(tblProdutos);
		GroupLayout gl_pnListaEstoque = new GroupLayout(pnListaEstoque);
		gl_pnListaEstoque.setHorizontalGroup(gl_pnListaEstoque.createParallelGroup(Alignment.LEADING)
				.addComponent(sclTabelaProdutos, GroupLayout.DEFAULT_SIZE, 984, Short.MAX_VALUE));
		gl_pnListaEstoque.setVerticalGroup(gl_pnListaEstoque.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnListaEstoque.createSequentialGroup()
						.addComponent(sclTabelaProdutos, GroupLayout.DEFAULT_SIZE, 389, Short.MAX_VALUE)
						.addContainerGap()));
		pnListaEstoque.setLayout(gl_pnListaEstoque);
		pnPrincipal.setLayout(gl_pnPrincipal);

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		layout.setHorizontalGroup(layout.createParallelGroup(Alignment.TRAILING).addGroup(Alignment.LEADING,
				layout.createSequentialGroup().addContainerGap()
						.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 999, Short.MAX_VALUE).addContainerGap()));
		layout.setVerticalGroup(layout.createParallelGroup(Alignment.TRAILING).addGroup(Alignment.LEADING,
				layout.createSequentialGroup().addContainerGap()
						.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 672, Short.MAX_VALUE).addContainerGap()));
		getContentPane().setLayout(layout);
	}

	protected void entradaEstoque() {
		ProdutoController produtoController = new ProdutoController();

		Produto produto = null;
		for (Produto produtoTemp : listaProduto) {
			if (produtoTemp.getId() == Integer.parseInt(txtCodigo.getText())) {
				produto = produtoTemp;
			}
		}
		produto.setQuantidade(new BigDecimal(txtEstoqueAtual.getText()).add(new BigDecimal(txtQuantidadeEntrada.getText())));
		try {
			produtoController.salvar(produto);
			listarProdutos();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	private void txtPesquisarActionPerformed(java.awt.event.ActionEvent evt) {
		pesquisarProdutos();
	}

	private void ButtonCancelarActionPerformed(java.awt.event.ActionEvent evt) {
		setVisible(false);
	}

	private void txtPesquisarKeyReleased(java.awt.event.KeyEvent evt) {
		pesquisarProdutos();
	}

	private void ButtonEditarActionPerformed(java.awt.event.ActionEvent evt) {
		int seleciona = tblProdutos.getSelectedRow();
		String codigo = tblProdutos.getModel().getValueAt(seleciona, 0).toString();
		String descricao = tblProdutos.getModel().getValueAt(seleciona, 1).toString();
		String preco = tblProdutos.getModel().getValueAt(seleciona, 2).toString();
		String quantidade = tblProdutos.getModel().getValueAt(seleciona, 3).toString();

		txtCodigo.setText(codigo);
		txtDescricao.setText(descricao);
		txtPrecoCompra.setText(preco);
		txtPrecoVenda.setText(preco);
		txtEstoqueAtual.setText(quantidade);
	}
}
