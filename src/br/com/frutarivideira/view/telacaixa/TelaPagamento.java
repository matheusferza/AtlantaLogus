package br.com.frutarivideira.view.telacaixa;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EtchedBorder;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;

import br.com.frutarivideira.controller.FormaPagamentoController;
import br.com.frutarivideira.model.FormaPagamento;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.util.TrocoDinheiro;
import br.com.frutarivideira.util.UITheme;

public class TelaPagamento extends JFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField txtValorInformado;
	private JPanel pnPrincipal;
	private JPanel pnFormaPagamento;
	private JPanel pnDadosValorPago;
	private JPanel pnBotoes;
	private JLabel lblInformeValor;
	private JLabel lblTroco;
	private JLabel lblValorTroco;
	private JButton btnFinalizarVenda;
	private JButton btnCancelar;
	private JRadioButton rdbtnDinheiro;
	private JRadioButton rdbtnCartaoCredito;
	private JRadioButton rdbtnCartaoDebito;
	private JRadioButton rdbtnPIX;
	private ButtonGroup bGroup;
	private TelaInicial telaInicial;
	private JLabel lblTotalCompra;
	private JLabel lblValorTotalCompra;
	private FormaPagamentoController fPagamentoController;
	private List<FormaPagamento> listaFormaPagamento;
	private FormaPagamento formaPagamento;
	
	private BigDecimal troco;
	private ActionListener sliceActionListener;
	private static BigDecimal valor_t = new BigDecimal("0.00");

	public TelaPagamento() {
		setResizable(false);
		initialize();
	}
	
	public TelaPagamento(TelaInicial pTelaInicial, String pValorTotalCompra) {
		initialize();
		this.telaInicial = pTelaInicial;
		this.lblValorTotalCompra.setText(pValorTotalCompra);
	}

	private void initialize() {
		UITheme.install();
		setBounds(400, 0, 625, 425);
		setTitle(AppInfo.APP_NAME + " - Pagamento");
		Image iconeTitulo = Toolkit.getDefaultToolkit().getImage(getClass().getClassLoader().getResource(AppInfo.WINDOW_ICON));
		setIconImage(iconeTitulo);
		UITheme.styleFrame(this);
		
		pnPrincipal = new JPanel();
		pnFormaPagamento = new JPanel();
		pnDadosValorPago = new JPanel();		
		pnBotoes = new JPanel();
		
		lblInformeValor = new JLabel("Informe o Valor");
		lblTroco = new JLabel("Troco:");
		lblValorTroco = new JLabel("0,00");
		UITheme.styleLabel(lblInformeValor);
		UITheme.styleLabel(lblTroco);
		lblValorTroco.setForeground(UITheme.PRIMARY_DARK);

		btnFinalizarVenda = new JButton("Finalizar Venda");		
		btnCancelar = new JButton("Cancelar");
		UITheme.stylePrimaryButton(btnFinalizarVenda);
		UITheme.styleSecondaryButton(btnCancelar);
		
		rdbtnDinheiro = new JRadioButton("Dinheiro");
		rdbtnCartaoCredito = new JRadioButton("Cartão de Crédito");
		rdbtnCartaoDebito = new JRadioButton("Cartão Débito");
		rdbtnPIX = new JRadioButton("PIX");
		rdbtnDinheiro.setBackground(UITheme.SURFACE);
		rdbtnCartaoCredito.setBackground(UITheme.SURFACE);
		rdbtnCartaoDebito.setBackground(UITheme.SURFACE);
		rdbtnPIX.setBackground(UITheme.SURFACE);
		
		bGroup = new ButtonGroup();
		
	    sliceActionListener = new ActionListener() {
	        public void actionPerformed(ActionEvent actionEvent) {
				if (!rdbtnDinheiro.isSelected()) {
					txtValorInformado.setEnabled(false);
				} else {
					txtValorInformado.setEnabled(true);
				}
	        }
	      };
		
		bGroup.add(rdbtnDinheiro);
		bGroup.add(rdbtnCartaoCredito);
		bGroup.add(rdbtnCartaoDebito);
		bGroup.add(rdbtnPIX);
			      
		rdbtnDinheiro.addActionListener(sliceActionListener);
		rdbtnCartaoCredito.addActionListener(sliceActionListener);
		rdbtnCartaoDebito.addActionListener(sliceActionListener);
		rdbtnPIX.addActionListener(sliceActionListener);
		
		formaPagamento = new FormaPagamento();
		
		txtValorInformado = new JTextField();
		UITheme.styleInput(txtValorInformado);
		txtValorInformado.setColumns(10);
		lblTroco.setFont(UITheme.SUBTITLE_FONT);		
		lblValorTroco.setFont(UITheme.DISPLAY_FONT);
		
		fPagamentoController = new FormaPagamentoController();
		try {
			listaFormaPagamento = fPagamentoController.listar();
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println(e.getCause());
			System.out.println(e.getMessage());
		}
		
		txtValorInformado.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				txtValorInformadoActionPerformed(evt);
			}
		});
		
		UITheme.styleCard(pnPrincipal);
		
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, 612, Short.MAX_VALUE)
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.LEADING)
				.addComponent(pnPrincipal, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
		);
		
		pnFormaPagamento.setBackground(UITheme.SURFACE);
		pnFormaPagamento.setBorder(new TitledBorder(null, "Forma de Pagamento", TitledBorder.LEADING, TitledBorder.ABOVE_TOP, UITheme.BODY_BOLD_FONT, UITheme.TEXT));

		pnDadosValorPago.setBackground(UITheme.SURFACE);
		pnDadosValorPago.setBorder(new TitledBorder(null, "Valor Pago Pelo Cliente", TitledBorder.LEADING, TitledBorder.ABOVE_TOP, UITheme.BODY_BOLD_FONT, UITheme.TEXT));

		pnBotoes.setBackground(UITheme.SURFACE);
		pnBotoes.setBorder(new MatteBorder(1, 0, 0, 0, UITheme.BORDER));
		GroupLayout gl_pnPrincipal = new GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addComponent(pnFormaPagamento, GroupLayout.DEFAULT_SIZE, 582, Short.MAX_VALUE)
				.addComponent(pnBotoes, GroupLayout.DEFAULT_SIZE, 582, Short.MAX_VALUE)
				.addComponent(pnDadosValorPago, GroupLayout.DEFAULT_SIZE, 582, Short.MAX_VALUE)
		);
		gl_pnPrincipal.setVerticalGroup(
			gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
					.addComponent(pnFormaPagamento, GroupLayout.PREFERRED_SIZE, 60, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnDadosValorPago, GroupLayout.PREFERRED_SIZE, 222, GroupLayout.PREFERRED_SIZE)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(pnBotoes, GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE))
		);
		
		lblTotalCompra = new JLabel("Total Compra:");
		lblTotalCompra.setFont(UITheme.SUBTITLE_FONT);
		lblTotalCompra.setForeground(UITheme.MUTED);
		
		lblValorTotalCompra = new JLabel("0,00");
		lblValorTotalCompra.setFont(UITheme.DISPLAY_FONT);
		lblValorTotalCompra.setForeground(UITheme.PRIMARY_DARK);

		GroupLayout gl_pnDadosValorPago = new GroupLayout(pnDadosValorPago);
		gl_pnDadosValorPago.setHorizontalGroup(
			gl_pnDadosValorPago.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnDadosValorPago.createSequentialGroup()
					.addContainerGap()
					.addGroup(gl_pnDadosValorPago.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_pnDadosValorPago.createSequentialGroup()
							.addGroup(gl_pnDadosValorPago.createParallelGroup(Alignment.LEADING)
								.addComponent(lblInformeValor)
								.addComponent(txtValorInformado, GroupLayout.PREFERRED_SIZE, 220, GroupLayout.PREFERRED_SIZE))
							.addContainerGap())
						.addGroup(gl_pnDadosValorPago.createSequentialGroup()
							.addComponent(lblTotalCompra, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addPreferredGap(ComponentPlacement.UNRELATED)
							.addComponent(lblValorTotalCompra, GroupLayout.PREFERRED_SIZE, 99, GroupLayout.PREFERRED_SIZE)
							.addGap(233))
						.addGroup(gl_pnDadosValorPago.createSequentialGroup()
							.addComponent(lblTroco)
							.addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
							.addComponent(lblValorTroco, GroupLayout.PREFERRED_SIZE, 99, GroupLayout.PREFERRED_SIZE)
							.addGap(340))))
		);
		gl_pnDadosValorPago.setVerticalGroup(
			gl_pnDadosValorPago.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnDadosValorPago.createSequentialGroup()
					.addGap(8)
					.addGroup(gl_pnDadosValorPago.createParallelGroup(Alignment.LEADING)
						.addComponent(lblValorTotalCompra, GroupLayout.PREFERRED_SIZE, 43, GroupLayout.PREFERRED_SIZE)
						.addComponent(lblTotalCompra, GroupLayout.PREFERRED_SIZE, 43, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addComponent(lblInformeValor)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(txtValorInformado, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
					.addGap(18)
					.addGroup(gl_pnDadosValorPago.createParallelGroup(Alignment.BASELINE)
						.addComponent(lblValorTroco)
						.addComponent(lblTroco))
					.addGap(34))
		);
		pnDadosValorPago.setLayout(gl_pnDadosValorPago);
		
		btnFinalizarVenda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finalizaVenda();
			}
		});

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
					.addComponent(btnCancelar)
					.addPreferredGap(ComponentPlacement.RELATED, 366, Short.MAX_VALUE)
					.addComponent(btnFinalizarVenda)
					.addContainerGap())
		);
		gl_pnBotoes.setVerticalGroup(
			gl_pnBotoes.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_pnBotoes.createSequentialGroup()
					.addContainerGap(28, Short.MAX_VALUE)
					.addGroup(gl_pnBotoes.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnFinalizarVenda)
						.addComponent(btnCancelar))
					.addGap(20))
		);
		pnBotoes.setLayout(gl_pnBotoes);

		GroupLayout gl_pnFormaPagamento = new GroupLayout(pnFormaPagamento);
		gl_pnFormaPagamento.setHorizontalGroup(
			gl_pnFormaPagamento.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnFormaPagamento.createSequentialGroup()
					.addComponent(rdbtnDinheiro)
					.addGap(73)
					.addComponent(rdbtnCartaoCredito)
					.addPreferredGap(ComponentPlacement.RELATED, 74, Short.MAX_VALUE)
					.addComponent(rdbtnCartaoDebito)
					.addGap(87)
					.addComponent(rdbtnPIX)
					.addGap(26))
		);
		gl_pnFormaPagamento.setVerticalGroup(
			gl_pnFormaPagamento.createParallelGroup(Alignment.LEADING)
				.addGroup(Alignment.TRAILING, gl_pnFormaPagamento.createSequentialGroup()
					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
					.addGroup(gl_pnFormaPagamento.createParallelGroup(Alignment.BASELINE)
						.addComponent(rdbtnDinheiro)
						.addComponent(rdbtnPIX)
						.addComponent(rdbtnCartaoDebito)
						.addComponent(rdbtnCartaoCredito))
					.addContainerGap())
		);
		pnFormaPagamento.setLayout(gl_pnFormaPagamento);
		pnPrincipal.setLayout(gl_pnPrincipal);
		getContentPane().setLayout(groupLayout);
	}
	
	public TelaInicial getTelaInicial() {
		return telaInicial;
	}

	public void setTelaInicial(TelaInicial telaInicial) {
		this.telaInicial = telaInicial;
	}

	public List<FormaPagamento> getListaFormaPagamento() {
		return listaFormaPagamento;
	}

	public void setListaFormaPagamento(List<FormaPagamento> listaFormaPagamento) {
		this.listaFormaPagamento = listaFormaPagamento;
	}
	
	public FormaPagamento getFormaPagamento() {
		return formaPagamento;
	}

	public void setFormaPagamento(FormaPagamento formaPagamento) {
		this.formaPagamento = formaPagamento;
	}

	public static BigDecimal passaValorRestante() {
		return valor_t;
	}
	
	private void txtValorInformadoActionPerformed(java.awt.event.ActionEvent evt) {
		String valor_passado;
		BigDecimal valor_total;
		BigDecimal valor_passadoF;
		// float troco;

		valor_passado = txtValorInformado.getText();
		if (passaValorRestante().compareTo(new BigDecimal("0.00")) == 0) {
			valor_total = getTelaInicial().getVenda().getTotalVenda();
		} else {
			valor_total = passaValorRestante();
		}
		valor_passadoF = new BigDecimal(valor_passado);
		troco = TrocoDinheiro.Troco(valor_total, valor_passadoF);
		if ((troco.compareTo(new BigDecimal("0.00")) == 0) && rdbtnDinheiro.isSelected()) {
			Object[] options = { "Confirmar" };
			switch (JOptionPane.showOptionDialog(null, "Está faltando dinheiro", "Informação",
					JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE, null, options, options[0])) {
			case 0:
				//ExecutaMetodo(String.valueOf(troco));
				this.dispose();
				break;
			}
		} else {
			String value = String.format("%1$.02f", troco);
			lblValorTroco.setText(value);
		}
	}
	
	protected void finalizaVenda() {
		if (rdbtnDinheiro.isSelected() || rdbtnCartaoCredito.isSelected() || rdbtnCartaoDebito.isSelected() || rdbtnPIX.isSelected()) {
			if ((txtValorInformado.getText().equals("") || troco.compareTo(new BigDecimal("0.00")) == 0)  && rdbtnDinheiro.isSelected()) {
				JOptionPane.showMessageDialog(null, "Está faltando dinheiro");
			} else {
				if (rdbtnDinheiro.isSelected()) {
					setFormaPagamento(listaFormaPagamento.get(0));
				} else if (rdbtnCartaoCredito.isSelected()) {
					setFormaPagamento(listaFormaPagamento.get(1));
				} else if (rdbtnCartaoDebito.isSelected()) {
					setFormaPagamento(listaFormaPagamento.get(2));
				} else if (rdbtnPIX.isSelected()) {
					setFormaPagamento(listaFormaPagamento.get(3));
				}
				dispose();
				getTelaInicial().atualizaCaixa(getFormaPagamento());
			}
		} else {
			getMensagem("Selecione a Forma de Pagamento");
		}
	}

	private void getMensagem(String mensagem) {
		JOptionPane oPane = new JOptionPane(mensagem);
		
		JDialog dialog = oPane.createDialog(oPane, mensagem);
		dialog.setModal(true);
		dialog.setVisible(true);
	}
}
