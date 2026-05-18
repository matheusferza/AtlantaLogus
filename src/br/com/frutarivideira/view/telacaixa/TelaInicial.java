package br.com.frutarivideira.view.telacaixa;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import br.com.frutarivideira.controller.CaixaController;
import br.com.frutarivideira.controller.DescricaoCaixaController;
import br.com.frutarivideira.controller.ProdutoController;
import br.com.frutarivideira.controller.StatusController;
import br.com.frutarivideira.controller.VendaController;
import br.com.frutarivideira.model.Caixa;
import br.com.frutarivideira.model.DescricaoCaixa;
import br.com.frutarivideira.model.FormaPagamento;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.model.ItemVenda;
import br.com.frutarivideira.model.Produto;
import br.com.frutarivideira.model.Status;
import br.com.frutarivideira.model.Venda;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.util.UITheme;
import br.com.frutarivideira.view.relatorio.TelaPesquisarProduto;
import br.com.frutarivideira.view.tablemodel.ItemVendaManager;
import br.com.frutarivideira.view.tablemodel.ItemVendaTableModel;
import br.com.frutarivideira.viewHelper.ItemVendaViewHelper;

/**
 *
 * @author user
 */
public class TelaInicial extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static JTable tblItemVenda;
	private JLabel lblLogo;
	private JLabel lblNomeProduto;
	private JLabel lblValorUnitario;
	private JLabel lblTitulo;
	private JLabel lblValorTotal;
	private JLabel lblListaProdutos;
	private JLabel lblItemVenda;
	private JLabel lblAtendente;
	private JPanel pnRodaPe;
	private JPanel pnLogo;
	private JPanel pnItemProduto;
	private JPanel pnTitulo;
	private JPanel pnTituloListaItensVenda;
	private JPanel pnListaItensVendaInterno;
	private JPanel pnListaItensVendaRodaPe;
	private JPanel pnListaItensVenda;
	private JPanel pnRegistroProduto;
	private JScrollPane sclItemVenda;
	private java.awt.Label lblCodigoBarras;
	private java.awt.Label lblF2EncerrarVenda;
	private java.awt.Label lblF1Pesquisa;
	private JTextField txtCodigoBarras;
	private java.awt.Label lblF3FecharCaixa;
	private JLabel txtAtendente;
	private static JLabel txtNomeProduto;
	private static JLabel txtPrecoUnitario;
	private static JLabel txtValorTotal;
	private JTextField txtQtdeProduto;
	private JLabel lblTotalItem;
	private static JLabel txtPreco_Total_Item;
	private JLabel lblQuantidade;
	
	static int i;
	static BigDecimal soma;
	static int linha_preco_unitario;
	static int linha_preco;
	static int linha_quantidade;
	static int linha_descricao;
	static int linha_codbarras = 1;
	static BigDecimal ptTotal;
	static int atualizou = 0;
	static int tamanho = 0;
	static int apertouformadepagamento = 0;
	public static JTextField teste; // novo
	static boolean vender = true;
	static DefaultTableModel tabelaModelo;
	private Funcionario operadorCaixa;
	public static List<ItemVenda> listaItemVenda = new ArrayList<ItemVenda>();
	private Venda venda;
	private Caixa caixa;
	private DescricaoCaixa descricaoCaixa;

	private ClassLoader urlLoader = ClassLoader.getSystemClassLoader();

	private ItemVenda itemVenda;
	private ItemVendaTableModel model;

	private ItemVendaManager manager;

	private ItemVendaViewHelper vendaTemp;

	public TelaInicial() {
		setResizable(false);
		initComponents();
		txtCodigoBarras.grabFocus();
		aberturaCaixa();
	}

	public TelaInicial(Funcionario pFuncionario, String troco) {		
		initComponents();
		getCaixa().setTroco(new BigDecimal(troco));
		txtCodigoBarras.grabFocus();
		txtAtendente.setText(pFuncionario.getUsuario().getUsuario());
		this.operadorCaixa = pFuncionario;
		aberturaCaixa();
	}

	private void aberturaCaixa() {
		CaixaController caixaController = new CaixaController();
		DescricaoCaixaController descricaoCaixaController = new DescricaoCaixaController();
		StatusController statusController = new StatusController();
		
		Caixa caixaTemp = null;
		try {			
			caixaTemp = caixaController.getCaixaByFuncionario(getOperadorCaixa());
		} catch (Exception e) {
			System.out.println(e.getCause());
			System.out.println(e.getMessage());
			e.printStackTrace();
		}

		if (caixaTemp == null || caixaTemp.getStatus().getId() == 2) {
			caixa.setDataHoraAbertura(new Date());
			caixa.setDataHoraFechamento(null);;
			
			descricaoCaixa = new DescricaoCaixa();
			descricaoCaixa.setId(1);
			try {
				descricaoCaixa = descricaoCaixaController.consultar(descricaoCaixa);
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			caixa.setDescricao(descricaoCaixa);
			
			Status status = new Status();
			status.setId(1);
			try {
				status = statusController.consultar(status);
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			caixa.setStatus(status);
			caixa.setFuncionario(operadorCaixa);
			try {
				caixa = caixaController.salvar(caixa);
			} catch (SQLException e) {
				System.out.println(e.getCause());
				System.out.println(e.getMessage());
				e.printStackTrace();
			}
		} else {
			setCaixa(caixaTemp);
		}
	}
	
	private void fechamentoCaixa() {
		Caixa caixaTemp = getCaixa();
		TelaFechamentoCaixa telaFechamentoCaixa = new TelaFechamentoCaixa();
		telaFechamentoCaixa.fechamentoCaixa(this, caixaTemp);
	}

	public void recebeDados(Funcionario funcTemp) {
		txtAtendente.setText(funcTemp.getUsuario().getUsuario());
		this.operadorCaixa = funcTemp;
	}

	public BigDecimal totalCompra() {
		return ptTotal;
	}

	public void atualizaCaixa(FormaPagamento pFormaPagamento) {
		VendaController vendaController = new VendaController();
		Venda vendaTemp = this.getVenda();
		
		vendaTemp.setCodigoNotaFiscal(0);
		vendaTemp.setDataVenda(new Date());
		vendaTemp.setCaixa(caixa);
		vendaTemp.setFormaPagamento(pFormaPagamento);
		try {
			ProdutoController produtoController = new ProdutoController();
			Produto produto = null;	
			vendaController.salvar(vendaTemp);
			
			for (ItemVenda itemVenda : vendaTemp.getItemVenda()) {
				produto = itemVenda.getProduto();
				produto.setQuantidade(produto.subtrairBigDecimal(produto.getQuantidade(), itemVenda.getQuantidade()));
				produtoController.salvar(produto);
			}
			if (getCaixa().getVenda() == null) {
				getCaixa().setVenda(new ArrayList<Venda>());
			}
			getCaixa().getVenda().add(vendaTemp);
		} catch (SQLException e) {
			System.out.println(e.getCause());
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		limparDados();
	}

	private void initComponents() {
		UITheme.install();
		caixa = new Caixa();
		venda = new Venda();
		manager = new ItemVendaManager();
		linha_codbarras = 1;
		
		URL caminhoImagem = this.getClass().getClassLoader().getResource(AppInfo.WINDOW_ICON);
	    Image iconeTitulo = Toolkit.getDefaultToolkit().getImage(caminhoImagem);
	    setIconImage(iconeTitulo);
		
		pnTituloListaItensVenda = new JPanel();
		lblListaProdutos = new JLabel();
		lblAtendente = new JLabel();
		txtAtendente = new JLabel();
		pnRegistroProduto = new JPanel();
		lblCodigoBarras = new java.awt.Label();
		txtCodigoBarras = new JTextField();
		pnLogo = new JPanel();
		lblLogo = new JLabel();
		pnItemProduto = new JPanel();
		txtPrecoUnitario = new JLabel();
		txtNomeProduto = new JLabel();
		lblNomeProduto = new JLabel();
		lblValorUnitario = new JLabel();
		pnListaItensVenda = new JPanel();
		lblItemVenda = new JLabel();
		sclItemVenda = new JScrollPane();
		tblItemVenda = new JTable();
		pnListaItensVendaInterno = new JPanel();
		pnListaItensVendaRodaPe = new JPanel();
		lblValorTotal = new JLabel();
		txtValorTotal = new JLabel();
		pnRodaPe = new JPanel();
		lblF2EncerrarVenda = new java.awt.Label();
		lblF1Pesquisa = new java.awt.Label();
		lblF3FecharCaixa = new java.awt.Label();
		pnTitulo = new JPanel();
		lblTitulo = new JLabel();
		
		txtQtdeProduto = new JTextField();
		lblQuantidade = new JLabel("Quantidade");
		lblTotalItem = new JLabel();
		txtPreco_Total_Item = new JLabel();
		
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		setTitle(AppInfo.APP_NAME + " - Caixa");
		setExtendedState(6);
		UITheme.styleFrame(this);
		
		addWindowListener(new java.awt.event.WindowAdapter() {
			public void windowOpened(java.awt.event.WindowEvent evt) {
				formWindowOpened(evt);
			}
		});
		addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent evt) {
				formKeyPressed(evt);
			}

			public void keyReleased(java.awt.event.KeyEvent evt) {
				formKeyReleased(evt);
			}
		});

		pnTituloListaItensVenda.setBackground(UITheme.SURFACE);
		pnTituloListaItensVenda.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER));

		lblListaProdutos.setFont(UITheme.SUBTITLE_FONT);
		lblListaProdutos.setForeground(UITheme.TEXT);
		lblListaProdutos.setHorizontalAlignment(SwingConstants.LEFT);
		lblListaProdutos.setText("Lista de Produtos");

		lblAtendente.setFont(UITheme.BODY_BOLD_FONT);
		lblAtendente.setForeground(UITheme.MUTED);
		lblAtendente.setText("Atendente:");

		txtAtendente.setFont(UITheme.BODY_BOLD_FONT);
		txtAtendente.setForeground(UITheme.PRIMARY_DARK);
		txtAtendente.setText("Atendente:");

		GroupLayout gl_pnTituloListaItensVenda = new GroupLayout(pnTituloListaItensVenda);
		pnTituloListaItensVenda.setLayout(gl_pnTituloListaItensVenda);
		gl_pnTituloListaItensVenda.setHorizontalGroup(gl_pnTituloListaItensVenda.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(GroupLayout.Alignment.TRAILING, gl_pnTituloListaItensVenda.createSequentialGroup()
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(lblListaProdutos, GroupLayout.PREFERRED_SIZE, 239,
								GroupLayout.PREFERRED_SIZE)
						.addGap(202, 202, 202).addComponent(lblAtendente)
						.addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(txtAtendente)
						.addGap(302, 302, 302)));
		gl_pnTituloListaItensVenda.setVerticalGroup(gl_pnTituloListaItensVenda.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnTituloListaItensVenda.createSequentialGroup().addContainerGap()
						.addGroup(gl_pnTituloListaItensVenda.createParallelGroup(GroupLayout.Alignment.BASELINE)
								.addComponent(lblListaProdutos, GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)
								.addComponent(lblAtendente).addComponent(txtAtendente))
						.addContainerGap()));

		UITheme.styleCard(pnRegistroProduto);

		lblCodigoBarras.setText("Código do Produto - F1 para pesquisar");
		
		addWindowListener( new WindowAdapter() {
		    public void windowOpened( WindowEvent e ){
		    	txtCodigoBarras.requestFocus();
		    }
		});

		UITheme.styleInput(txtCodigoBarras);
		txtCodigoBarras.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				txtCodigoBarrasActionPerformed(evt);
			}
		});
		txtCodigoBarras.addKeyListener(new java.awt.event.KeyAdapter() {
			public void keyPressed(java.awt.event.KeyEvent evt) {
				txtCodigoBarrasKeyPressed(evt);
			}
		});
		UITheme.styleInput(txtQtdeProduto);
		txtQtdeProduto.setText(String.valueOf(1));
		
		GroupLayout gl_pnRegistroProduto = new GroupLayout(pnRegistroProduto);
		gl_pnRegistroProduto.setHorizontalGroup(
			gl_pnRegistroProduto.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnRegistroProduto.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnRegistroProduto.createParallelGroup(Alignment.LEADING)
							.addComponent(txtQtdeProduto, GroupLayout.PREFERRED_SIZE, 234, GroupLayout.PREFERRED_SIZE)
							.addComponent(lblQuantidade))
					.addPreferredGap(ComponentPlacement.RELATED, 103, Short.MAX_VALUE)
					.addGroup(gl_pnRegistroProduto.createParallelGroup(Alignment.LEADING)
						.addComponent(txtCodigoBarras, GroupLayout.PREFERRED_SIZE, 331, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblCodigoBarras, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addGap(10))
		);
		gl_pnRegistroProduto.setVerticalGroup(
			gl_pnRegistroProduto.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnRegistroProduto.createSequentialGroup()
					.addGap(10)
					.addGroup(gl_pnRegistroProduto.createParallelGroup(Alignment.TRAILING)
						.addGroup(gl_pnRegistroProduto.createSequentialGroup()
							.addComponent(lblCodigoBarras, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(1))
						.addGroup(gl_pnRegistroProduto.createSequentialGroup()
							.addComponent(lblQuantidade)
							.addPreferredGap(ComponentPlacement.RELATED)))
					.addGroup(gl_pnRegistroProduto.createParallelGroup(Alignment.BASELINE)
						.addComponent(txtCodigoBarras, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtQtdeProduto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(41, Short.MAX_VALUE))
		);
		pnRegistroProduto.setLayout(gl_pnRegistroProduto);

		pnLogo.setBackground(UITheme.SURFACE);
		pnLogo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER));
		lblLogo.setIcon(new ImageIcon(urlLoader.getResource(AppInfo.LOGIN_LOGO)));
		lblLogo.setText("");
		lblLogo.setFont(UITheme.TITLE_FONT);
		lblLogo.setForeground(UITheme.PRIMARY_DARK);

		GroupLayout gl_pnLogo = new GroupLayout(pnLogo);
		pnLogo.setLayout(gl_pnLogo);
		gl_pnLogo.setHorizontalGroup(gl_pnLogo.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnLogo.createSequentialGroup().addGap(162, 162, 162).addComponent(lblLogo)
						.addContainerGap(166, Short.MAX_VALUE)));
		gl_pnLogo.setVerticalGroup(gl_pnLogo.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnLogo.createSequentialGroup().addComponent(lblLogo).addGap(0, 0, Short.MAX_VALUE)));

		UITheme.styleCard(pnItemProduto);

		txtPrecoUnitario.setFont(UITheme.DISPLAY_FONT);
		txtPrecoUnitario.setForeground(UITheme.PRIMARY_DARK);
		txtPrecoUnitario.setText("R$ 0,00");

		txtNomeProduto.setFont(UITheme.SUBTITLE_FONT);
		txtNomeProduto.setForeground(UITheme.TEXT);
		txtNomeProduto.setText("Nome do Produto");

		lblNomeProduto.setFont(UITheme.BODY_BOLD_FONT);
		lblNomeProduto.setForeground(UITheme.MUTED);
		lblNomeProduto.setText("Nome do Produto:");

		lblValorUnitario.setFont(UITheme.BODY_BOLD_FONT);
		lblValorUnitario.setForeground(UITheme.MUTED);
		lblValorUnitario.setText("Valor Unitário:");
		
		lblTotalItem.setText("Total Item:");
		lblTotalItem.setFont(UITheme.BODY_BOLD_FONT);
		lblTotalItem.setForeground(UITheme.MUTED);
		
		txtPreco_Total_Item.setText("R$ 0,00");
		txtPreco_Total_Item.setForeground(UITheme.TEXT);
		txtPreco_Total_Item.setFont(UITheme.DISPLAY_FONT);

		GroupLayout gl_pnItemProduto = new GroupLayout(pnItemProduto);
		gl_pnItemProduto.setHorizontalGroup(
			gl_pnItemProduto.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnItemProduto.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnItemProduto.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnItemProduto.createSequentialGroup()
							.addComponent(lblValorUnitario)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(txtPrecoUnitario)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(lblTotalItem, GroupLayout.PREFERRED_SIZE, 113, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(txtPreco_Total_Item, GroupLayout.PREFERRED_SIZE, 206, GroupLayout.PREFERRED_SIZE))
						.addComponent(lblNomeProduto)
						.addComponent(txtNomeProduto))
					.addContainerGap(25, Short.MAX_VALUE))
		);
		gl_pnItemProduto.setVerticalGroup(
			gl_pnItemProduto.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnItemProduto.createSequentialGroup()
					.addContainerGap()
					.addComponent(lblNomeProduto)
					.addGap(6)
					.addComponent(txtNomeProduto)
					.addPreferredGap(ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
					.addGroup(gl_pnItemProduto.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblValorUnitario)
						.addComponent(txtPrecoUnitario, GroupLayout.PREFERRED_SIZE, 57, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblTotalItem, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtPreco_Total_Item, GroupLayout.PREFERRED_SIZE, 57, GroupLayout.PREFERRED_SIZE))
					.addGap(21))
		);
		pnItemProduto.setLayout(gl_pnItemProduto);

		pnListaItensVenda.setBackground(UITheme.SURFACE);
		pnListaItensVenda.setBorder(BorderFactory.createLineBorder(UITheme.BORDER));

		lblItemVenda.setFont(new java.awt.Font("Arial", 0, 14));

		UITheme.styleTable(tblItemVenda);
		tblItemVenda.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null } }, new String[] { "Item", "Código", "Produto", "Qtde", "Vl Un.", "Total" }));
		sclItemVenda.setViewportView(tblItemVenda);

		GroupLayout gl_pnListaItensVenda = new GroupLayout(pnListaItensVenda);
		pnListaItensVenda.setLayout(gl_pnListaItensVenda);
		gl_pnListaItensVenda.setHorizontalGroup(gl_pnListaItensVenda.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnListaItensVenda.createSequentialGroup()
						.addComponent(sclItemVenda, GroupLayout.PREFERRED_SIZE, 675,
								GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(lblItemVenda,
								GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE,
								Short.MAX_VALUE)));
		gl_pnListaItensVenda.setVerticalGroup(gl_pnListaItensVenda.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnListaItensVenda.createSequentialGroup().addComponent(lblItemVenda)
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
				.addComponent(sclItemVenda, GroupLayout.DEFAULT_SIZE, 395, Short.MAX_VALUE));

		pnListaItensVendaInterno.setBackground(UITheme.PRIMARY_DARK);

		pnListaItensVendaRodaPe.setBackground(new java.awt.Color(255, 255, 255));
		pnListaItensVendaRodaPe.setMinimumSize(new java.awt.Dimension(30, 30));

		GroupLayout gl_pnListaItensVendaRodaPe = new GroupLayout(pnListaItensVendaRodaPe);
		pnListaItensVendaRodaPe.setLayout(gl_pnListaItensVendaRodaPe);
		gl_pnListaItensVendaRodaPe.setHorizontalGroup(gl_pnListaItensVendaRodaPe.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGap(0, 0, Short.MAX_VALUE));
		gl_pnListaItensVendaRodaPe.setVerticalGroup(gl_pnListaItensVendaRodaPe.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGap(0, 0, Short.MAX_VALUE));

		lblValorTotal.setFont(UITheme.BODY_BOLD_FONT);
		lblValorTotal.setForeground(new java.awt.Color(255, 255, 255));
		lblValorTotal.setText("Valor Total(R$):");

		txtValorTotal.setFont(new Font("Segoe UI", Font.BOLD, 52));
		txtValorTotal.setForeground(new java.awt.Color(255, 255, 255));
		txtValorTotal.setText("0,00");

		GroupLayout gl_pnListaItensVendaInterno = new GroupLayout(pnListaItensVendaInterno);
		pnListaItensVendaInterno.setLayout(gl_pnListaItensVendaInterno);
		gl_pnListaItensVendaInterno.setHorizontalGroup(gl_pnListaItensVendaInterno.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnListaItensVendaInterno.createSequentialGroup().addContainerGap()
						.addGroup(gl_pnListaItensVendaInterno.createParallelGroup(GroupLayout.Alignment.LEADING)
								.addComponent(pnListaItensVendaRodaPe, GroupLayout.DEFAULT_SIZE,
										GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addGroup(gl_pnListaItensVendaInterno.createSequentialGroup().addComponent(lblValorTotal).addGap(0, 0,
										Short.MAX_VALUE))
								.addGroup(GroupLayout.Alignment.TRAILING,
										gl_pnListaItensVendaInterno.createSequentialGroup().addGap(0, 0, Short.MAX_VALUE)
												.addComponent(txtValorTotal)))
						.addContainerGap()));
		gl_pnListaItensVendaInterno.setVerticalGroup(gl_pnListaItensVendaInterno.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnListaItensVendaInterno.createSequentialGroup().addGap(5, 5, 5).addComponent(lblValorTotal)
						.addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
						.addComponent(pnListaItensVendaRodaPe, GroupLayout.PREFERRED_SIZE, 2,
								GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(LayoutStyle.ComponentPlacement.RELATED,
								GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
						.addComponent(txtValorTotal, GroupLayout.PREFERRED_SIZE, 57,
								GroupLayout.PREFERRED_SIZE)));

		pnRodaPe.setBackground(UITheme.SURFACE_ALT);
		pnRodaPe.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER));

		lblF2EncerrarVenda.setText("F2 - Encerrar Venda");

		lblF1Pesquisa.setText("F1 - Pesquisa");

		lblF3FecharCaixa.setText("F3 - Fechar Caixa");

		GroupLayout gl_pnRodaPe = new GroupLayout(pnRodaPe);
		pnRodaPe.setLayout(gl_pnRodaPe);
		gl_pnRodaPe.setHorizontalGroup(gl_pnRodaPe.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnRodaPe.createSequentialGroup().addContainerGap().addGroup(gl_pnRodaPe
						.createParallelGroup(GroupLayout.Alignment.LEADING)
						.addGroup(gl_pnRodaPe.createSequentialGroup()
								.addComponent(lblF2EncerrarVenda, GroupLayout.PREFERRED_SIZE,
										GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addGap(110, 110, 110).addComponent(lblF3FecharCaixa,
										GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE))
						.addComponent(lblF1Pesquisa, GroupLayout.PREFERRED_SIZE,
								GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addContainerGap(1036, Short.MAX_VALUE)));
		gl_pnRodaPe.setVerticalGroup(gl_pnRodaPe.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnRodaPe.createSequentialGroup().addContainerGap()
						.addGroup(gl_pnRodaPe.createParallelGroup(GroupLayout.Alignment.LEADING)
								.addComponent(lblF2EncerrarVenda, GroupLayout.PREFERRED_SIZE,
										GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
								.addComponent(lblF3FecharCaixa, GroupLayout.PREFERRED_SIZE,
										GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGap(5, 5, 5)
						.addComponent(lblF1Pesquisa, GroupLayout.PREFERRED_SIZE,
								GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addContainerGap(14, Short.MAX_VALUE)));

		pnTitulo.setBackground(UITheme.SURFACE);
		pnTitulo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER));
		
		lblTitulo.setIcon(new ImageIcon(urlLoader.getResource(AppInfo.HEADER_LOGO_DARK)));
		lblTitulo.setText("");
		lblTitulo.setFont(UITheme.TITLE_FONT);
		lblTitulo.setForeground(UITheme.PRIMARY_DARK);

		GroupLayout gl_pnTitulo = new GroupLayout(pnTitulo);
		pnTitulo.setLayout(gl_pnTitulo);
		gl_pnTitulo.setHorizontalGroup(gl_pnTitulo.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnTitulo.createSequentialGroup().addComponent(lblTitulo,
						GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
						.addGap(0, 0, Short.MAX_VALUE)));
		gl_pnTitulo.setVerticalGroup(gl_pnTitulo.createParallelGroup(GroupLayout.Alignment.LEADING)
				.addGroup(gl_pnTitulo.createSequentialGroup().addComponent(lblTitulo)
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

		GroupLayout layout = new GroupLayout(getContentPane());
		layout.setHorizontalGroup(
			layout.createParallelGroup(Alignment.TRAILING)
				.addGroup(layout.createSequentialGroup()
					.addGroup(layout.createParallelGroup(Alignment.LEADING)
						.addComponent(pnRodaPe, GroupLayout.DEFAULT_SIZE, 1375, Short.MAX_VALUE)
						.addGroup(layout.createSequentialGroup()
							.addContainerGap()
							.addGroup(layout.createParallelGroup(Alignment.TRAILING, false)
								.addComponent(pnTitulo, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addGroup(layout.createSequentialGroup()
									.addGroup(layout.createParallelGroup(Alignment.LEADING, false)
										.addComponent(pnItemProduto, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(pnRegistroProduto, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(pnLogo, Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
									.addGap(5)
									.addGroup(layout.createParallelGroup(Alignment.LEADING, false)
										.addComponent(pnTituloListaItensVenda, GroupLayout.PREFERRED_SIZE, 677, Short.MAX_VALUE)
										.addComponent(pnListaItensVenda, GroupLayout.PREFERRED_SIZE, 677, Short.MAX_VALUE)
										.addComponent(pnListaItensVendaInterno, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
							.addGap(0, 0, Short.MAX_VALUE)))
					.addContainerGap())
		);
		layout.setVerticalGroup(
			layout.createParallelGroup(Alignment.LEADING)
				.addGroup(layout.createSequentialGroup()
					.addComponent(pnTitulo, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addGroup(layout.createParallelGroup(Alignment.LEADING)
						.addGroup(layout.createSequentialGroup()
							.addComponent(pnTituloListaItensVenda, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addGap(7)
							.addComponent(pnListaItensVenda, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(pnListaItensVendaInterno, GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE))
						.addGroup(layout.createSequentialGroup()
							.addComponent(pnLogo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(pnRegistroProduto, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(pnItemProduto, GroupLayout.DEFAULT_SIZE, 504, Short.MAX_VALUE)))
					.addGap(5)
					.addComponent(pnRodaPe, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
		);
		getContentPane().setLayout(layout);
		aplicarLayoutPdvPremium();
	}

	private void aplicarLayoutPdvPremium() {
		getContentPane().removeAll();
		getContentPane().setLayout(new BorderLayout());
		getContentPane().setBackground(UITheme.BACKGROUND);

		pnTitulo.removeAll();
		pnTitulo.setLayout(new BorderLayout());
		pnTitulo.setBackground(UITheme.PRIMARY_DARK);
		pnTitulo.setBorder(new EmptyBorder(12, 28, 12, 28));
		lblTitulo.setIcon(new ImageIcon(urlLoader.getResource(AppInfo.HEADER_LOGO_LIGHT)));
		JLabel titulo = new JLabel("PDV");
		titulo.setForeground(Color.WHITE);
		titulo.setFont(UITheme.TITLE_FONT);
		JPanel marca = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
		marca.setOpaque(false);
		marca.add(lblTitulo);
		marca.add(titulo);
		pnTitulo.add(marca, BorderLayout.WEST);
		getContentPane().add(pnTitulo, BorderLayout.NORTH);

		JPanel centro = new JPanel(new GridLayout(1, 2, 18, 0));
		centro.setBackground(UITheme.BACKGROUND);
		centro.setBorder(new EmptyBorder(18, 22, 18, 22));

		JPanel esquerda = new JPanel(new BorderLayout(0, 16));
		esquerda.setOpaque(false);
		esquerda.add(pnRegistroProduto, BorderLayout.NORTH);
		esquerda.add(pnItemProduto, BorderLayout.CENTER);

		JPanel direita = new JPanel(new BorderLayout(0, 12));
		direita.setOpaque(false);
		pnTituloListaItensVenda.removeAll();
		pnTituloListaItensVenda.setLayout(new BorderLayout());
		pnTituloListaItensVenda.setBorder(new EmptyBorder(14, 16, 14, 16));
		pnTituloListaItensVenda.add(lblListaProdutos, BorderLayout.WEST);
		pnTituloListaItensVenda.add(txtAtendente, BorderLayout.EAST);
		lblAtendente.setText("");
		pnListaItensVenda.removeAll();
		pnListaItensVenda.setLayout(new BorderLayout());
		pnListaItensVenda.setBorder(BorderFactory.createLineBorder(UITheme.BORDER));
		pnListaItensVenda.add(sclItemVenda, BorderLayout.CENTER);
		pnListaItensVendaInterno.removeAll();
		pnListaItensVendaInterno.setLayout(new BorderLayout());
		pnListaItensVendaInterno.setBorder(new EmptyBorder(16, 18, 16, 18));
		pnListaItensVendaInterno.add(lblValorTotal, BorderLayout.WEST);
		pnListaItensVendaInterno.add(txtValorTotal, BorderLayout.EAST);
		direita.add(pnTituloListaItensVenda, BorderLayout.NORTH);
		direita.add(pnListaItensVenda, BorderLayout.CENTER);
		direita.add(pnListaItensVendaInterno, BorderLayout.SOUTH);

		centro.add(esquerda);
		centro.add(direita);
		getContentPane().add(centro, BorderLayout.CENTER);

		pnRodaPe.setBorder(new EmptyBorder(10, 22, 10, 22));
		getContentPane().add(pnRodaPe, BorderLayout.SOUTH);
		revalidate();
		repaint();
	}
	
	private void formWindowOpened(java.awt.event.WindowEvent evt) {
	}
	
	private void formKeyPressed(java.awt.event.KeyEvent evt) {
	}

	private void formKeyReleased(java.awt.event.KeyEvent evt) {
	}

	@SuppressWarnings("unused")
	private void txtCodigoBarrasActionPerformed(java.awt.event.ActionEvent evt) {
		vender = true;
		BigDecimal quantidade = null;
		String cb_quatro_caracteres = null;
		String[] valores = null;
		String codigo_barras = null;
		String sql = null;

		codigo_barras = txtCodigoBarras.getText();
		if (!codigo_barras.matches("[0-9]*")) {
			try {
				ProdutoController prodController = new ProdutoController();
				List<Produto> listaProduto = prodController.listarByNome(codigo_barras);
				if (!listaProduto.isEmpty()) {
					TelaPesquisarProduto telaPesquisarProduto = new TelaPesquisarProduto();
					telaPesquisarProduto.setVisible(true);
					telaPesquisarProduto.visualizarListarProdutos(listaProduto);;
				} else {
					JOptionPane.showMessageDialog(null, "Este produto não está cadastrado");
				}
			} catch (Exception ex) {
				Logger.getLogger(TelaInicial.class.getName()).log(Level.SEVERE, null, ex);
			}
			vender = false;
		} else if (!codigo_barras.contains("x") || codigo_barras.equals("")) {
			try {
				ProdutoController prodController = new ProdutoController();
				Produto produtoTemp = new Produto();
				produtoTemp.setId(Integer.parseInt(txtCodigoBarras.getText()));
				Produto produto = prodController.consultar(produtoTemp);
				if (produto != null) {
					itemVenda = new ItemVenda();

					BigDecimal preco_total_item = new BigDecimal("0.00");
					BigDecimal preco_prod_total = new BigDecimal("0.00");
					BigDecimal qtdPeso = new BigDecimal("0.00");

					quantidade = new BigDecimal(txtQtdeProduto.getText());
					preco_prod_total = itemVenda.totalItem(produto.getPrecoVenda(), quantidade);

					itemVenda.setCodigo(linha_codbarras);
					itemVenda.setProduto(produto);
					itemVenda.setQuantidade(quantidade);
					itemVenda.setValorUnitario(produto.getPrecoVenda());
					itemVenda.setValorTotal(preco_prod_total);

					if (getVenda().getItemVenda() == null) {
						getVenda().setItemVenda(new ArrayList<ItemVenda>());
					}
					getVenda().getItemVenda().add(itemVenda);
					itemVenda.setVenda(getVenda());

					BigDecimal somaItem = new BigDecimal("0.00");
					for (ItemVenda itemVendaTemp : getVenda().getItemVenda()) {
						somaItem = somaItem.add(itemVendaTemp.getValorTotal());
					}

					txtNomeProduto.setText(produto.getDescricao());							
					txtPreco_Total_Item.setText(String.format("%1$.02f", itemVenda.getValorTotal()));
					txtValorTotal.setText(String.format("%1$.02f", somaItem));
					txtPrecoUnitario.setText(String.format("%1$.02f", itemVenda.getValorUnitario()));

					getVenda().setTotalVenda(somaItem);

					txtCodigoBarras.setText("");
					txtQtdeProduto.setText(String.valueOf(1));
					
					vendaTemp = new ItemVendaViewHelper();
					vendaTemp = vendaTemp.vendaToVendaViewHelper(itemVenda);
					manager.addItemVenda(vendaTemp);

					model = new ItemVendaTableModel(manager);
					tblItemVenda.setModel(model);
					UITheme.styleTable(tblItemVenda);

					tblItemVenda.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

					tblItemVenda.getColumnModel().getColumn(0).setPreferredWidth(69);
					tblItemVenda.getColumnModel().getColumn(1).setPreferredWidth(70);
					tblItemVenda.getColumnModel().getColumn(2).setPreferredWidth(200);
					tblItemVenda.getColumnModel().getColumn(3).setPreferredWidth(70);
					tblItemVenda.getColumnModel().getColumn(4).setPreferredWidth(130);
					tblItemVenda.getColumnModel().getColumn(5).setPreferredWidth(130);

					tblItemVenda.getTableHeader().resizeAndRepaint();
					
					linha_codbarras += 1;
				} else {
					JOptionPane.showMessageDialog(null, "Este produto não está cadastrado");
				}
			} catch (Exception ex) {
				Logger.getLogger(TelaInicial.class.getName()).log(Level.SEVERE, null, ex);
			}
			vender = false;
		} else {
			JOptionPane.showMessageDialog(null, "Este produto não está cadastrado");
		}
	}

	private void newTableModel() {
		vendaTemp = new ItemVendaViewHelper();
		manager = new ItemVendaManager();
		
		model = new ItemVendaTableModel(manager);
		tblItemVenda.setModel(model);
		
		tblItemVenda.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null } }, 
				new String[] { "Item", "Código", "Produto", "Qtde", "Vl Un.", "Total" }));
		UITheme.styleTable(tblItemVenda);
		
		tblItemVenda.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tblItemVenda.getColumnModel().getColumn(0).setPreferredWidth(69);
		tblItemVenda.getColumnModel().getColumn(1).setPreferredWidth(70);
		tblItemVenda.getColumnModel().getColumn(2).setPreferredWidth(200);
		tblItemVenda.getColumnModel().getColumn(3).setPreferredWidth(70);
		tblItemVenda.getColumnModel().getColumn(4).setPreferredWidth(130);
		tblItemVenda.getColumnModel().getColumn(5).setPreferredWidth(130);
		tblItemVenda.getTableHeader().resizeAndRepaint();
	}

	private void txtCodigoBarrasKeyPressed(java.awt.event.KeyEvent evt) {
		int key = evt.getKeyCode();
		if (KeyEvent.VK_F2 == key) {
			apertouformadepagamento = 1;
			TelaPagamento telaPagamento = new TelaPagamento(this, String.valueOf(txtValorTotal.getText()));
			telaPagamento.setVisible(true);
		} else if (KeyEvent.VK_F1 == key) {
			TelaPesquisarProduto listarProd = new TelaPesquisarProduto();
			listarProd.setVisible(true);
		} else if (KeyEvent.VK_F3 == key) {
			fechamentoCaixa();
		}
		/*
		 * else if (KeyEvent.VK_ESCAPE == key && apertouformadepagamento==1) {
		 * 
		 * txtNomeProduto.setText("Nome do Produto"); txtPreco.setText("0.00");
		 * txtPrecoTotal.setText("0.00"); int j; int tamanho =
		 * tabelaModelo.getRowCount(); System.out.println(tabelaModelo.getRowCount());
		 * for(j = tamanho-1; j>=0; j--) { tabelaModelo.removeRow(j); }
		 * tabelaModelo.setRowCount(1); tabelaModelo = (DefaultTableModel)
		 * TabelaNotinha.getModel(); i = 0; linha_preco = 0; linha_quantidade = 0;
		 * linha_descricao = 0; linha_codbarras = 0; soma = 0; vender = true;
		 * apertouformadepagamento = 0; }else if (
		 * MercadosNLTelaPagamentoDinhei.tecla_escD==1 ||
		 * MercadosNLTelaPagamentoCartao.tecla_escC==1) {
		 * System.out.println("veio aquiiiiinnnn");
		 * txtNomeProduto.setText("Nome do Produto"); txtPreco.setText("0.00");
		 * txtPrecoTotal.setText("0.00"); int j; int tamanho =
		 * tabelaModelo.getRowCount(); System.out.println(tabelaModelo.getRowCount());
		 * for(j = tamanho-1; j>=0; j--) { tabelaModelo.removeRow(j); }
		 * tabelaModelo.setRowCount(1); tabelaModelo = (DefaultTableModel)
		 * TabelaNotinha.getModel(); i = 0; linha_preco = 0; linha_quantidade = 0;
		 * linha_descricao = 0; linha_codbarras = 0; soma = 0; vender = true;
		 * apertouformadepagamento = 0; MercadosNLTelaPagamentoDinhei.tecla_escD=0;
		 * MercadosNLTelaPagamentoCartao.tecla_escC=0; }
		 */

	}

	private void limparDados() {
		txtNomeProduto.setText("Nome do Produto");
		txtPrecoUnitario.setText("0.00");
		txtValorTotal.setText("0.00");
		txtPreco_Total_Item.setText("0.00");
		
		newTableModel();

		linha_codbarras = 1;
		soma = new BigDecimal("0.00");
		
		listaItemVenda = new ArrayList<ItemVenda>();
		venda = new Venda();
		venda.setCaixa(getCaixa());
	}
	
	public Funcionario getOperadorCaixa() {
		return operadorCaixa;
	}

	public void setOperadorCaixa(Funcionario operadorCaixa) {
		this.operadorCaixa = operadorCaixa;
	}

	public Caixa getCaixa() {
		return caixa;
	}

	public void setCaixa(Caixa caixa) {
		this.caixa = caixa;
	}

	public Venda getVenda() {
		return venda;
	}

	public void setVenda(Venda venda) {
		this.venda = venda;
	}
}
