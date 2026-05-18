package br.com.frutarivideira.view.telacaixa;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.border.TitledBorder;

import br.com.frutarivideira.controller.DescricaoCaixaController;
import br.com.frutarivideira.model.DescricaoCaixa;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.util.DescricaoCaixaCellRenderer;
import br.com.frutarivideira.util.UITheme;
import br.com.frutarivideira.view.tablemodel.DescricaoCaixaComboModel;

public class TelaAberturaCaixa extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private TelaInicial telaInicial;
	//private TelaGerente telaGerente;

	private JPanel pnPrincipal;
	private JPanel pnTitulo;
	private JPanel pnDadosAberturaCaixa;
	private JPanel panel;

	private JLabel lblAberturaCaixa;
	private JLabel lblCaixa;
	private JLabel lblOperador;
	private JLabel lblSupervisor;
	private JLabel lblSenhaSupervisor;
	private JLabel lblTroco;
	private JLabel lblDataHora;

	private JComboBox<Object> cbCaixa;
	private JTextField txtOperador;
	private JTextField txtSupervisor;
	private JPasswordField passSupervisor;
	private JTextField txtTroco;
	private JTextField txtDataHora;

	private JButton btnAbrirCaixa;
	private JButton btnCancelar;

	private Funcionario funcionario;

	private DescricaoCaixaComboModel modelCaixa;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaAberturaCaixa window = new TelaAberturaCaixa();
					window.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TelaAberturaCaixa(Funcionario pFuncionario) {
		this.funcionario = pFuncionario;
		initialize();
		txtOperador.setText(this.getFuncionario().getUsuario().getUsuario());
		if (this.getFuncionario().getCargo().getId() == 1) {
			txtSupervisor.setText(this.getFuncionario().getUsuario().getUsuario());
			passSupervisor.setText(this.getFuncionario().getUsuario().getSenha());
		}
	}

	/**
	 * Create the application.
	 */
	public TelaAberturaCaixa() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		UITheme.install();
		setBounds(400, 0, 713, 350);
		setTitle(AppInfo.APP_NAME + " - Abertura de Caixa");
		Image iconeTitulo = Toolkit.getDefaultToolkit().getImage(getClass().getClassLoader().getResource(AppInfo.WINDOW_ICON));
		setIconImage(iconeTitulo);
		UITheme.styleFrame(this);

		pnPrincipal = new JPanel();
		pnTitulo = new JPanel();
		pnDadosAberturaCaixa = new JPanel();
		panel = new JPanel();

		lblAberturaCaixa = new JLabel();
		lblCaixa = new JLabel("Caixa");
		lblOperador = new JLabel("Operador");
		lblSupervisor = new JLabel("Supervisor");
		lblSenhaSupervisor = new JLabel("Senha");
		lblTroco = new JLabel("Troco");
		lblDataHora = new JLabel("Data/Hora de Abertura");

		cbCaixa = new JComboBox<Object>();
		txtOperador = new JTextField();
		txtSupervisor = new JTextField();
		txtSupervisor.setColumns(10);
		passSupervisor = new JPasswordField();
		txtDataHora = new JTextField();
		txtDataHora.setEditable(false);
		txtTroco = new JTextField();
		txtTroco.setText("0.00");

		btnAbrirCaixa = new JButton("Abrir Caixa");
		btnCancelar = new JButton("Cancelar");
		UITheme.stylePrimaryButton(btnAbrirCaixa);
		UITheme.styleSecondaryButton(btnCancelar);
		
		DescricaoCaixaController descricaoCaixaController = new DescricaoCaixaController();
		List<DescricaoCaixa> listaDescricaoCaixa = null;
		try {
			listaDescricaoCaixa = descricaoCaixaController.listar();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		modelCaixa = new DescricaoCaixaComboModel(listaDescricaoCaixa);
		
		cbCaixa.setModel(modelCaixa);
		cbCaixa.setRenderer(new DescricaoCaixaCellRenderer());
		
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		txtDataHora.setText(dateFormat.format(new Date()));
		
		pnPrincipal.setBackground(UITheme.BACKGROUND);
		pnTitulo.setBackground(UITheme.SURFACE);
		pnTitulo.setBorder(new MatteBorder(0, 0, 1, 0, UITheme.BORDER));

		lblAberturaCaixa.setText("Abertura de Caixa");
		lblAberturaCaixa.setHorizontalAlignment(SwingConstants.CENTER);
		lblAberturaCaixa.setForeground(UITheme.PRIMARY_DARK);
		lblAberturaCaixa.setFont(UITheme.TITLE_FONT);
		GroupLayout gl_pnTitulo = new GroupLayout(pnTitulo);
		gl_pnTitulo.setHorizontalGroup(gl_pnTitulo.createParallelGroup(Alignment.LEADING)
				.addGap(0, 759, Short.MAX_VALUE)
				.addGroup(gl_pnTitulo.createSequentialGroup().addGap(151)
						.addComponent(lblAberturaCaixa, GroupLayout.PREFERRED_SIZE, 398, GroupLayout.PREFERRED_SIZE)
						.addContainerGap(210, Short.MAX_VALUE)));
		gl_pnTitulo.setVerticalGroup(gl_pnTitulo.createParallelGroup(Alignment.LEADING).addGap(0, 36, Short.MAX_VALUE)
				.addGroup(gl_pnTitulo.createSequentialGroup()
						.addComponent(lblAberturaCaixa, GroupLayout.PREFERRED_SIZE, 32, Short.MAX_VALUE).addGap(4)));
		pnTitulo.setLayout(gl_pnTitulo);

		UITheme.styleCard(pnDadosAberturaCaixa);
		pnDadosAberturaCaixa.setBorder(
				new TitledBorder(null, "Dados Abertura de Caixa", TitledBorder.LEADING, TitledBorder.TOP, UITheme.BODY_BOLD_FONT, UITheme.TEXT));
		GroupLayout gl_pnPrincipal = new GroupLayout(pnPrincipal);
		gl_pnPrincipal.setHorizontalGroup(gl_pnPrincipal.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_pnPrincipal.createSequentialGroup().addContainerGap()
						.addGroup(gl_pnPrincipal.createParallelGroup(Alignment.TRAILING)
								.addComponent(pnDadosAberturaCaixa, Alignment.LEADING, GroupLayout.DEFAULT_SIZE,
										GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(pnTitulo, Alignment.LEADING, GroupLayout.PREFERRED_SIZE, 675,
										GroupLayout.PREFERRED_SIZE)
								.addComponent(panel, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 676, Short.MAX_VALUE))
						.addContainerGap()));
		gl_pnPrincipal.setVerticalGroup(gl_pnPrincipal.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnPrincipal.createSequentialGroup()
						.addComponent(pnTitulo, GroupLayout.PREFERRED_SIZE, 36, GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.UNRELATED)
						.addComponent(pnDadosAberturaCaixa, GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE)
						.addPreferredGap(ComponentPlacement.UNRELATED)
						.addComponent(panel, GroupLayout.PREFERRED_SIZE, 44, GroupLayout.PREFERRED_SIZE)
						.addContainerGap()));

		btnAbrirCaixa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrirCaixa();
			}
		});

		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

			}
		});
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(gl_panel.createParallelGroup(Alignment.LEADING).addGroup(Alignment.TRAILING,
				gl_panel.createSequentialGroup().addContainerGap().addComponent(btnCancelar)
						.addPreferredGap(ComponentPlacement.RELATED, 482, Short.MAX_VALUE).addComponent(btnAbrirCaixa)
						.addContainerGap()));
		gl_panel.setVerticalGroup(gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup().addContainerGap().addGroup(gl_panel
						.createParallelGroup(Alignment.BASELINE).addComponent(btnAbrirCaixa).addComponent(btnCancelar))
						.addContainerGap(26, Short.MAX_VALUE)));
		panel.setBackground(UITheme.BACKGROUND);
		panel.setLayout(gl_panel);

		//txtCaixa.setColumns(10);
		txtOperador.setColumns(10);
		txtTroco.setColumns(10);
		txtDataHora.setColumns(10);
		UITheme.styleInput(txtOperador);
		UITheme.styleInput(txtSupervisor);
		UITheme.styleInput(passSupervisor);
		UITheme.styleInput(txtTroco);
		UITheme.styleInput(txtDataHora);

		GroupLayout gl_pnDadosAberturaCaixa = new GroupLayout(pnDadosAberturaCaixa);
		gl_pnDadosAberturaCaixa
				.setHorizontalGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.LEADING)
						.addGroup(Alignment.TRAILING, gl_pnDadosAberturaCaixa.createSequentialGroup().addContainerGap()
								.addGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.TRAILING, false)
										.addComponent(txtSupervisor, Alignment.LEADING)
										.addComponent(lblSupervisor, Alignment.LEADING, GroupLayout.DEFAULT_SIZE,
												GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(cbCaixa, Alignment.LEADING).addComponent(lblCaixa,
												Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE))
								.addGap(53)
								.addGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.LEADING)
										.addComponent(lblSenhaSupervisor, GroupLayout.DEFAULT_SIZE, 274, Short.MAX_VALUE)
										.addComponent(lblOperador, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 274,
												Short.MAX_VALUE)
										.addComponent(txtOperador, GroupLayout.PREFERRED_SIZE, 264,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(passSupervisor, GroupLayout.PREFERRED_SIZE, 262,
												GroupLayout.PREFERRED_SIZE))
								.addGap(18)
								.addGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.LEADING)
										.addComponent(lblDataHora)
										.addGroup(Alignment.TRAILING, gl_pnDadosAberturaCaixa
												.createParallelGroup(Alignment.LEADING)
												.addComponent(txtDataHora, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE,
														164, Short.MAX_VALUE)
												.addComponent(txtTroco, GroupLayout.DEFAULT_SIZE, 164, Short.MAX_VALUE)
												.addComponent(lblTroco)))
								.addContainerGap()));
		gl_pnDadosAberturaCaixa.setVerticalGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_pnDadosAberturaCaixa.createSequentialGroup().addComponent(lblDataHora)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addComponent(txtDataHora, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
								GroupLayout.PREFERRED_SIZE)
						.addPreferredGap(ComponentPlacement.RELATED)
						.addGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.TRAILING)
								.addGroup(gl_pnDadosAberturaCaixa.createSequentialGroup().addComponent(lblOperador)
										.addPreferredGap(ComponentPlacement.RELATED).addComponent(txtOperador,
												GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
												GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_pnDadosAberturaCaixa.createSequentialGroup().addComponent(lblCaixa)
										.addPreferredGap(ComponentPlacement.RELATED).addComponent(cbCaixa,
												GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
												GroupLayout.PREFERRED_SIZE)))
						.addGap(18)
						.addGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblSupervisor).addComponent(lblSenhaSupervisor).addComponent(lblTroco))
						.addPreferredGap(ComponentPlacement.RELATED)
						.addGroup(gl_pnDadosAberturaCaixa.createParallelGroup(Alignment.BASELINE)
								.addComponent(txtSupervisor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE)
								.addComponent(passSupervisor, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE)
								.addComponent(txtTroco, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE))
						.addContainerGap(32, Short.MAX_VALUE)));
		pnDadosAberturaCaixa.setLayout(gl_pnDadosAberturaCaixa);
		pnPrincipal.setLayout(gl_pnPrincipal);
		GroupLayout groupLayout = new GroupLayout(getContentPane());
		groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(Alignment.LEADING)
				.addGroup(groupLayout.createSequentialGroup()
						.addComponent(pnPrincipal, GroupLayout.PREFERRED_SIZE, 696, GroupLayout.PREFERRED_SIZE)
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		groupLayout.setVerticalGroup(groupLayout.createParallelGroup(Alignment.LEADING).addComponent(pnPrincipal,
				GroupLayout.DEFAULT_SIZE, 311, Short.MAX_VALUE));
		getContentPane().setLayout(groupLayout);
	}

	protected void abrirCaixa() {
			String troco = txtTroco.getText().trim().replace(",", ".");
			try {
				new BigDecimal(troco);
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(this, "Informe um valor de troco válido. Exemplo: 0.00");
				txtTroco.requestFocus();
				return;
			}
//		int idCargo = this.getFuncionario().getCargo().getId();

//		if (idCargo == 1) {
//			if (telaInicial == null) {
//				telaGerente = new TelaGerente(this.funcionario, txtTroco.getText());
//				telaGerente.setVisible(true);
//			}
//			dispose();
//		} else if (idCargo == 2) {
			if (telaInicial == null) {
				telaInicial = new TelaInicial(this.funcionario, troco);
				telaInicial.setVisible(true);
			}
			dispose();
//		}
	}

	public Funcionario getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(Funcionario funcionario) {
		this.funcionario = funcionario;
	}
}
