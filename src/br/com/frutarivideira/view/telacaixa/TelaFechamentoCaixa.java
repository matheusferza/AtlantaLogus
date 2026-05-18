package br.com.frutarivideira.view.telacaixa;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

import br.com.frutarivideira.controller.CaixaController;
import br.com.frutarivideira.model.Caixa;
import br.com.frutarivideira.model.FechamentoCaixa;
import br.com.frutarivideira.model.Status;
import br.com.frutarivideira.model.Venda;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.view.tablemodel.FechamentoCaixaTableModel;

public class TelaFechamentoCaixa extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private DecimalFormat decimalFormat;
	private DecimalFormatSymbols symbols;
	
	private JTextField txtNumero;
	private JTextField txtTerminal;
	private JTextField txtAtendente;
	private JTextField txtUsuario;
	private JTextField txtDataHora;
	private JTextField txtTroco;
	private JTextField txtUsuarioFechamento;
	private JTextField txtDataHoraFechamento;
	private JTable tblDadosCaixa;
	private TelaInicial telaInicial;
	private Caixa caixa;
	
	public TelaFechamentoCaixa() {
		initialize();
	}

	public void fechamentoCaixa(TelaInicial pTelaInicial, Caixa pCaixa) {
		this.telaInicial = pTelaInicial;
		this.caixa = pCaixa;
		setVisible(true);
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		
		txtNumero.setText(String.valueOf(pCaixa.getId()));
		txtTerminal.setText(pCaixa.getDescricao().getDescricao());
		txtAtendente.setText(pCaixa.getFuncionario().getUsuario().getUsuario());
		txtUsuario.setText(pCaixa.getFuncionario().getUsuario().getUsuario());
		txtDataHora.setText(String.valueOf(format.format(pCaixa.getDataHoraAbertura())));
		txtUsuarioFechamento.setText(pCaixa.getFuncionario().getUsuario().getUsuario());
		txtDataHoraFechamento.setText(format.format(new Date()));
		
		FechamentoCaixaTableModel model = new FechamentoCaixaTableModel();
		JTable jTableProdutos = new JTable(model);
		
		FechamentoCaixa fechamentoCaixa = null;
		BigDecimal valorDinheiroTemp = new BigDecimal("0.00");
		BigDecimal valorCartaoCreditoTemp = new BigDecimal("0.00");
		BigDecimal valorCartaoDebitoTemp = new BigDecimal("0.00");
		BigDecimal valorPixTemp = new BigDecimal("0.00");
		fechamentoCaixa = new FechamentoCaixa();
		
		for (Venda venda : pCaixa.getVenda()) {
			//setCaixa(venda.getCaixa())
			if (venda.getFormaPagamento().getId() == 1) {
				valorDinheiroTemp = valorDinheiroTemp.add(venda.getTotalVenda());
			} else if (venda.getFormaPagamento().getId() == 2) {
				valorCartaoCreditoTemp = valorCartaoCreditoTemp.add(venda.getTotalVenda());
			} else if (venda.getFormaPagamento().getId() == 3) {
				valorCartaoDebitoTemp = valorCartaoDebitoTemp.add(venda.getTotalVenda());
			} else if (venda.getFormaPagamento().getId() == 4) {
				valorPixTemp = valorPixTemp.add(venda.getTotalVenda());
			}
		}
		symbols = DecimalFormatSymbols.getInstance();
		symbols.setDecimalSeparator('.');
		
		decimalFormat = new DecimalFormat("#.00", symbols);
		
		fechamentoCaixa.setDescricao("Dinheiro");
		fechamentoCaixa.setValor(new BigDecimal(decimalFormat.format(valorDinheiroTemp)));
		
		model.addFechamentoCaixa(fechamentoCaixa);
		
		fechamentoCaixa = new FechamentoCaixa();
		fechamentoCaixa.setDescricao("Cartão de Crédito");
		fechamentoCaixa.setValor(new BigDecimal(decimalFormat.format(valorCartaoCreditoTemp)));
		
		model.addFechamentoCaixa(fechamentoCaixa);
		
		fechamentoCaixa = new FechamentoCaixa();
		fechamentoCaixa.setDescricao("Cartão de Débito");
		fechamentoCaixa.setValor(new BigDecimal(decimalFormat.format(valorCartaoDebitoTemp)));
		
		model.addFechamentoCaixa(fechamentoCaixa);
		
		fechamentoCaixa = new FechamentoCaixa();
		fechamentoCaixa.setDescricao("PIX");
		fechamentoCaixa.setValor(new BigDecimal(decimalFormat.format(valorPixTemp)));
		
		model.addFechamentoCaixa(fechamentoCaixa);
		
		tblDadosCaixa.setModel(jTableProdutos.getModel());
		tblDadosCaixa.getTableHeader().resizeAndRepaint();
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		//frmFechamentoDeCaixa = new JFrame();
		setTitle(AppInfo.APP_NAME + " - Fechamento de Caixa");
		Image iconeTitulo = Toolkit.getDefaultToolkit().getImage(getClass().getClassLoader().getResource(AppInfo.WINDOW_ICON));
		setIconImage(iconeTitulo);
		setResizable(false);
		setBounds(100, 100, 785, 600);
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel pnPrincipal = new JPanel();
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 739, Short.MAX_VALUE)
					.addContainerGap())
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
					.addContainerGap()
					.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE)
					.addContainerGap())
		);
		
		JPanel pnTitulo = new JPanel();
		
		JPanel pnInformacoesCaixa = new JPanel();
		pnInformacoesCaixa.setBorder(new TitledBorder(null, "Informa\u00E7\u00F5es do Caixa", TitledBorder.LEADING, TitledBorder.ABOVE_TOP, null, null));
		
		JPanel pnDadosAbertura = new JPanel();
		pnDadosAbertura.setBorder(new TitledBorder(null, "Dados da Abertura", TitledBorder.LEADING, TitledBorder.ABOVE_TOP, null, null));
		
		JLabel lblUsuario = new JLabel("Usuário");
		
		txtUsuario = new JTextField();
		txtUsuario.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtUsuario.setEnabled(false);
		txtUsuario.setEditable(false);
		txtUsuario.setColumns(10);
		
		JLabel lblDataHora = new JLabel("Data/Hora");
		
		txtDataHora = new JTextField();
		txtDataHora.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtDataHora.setEnabled(false);
		txtDataHora.setEditable(false);
		txtDataHora.setColumns(10);
		
		JLabel lblTroco = new JLabel("Troco");
		
		txtTroco = new JTextField();
		txtTroco.setColumns(10);
		GroupLayout gl_pnDadosAbertura = new GroupLayout(pnDadosAbertura);
		gl_pnDadosAbertura.setHorizontalGroup(
			gl_pnDadosAbertura.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnDadosAbertura.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnDadosAbertura.createParallelGroup(Alignment.LEADING)
						.addComponent(lblUsuario, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtUsuario, GroupLayout.PREFERRED_SIZE, 157, GroupLayout.PREFERRED_SIZE))
					.addGap(55)
					.addGroup(gl_pnDadosAbertura.createParallelGroup(Alignment.LEADING)
						.addComponent(lblDataHora, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtDataHora, GroupLayout.PREFERRED_SIZE, 204, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED, 119, Short.MAX_VALUE)
					.addGroup(gl_pnDadosAbertura.createParallelGroup(Alignment.LEADING)
						.addComponent(lblTroco, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtTroco, GroupLayout.PREFERRED_SIZE, 204, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		gl_pnDadosAbertura.setVerticalGroup(
			gl_pnDadosAbertura.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnDadosAbertura.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnDadosAbertura.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnDadosAbertura.createSequentialGroup()
							.addComponent(lblUsuario)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(txtUsuario, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_pnDadosAbertura.createSequentialGroup()
							.addComponent(lblDataHora)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(txtDataHora, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_pnDadosAbertura.createSequentialGroup()
							.addComponent(lblTroco)
							.addGap(6)
							.addComponent(txtTroco, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		pnDadosAbertura.setLayout(gl_pnDadosAbertura);
		
		JPanel pnDadosFechamento = new JPanel();
		pnDadosFechamento.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Dados da Fechamento", TitledBorder.LEADING, TitledBorder.ABOVE_TOP, null, new Color(0, 0, 0)));
		
		JLabel lblUsuarioFechamento = new JLabel("Usuário");
		
		txtUsuarioFechamento = new JTextField();
		txtUsuarioFechamento.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtUsuarioFechamento.setEnabled(false);
		txtUsuarioFechamento.setEditable(false);
		txtUsuarioFechamento.setColumns(10);
		
		JLabel lblDataHoraFechamento = new JLabel("Data/Hora");
		
		txtDataHoraFechamento = new JTextField();
		txtDataHoraFechamento.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtDataHoraFechamento.setEnabled(false);
		txtDataHoraFechamento.setEditable(false);
		txtDataHoraFechamento.setColumns(10);
		GroupLayout gl_pnDadosFechamento = new GroupLayout(pnDadosFechamento);
		gl_pnDadosFechamento.setHorizontalGroup(
			gl_pnDadosFechamento.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnDadosFechamento.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnDadosFechamento.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnDadosFechamento.createSequentialGroup()
							.addComponent(lblUsuarioFechamento, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE)
							.addGap(138)
							.addComponent(lblDataHoraFechamento, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_pnDadosFechamento.createSequentialGroup()
							.addComponent(txtUsuarioFechamento, GroupLayout.PREFERRED_SIZE, 157, GroupLayout.PREFERRED_SIZE)
							.addGap(55)
							.addComponent(txtDataHoraFechamento, GroupLayout.PREFERRED_SIZE, 204, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(323, Short.MAX_VALUE))
		);
		gl_pnDadosFechamento.setVerticalGroup(
			gl_pnDadosFechamento.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnDadosFechamento.createSequentialGroup()
					.addContainerGap()
					.addGap(1)
					.addGroup(gl_pnDadosFechamento.createParallelGroup(Alignment.LEADING)
						.addComponent(lblUsuarioFechamento)
						.addComponent(lblDataHoraFechamento))
					.addGap(6)
					.addGroup(gl_pnDadosFechamento.createParallelGroup(Alignment.LEADING)
						.addComponent(txtUsuarioFechamento, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtDataHoraFechamento, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
		);
		pnDadosFechamento.setLayout(gl_pnDadosFechamento);
		
		JPanel pnPosicaoCaixa = new JPanel();
		pnPosicaoCaixa.setBorder(new EtchedBorder(EtchedBorder.LOWERED, Color.LIGHT_GRAY, Color.LIGHT_GRAY));
		
		JPanel pnBotoes = new JPanel();
		GroupLayout gl_pnPrincipal = new GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addComponent(pnTitulo, GroupLayout.DEFAULT_SIZE, 759, Short.MAX_VALUE)
				.addComponent(pnBotoes, GroupLayout.DEFAULT_SIZE, 759, Short.MAX_VALUE)
				.addComponent(pnPosicaoCaixa, GroupLayout.DEFAULT_SIZE, 759, Short.MAX_VALUE)
				.addComponent(pnDadosAbertura, GroupLayout.DEFAULT_SIZE, 759, Short.MAX_VALUE)
				.addComponent(pnDadosFechamento, GroupLayout.DEFAULT_SIZE, 759, Short.MAX_VALUE)
				.addComponent(pnInformacoesCaixa, GroupLayout.DEFAULT_SIZE, 759, Short.MAX_VALUE)
		);
		gl_pnPrincipal.setVerticalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addComponent(pnTitulo, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnInformacoesCaixa, GroupLayout.PREFERRED_SIZE, 95, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnDadosAbertura, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnDadosFechamento, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnPosicaoCaixa, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnBotoes, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE))
		);
		
		JButton btnFecharCaixa = new JButton("Fechar Caixa");
		btnFecharCaixa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				fecharCaixa();
			}
		});
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		GroupLayout gl_pnBotoes = new GroupLayout(pnBotoes);
		gl_pnBotoes.setHorizontalGroup(
			gl_pnBotoes.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_pnBotoes.createSequentialGroup()
					.addContainerGap()
					.addComponent(btnCancelar, GroupLayout.PREFERRED_SIZE, 108, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED, 513, Short.MAX_VALUE)
					.addComponent(btnFecharCaixa, GroupLayout.PREFERRED_SIZE, 118, GroupLayout.PREFERRED_SIZE)
					.addContainerGap())
		);
		gl_pnBotoes.setVerticalGroup(
			gl_pnBotoes.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_pnBotoes.createSequentialGroup()
					.addContainerGap(31, Short.MAX_VALUE)
					.addGroup(gl_pnBotoes.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnFecharCaixa)
						.addComponent(btnCancelar))
					.addContainerGap())
		);
		pnBotoes.setLayout(gl_pnBotoes);
		
		JScrollPane scrollPane = new JScrollPane();
		GroupLayout gl_pnPosicaoCaixa = new GroupLayout(pnPosicaoCaixa);
		gl_pnPosicaoCaixa.setHorizontalGroup(
			gl_pnPosicaoCaixa.createParallelGroup(Alignment.LEADING)
				.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 755, Short.MAX_VALUE)
		);
		gl_pnPosicaoCaixa.setVerticalGroup(
			gl_pnPosicaoCaixa.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPosicaoCaixa.createSequentialGroup()
					.addGap(2)
					.addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE))
		);
		
		tblDadosCaixa = new JTable();
		tblDadosCaixa.setBorder(new javax.swing.border.MatteBorder(null));
		tblDadosCaixa.setModel(new javax.swing.table.DefaultTableModel(new Object[][] { { null, null, null } },
						new String[] { "Descrição","Valor", "Observação" }));
		
		scrollPane.setViewportView(tblDadosCaixa);
		pnPosicaoCaixa.setLayout(gl_pnPosicaoCaixa);
		
		JLabel lblNumero = new JLabel("Número");
		
		txtNumero = new JTextField();
		txtNumero.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtNumero.setEnabled(false);
		txtNumero.setEditable(false);
		txtNumero.setColumns(10);
		
		JLabel lblTerminal = new JLabel("Terminal");
		
		txtTerminal = new JTextField();
		txtTerminal.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtTerminal.setEnabled(false);
		txtTerminal.setEditable(false);
		txtTerminal.setColumns(10);
		
		JLabel lblAtendente = new JLabel("Atendente");
		
		txtAtendente = new JTextField();
		txtAtendente.setFont(new Font("Tahoma", Font.BOLD, 12));
		txtAtendente.setEnabled(false);
		txtAtendente.setEditable(false);
		txtAtendente.setColumns(10);
		GroupLayout gl_pnInformacoesCaixa = new GroupLayout(pnInformacoesCaixa);
		gl_pnInformacoesCaixa.setHorizontalGroup(
			gl_pnInformacoesCaixa.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnInformacoesCaixa.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnInformacoesCaixa.createParallelGroup(Alignment.LEADING)
						.addComponent(lblNumero)
						.addComponent(txtNumero, GroupLayout.PREFERRED_SIZE, 63, GroupLayout.PREFERRED_SIZE))
					.addGap(40)
					.addGroup(gl_pnInformacoesCaixa.createParallelGroup(Alignment.LEADING)
						.addComponent(lblTerminal, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtTerminal, GroupLayout.PREFERRED_SIZE, 157, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED, 263, Short.MAX_VALUE)
					.addGroup(gl_pnInformacoesCaixa.createParallelGroup(Alignment.LEADING)
						.addComponent(lblAtendente, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtAtendente, GroupLayout.PREFERRED_SIZE, 204, GroupLayout.PREFERRED_SIZE))
					.addContainerGap())
		);
		gl_pnInformacoesCaixa.setVerticalGroup(
			gl_pnInformacoesCaixa.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnInformacoesCaixa.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnInformacoesCaixa.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnInformacoesCaixa.createSequentialGroup()
							.addComponent(lblNumero)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(txtNumero, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_pnInformacoesCaixa.createSequentialGroup()
							.addComponent(lblTerminal)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(txtTerminal, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_pnInformacoesCaixa.createSequentialGroup()
							.addComponent(lblAtendente)
							.addPreferredGap(ComponentPlacement.RELATED)
							.addComponent(txtAtendente, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(20, Short.MAX_VALUE))
		);
		pnInformacoesCaixa.setLayout(gl_pnInformacoesCaixa);
		
		JLabel lblFechamentoCaixa = new JLabel();
		lblFechamentoCaixa.setText("Fechamento de Caixa");
		lblFechamentoCaixa.setHorizontalAlignment(SwingConstants.CENTER);
		lblFechamentoCaixa.setForeground(Color.BLACK);
		lblFechamentoCaixa.setFont(new Font("Arial Black", Font.PLAIN, 30));
		GroupLayout gl_pnTitulo = new GroupLayout(pnTitulo);
		gl_pnTitulo.setHorizontalGroup(
			gl_pnTitulo.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnTitulo.createSequentialGroup()
					.addGap(151)
					.addComponent(lblFechamentoCaixa, GroupLayout.PREFERRED_SIZE, 398, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(200, Short.MAX_VALUE))
		);
		gl_pnTitulo.setVerticalGroup(
			gl_pnTitulo.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnTitulo.createSequentialGroup()
					.addComponent(lblFechamentoCaixa, GroupLayout.PREFERRED_SIZE, 32, Short.MAX_VALUE)
					.addGap(4))
		);
		pnTitulo.setLayout(gl_pnTitulo);
		pnPrincipal.setLayout(gl_pnPrincipal);
		getContentPane().setLayout(groupLayout);
	}

	protected void fecharCaixa() {
		CaixaController caixaController = new CaixaController();
		
		Status status = getCaixa().getStatus();
		status.setId(2);
		getCaixa().setStatus(status);
		getCaixa().setDataHoraFechamento(new Date());
		
		try {
			caixaController.salvar(getCaixa());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		dispose();
		getTelaInicial().dispose();
	}

	public TelaInicial getTelaInicial() {
		return telaInicial;
	}

	public void setTelaInicial(TelaInicial telaInicial) {
		this.telaInicial = telaInicial;
	}

	public Caixa getCaixa() {
		return caixa;
	}

	public void setCaixa(Caixa caixa) {
		this.caixa = caixa;
	}
}
