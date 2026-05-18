package br.com.frutarivideira.view.telacadastro;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;

import br.com.frutarivideira.controller.ProdutoController;
import br.com.frutarivideira.controller.UnidadeMedidaController;
import br.com.frutarivideira.model.Produto;
import br.com.frutarivideira.model.UnidadeMedida;
import br.com.frutarivideira.util.UnidadeMedidaCellRenderer;
import br.com.frutarivideira.view.tablemodel.UnidadeMedidaComboModel;

/**
 *
 * @author nadia
 */
public class TelaCadastroProduto extends javax.swing.JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JPanel panelPrincipal;
	private JPanel panel;
	
	private ProdutoController prodController;
	private UnidadeMedida unidadeMedida;
	private Produto produto;
	
	private JLabel lblDescricao;
	private JLabel jLabel6_1;
	private JLabel lblPrecoCompra;
	private JLabel lblPrecoVenda;
	private JLabel lblQuantidade;
	private JLabel lblMarca;
	private JLabel lblUnidadeMedida;
	
	private JLabel lblCadastrarProduto;
	
	private JTextField txtDescricao;
	private JTextField txtCodigoBarras;
	private JTextField txtPrecoCompra;
	private JTextField txtPrecoVenda;
	private JTextField txtQuantidade;
	private JTextField txtMarca;
	
	private JButton btnCadastrar;
	private JButton btnLimpar;
	private JButton btnCancelar;
	
	private JComboBox<Object> cbUnidadeMedida;

	public TelaCadastroProduto() throws ClassNotFoundException {
		setResizable(false);
		initComponents();
	}

	private void initComponents() {
		setResizable(false);
		setBounds(250, 160, 680, 341);		
		panelPrincipal = new JPanel();
		panel = new JPanel();
        prodController = new ProdutoController();
        unidadeMedida = new UnidadeMedida();
        produto = new Produto();
		
        lblCadastrarProduto = new JLabel();
		lblDescricao = new JLabel("Descrição");
		jLabel6_1 = new JLabel();
		lblPrecoCompra = new JLabel("Preço Compra");
		lblPrecoVenda = new JLabel("Preço Venda");
		lblQuantidade = new JLabel("Quantidade");		
		lblMarca = new JLabel("Marca");
		lblUnidadeMedida = new JLabel("Unidade Medida");
		
		txtDescricao = new JTextField();
		txtCodigoBarras = new JTextField();
		txtPrecoCompra = new JTextField();
		txtPrecoVenda = new JTextField();
		txtQuantidade = new JTextField();
		txtMarca = new JTextField();
		
		btnCadastrar = new JButton();
		btnLimpar = new JButton();
		btnCancelar = new JButton();
		
		cbUnidadeMedida = new JComboBox<Object>();
		
		jLabel6_1.setText("Código de Barras");
		
		txtPrecoCompra.setColumns(10);
		txtDescricao.setColumns(10);
		txtCodigoBarras.setColumns(10);
		txtPrecoVenda.setColumns(10);
		txtQuantidade.setColumns(10);
		txtMarca.setColumns(10);
		
		UnidadeMedidaController cController = new UnidadeMedidaController();

		List<UnidadeMedida> listUnidadeMedida = null;
		try {
			listUnidadeMedida = cController.listar();
		} catch (SQLException e1) {
			System.out.println(e1.getCause());
			System.out.println(e1.getMessage());
			e1.printStackTrace();
		}
		UnidadeMedidaComboModel modelUnidadeMedida = new UnidadeMedidaComboModel(listUnidadeMedida);

		cbUnidadeMedida.setModel(modelUnidadeMedida);
		cbUnidadeMedida.setRenderer(new UnidadeMedidaCellRenderer());		
		
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarProdutos();
			}
		});
		btnCadastrar.setText("Cadastrar");
		btnCadastrar.setBackground(Color.WHITE);
		
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampos();
			}
		});
		btnLimpar.setText("Limpar");
		
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnCancelarActionPerformed(e);
			}
		});
		btnCancelar.setText("Cancelar");
		btnCancelar.setBackground(Color.WHITE);
		
		
		GroupLayout gl_panelPrincipal = new GroupLayout(panelPrincipal);
		gl_panelPrincipal.setHorizontalGroup(
			gl_panelPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelPrincipal.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_panelPrincipal.createSequentialGroup()
							.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.LEADING)
								.addComponent(txtDescricao, GroupLayout.PREFERRED_SIZE, 304, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblDescricao)
								.addComponent(lblPrecoCompra))
							.addGap(26)
							.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.LEADING)
								.addComponent(lblPrecoVenda, GroupLayout.PREFERRED_SIZE, 67, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtCodigoBarras, GroupLayout.PREFERRED_SIZE, 304, GroupLayout.PREFERRED_SIZE)
								.addComponent(jLabel6_1, GroupLayout.PREFERRED_SIZE, 131, GroupLayout.PREFERRED_SIZE)))
						.addGroup(gl_panelPrincipal.createSequentialGroup()
							.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.LEADING)
								.addComponent(txtPrecoCompra, GroupLayout.PREFERRED_SIZE, 304, GroupLayout.PREFERRED_SIZE)
								.addGroup(gl_panelPrincipal.createSequentialGroup()
									.addComponent(lblQuantidade, GroupLayout.PREFERRED_SIZE, 67, GroupLayout.PREFERRED_SIZE)
									.addGap(105)
									.addComponent(lblUnidadeMedida)))
							.addPreferredGap(ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
							.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.LEADING)
								.addComponent(lblMarca, GroupLayout.PREFERRED_SIZE, 67, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtPrecoVenda, GroupLayout.PREFERRED_SIZE, 304, GroupLayout.PREFERRED_SIZE)))
						.addGroup(gl_panelPrincipal.createSequentialGroup()
							.addComponent(txtQuantidade, GroupLayout.DEFAULT_SIZE, 154, Short.MAX_VALUE)
							.addGap(18)
							.addComponent(cbUnidadeMedida, GroupLayout.PREFERRED_SIZE, 132, GroupLayout.PREFERRED_SIZE)
							.addGap(26)
							.addComponent(txtMarca, GroupLayout.PREFERRED_SIZE, 304, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_panelPrincipal.createSequentialGroup()
							.addComponent(btnCancelar)
							.addGap(176)
							.addComponent(btnLimpar, GroupLayout.PREFERRED_SIZE, 136, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED, 105, Short.MAX_VALUE)
							.addComponent(btnCadastrar, GroupLayout.PREFERRED_SIZE, 142, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap())
		);
		gl_panelPrincipal.setVerticalGroup(
			gl_panelPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelPrincipal.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblDescricao)
						.addComponent(jLabel6_1))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(txtDescricao, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtCodigoBarras, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblPrecoCompra)
						.addComponent(lblPrecoVenda))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(txtPrecoCompra, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtPrecoVenda, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblQuantidade)
						.addComponent(lblMarca)
						.addComponent(lblUnidadeMedida))
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(txtQuantidade, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtMarca, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(cbUnidadeMedida, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
					.addGroup(gl_panelPrincipal.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnCadastrar)
						.addComponent(btnLimpar)
						.addComponent(btnCancelar))
					.addGap(21))
		);
		panelPrincipal.setLayout(gl_panelPrincipal);
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
						.addComponent(panel, GroupLayout.DEFAULT_SIZE, 654, Short.MAX_VALUE)
						.addComponent(panelPrincipal, GroupLayout.DEFAULT_SIZE, 654, Short.MAX_VALUE))
					.addContainerGap())
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addComponent(panel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addPreferredGap(ComponentPlacement.UNRELATED)
					.addComponent(panelPrincipal, GroupLayout.PREFERRED_SIZE, 233, GroupLayout.PREFERRED_SIZE)
					.addGap(15))
		);
		lblCadastrarProduto.setText("Cadastrar Produto");
		lblCadastrarProduto.setHorizontalAlignment(SwingConstants.CENTER);
		lblCadastrarProduto.setForeground(Color.BLACK);
		lblCadastrarProduto.setFont(new Font("Arial Black", Font.PLAIN, 30));
		panel.add(lblCadastrarProduto);
		getContentPane().setLayout(groupLayout);
	}
	
	public void cadastrarProdutos() {
		try {
            UnidadeMedida unidadeMedidaTemp = (UnidadeMedida) cbUnidadeMedida.getSelectedItem();
            unidadeMedida.setId(unidadeMedidaTemp.getId());
            unidadeMedida.setDescricao(unidadeMedidaTemp.getDescricao());
            
            produto.setDescricao(txtDescricao.getText());
            produto.setCodigobarras(txtCodigoBarras.getText());
            produto.setPrecoCompra(new BigDecimal(txtPrecoCompra.getText()));
            produto.setPrecoVenda(new BigDecimal(txtPrecoVenda.getText()));
            produto.setQuantidade(new BigDecimal(txtQuantidade.getText()));
            produto.setMarca(txtMarca.getText());
            produto.setUnidadeMedida(unidadeMedida);
            
			prodController.salvar(produto);
			limparCampos();
			JOptionPane.showMessageDialog(null, "Cadastrado com sucesso!", "Cadastrado com sucesso", JOptionPane.INFORMATION_MESSAGE);
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}

	public void editarProduto(Produto pProduto) {
		this.produto = pProduto;
		
		getProduto().setId(pProduto.getId());
		txtDescricao.setText(pProduto.getDescricao());
		txtCodigoBarras.setText(pProduto.getCodigobarras());
		txtPrecoCompra.setText(String.valueOf(pProduto.getPrecoCompra()));
		txtPrecoVenda.setText(String.valueOf(pProduto.getPrecoVenda()));
		txtQuantidade.setText(String.valueOf(pProduto.getQuantidade()));
		txtMarca.setText(pProduto.getMarca());
	}

	public void editarUsuarios() {
		try {
            UnidadeMedida unidadeMedidaTemp = (UnidadeMedida) cbUnidadeMedida.getSelectedItem();
            unidadeMedida.setId(unidadeMedidaTemp.getId());
            unidadeMedida.setDescricao(unidadeMedidaTemp.getDescricao());
            
            produto.setDescricao(txtDescricao.getText());
            produto.setCodigobarras(txtCodigoBarras.getText());
            produto.setPrecoCompra(new BigDecimal(txtPrecoCompra.getText()));
            produto.setPrecoVenda(new BigDecimal(txtPrecoVenda.getText()));
            produto.setQuantidade(new BigDecimal(txtQuantidade.getText()));
            produto.setMarca(txtMarca.getText());
            produto.setUnidadeMedida(unidadeMedida);
            
			prodController.salvar(produto);

			JOptionPane.showMessageDialog(null, "Cadastro Atualizado com sucesso!");
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}
	
	public void deletar() {
		try {
			ProdutoController prodController = new ProdutoController();
			Produto produto = new Produto();
			//produto.setId(Integer.parseInt(txtCodigo.getText()));
			Produto produtoTemp = prodController.alterar(produto);
			System.out.println(produtoTemp.getDescricao());
		} catch (Exception error) {
			JOptionPane.showMessageDialog(null, error);
		}
	}

	public void limparCampos() {
		produto = new Produto();
		txtDescricao.setText("");
		txtCodigoBarras.setText("");
		txtPrecoCompra.setText("");
		txtPrecoVenda.setText("");
		txtQuantidade.setText("");
		txtMarca.setText("");
	}
	
	private void btnCancelarActionPerformed(ActionEvent e) {
		this.dispose();
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}
}
