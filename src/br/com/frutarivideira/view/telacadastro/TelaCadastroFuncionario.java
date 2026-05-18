package br.com.frutarivideira.view.telacadastro;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

import br.com.frutarivideira.controller.FuncionarioController;
import br.com.frutarivideira.enums.CargoEnum;
import br.com.frutarivideira.enums.SexoEnum;
import br.com.frutarivideira.model.Cargo;
import br.com.frutarivideira.model.Endereco;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.model.Sexo;
import br.com.frutarivideira.model.Usuario;
import br.com.frutarivideira.util.CargoCellRenderer;
import br.com.frutarivideira.util.SexoCellRenderer;
import br.com.frutarivideira.view.tablemodel.CargoComboModel;
import br.com.frutarivideira.view.tablemodel.SexoComboModel;

public class TelaCadastroFuncionario extends javax.swing.JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private JButton btnCadastrar;
	private JButton btnCancelar;
	private JButton btnLimpar;

	private JLabel lblDataNascimento;
	private JLabel lblCPF;
	private JLabel lblRG;
	private JLabel lblSexo;
	private JLabel CadFunc;
	private JLabel lblCargo;
	private JLabel lblNomeCompleto;
	private JLabel lblUsuario;
	private JLabel lblSenha;
	private JLabel lblConfirmaSenha;
	private JLabel lblRua;
	private JLabel lblNumero;
	private JLabel lblBairro;
	private JLabel lblCEP;
	private JLabel lblCidade;
	private JLabel lblEstado;
	private JCheckBox checkSenha;

	private JPanel panelDadosPessoais;
	private JPanel panelEndereco;
	private JPanel panelDadosLogin;
	private JPanel panelBotoes;
	private JPanel panelTitulo;

	private JComboBox<Object> cbCargo;
	private JComboBox<Object> cbSexo;

	private JTextField txtNome;
	private JTextField txtDataNascimento;
	private JTextField txtCPF;
	private JTextField txtCidade;
	private JTextField txtEstado;
	private JPasswordField txtSenha;
	private JTextField txtConfirmaSenha;
	private JTextField txtUsuario;
	private JTextField txtRua;
	private JTextField txtBairro;
	private JTextField txtCEP;
	private JTextField txtRG;
	private JTextField txtNumero;

	private DateFormat df = new SimpleDateFormat("dd/MM/yyyy");

	private Funcionario funcionario;

	public TelaCadastroFuncionario() throws ClassNotFoundException {
		super("Cadastro de Funcionário");
		setAutoRequestFocus(false);
		initialize();
	}

	@SuppressWarnings("deprecation")
	public void cadastrarFuncionario() {
		try {
			if (txtNome.getText().isEmpty() || txtCPF.getText().isEmpty() || txtUsuario.getText().isEmpty()
					|| txtSenha.getText().isEmpty()) {
				JOptionPane.showMessageDialog(null, "Preencha todos os campos", null, JOptionPane.WARNING_MESSAGE);
			} else {
				FuncionarioController funcController = new FuncionarioController();
				//funcionario = new Funcionario();
				//EnderecoController endController = new EnderecoController();

				Cargo cargo = new Cargo();
				Cargo tempCargo = (Cargo) cbCargo.getSelectedItem();
				cargo.setId(tempCargo.getId());
				cargo.setDescricao(tempCargo.getDescricao());

				Sexo sexo = new Sexo();
				Sexo tempSexo = (Sexo) cbSexo.getSelectedItem();
				sexo.setId(tempSexo.getId());
				sexo.setDescricao(tempSexo.getDescricao());
				
				funcionario.setId(getFuncionario().getId());
				
				funcionario.setNome(txtNome.getText());

				SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

				Date dataNasc = (Date) dateFormat.parse(txtDataNascimento.getText());

				funcionario.setDataNascimento(dataNasc);
				funcionario.setRg(txtRG.getText());
				funcionario.setCpf(txtCPF.getText());

				Endereco endereco = new Endereco();
				
				endereco.setId(funcionario.getEndereco().getId());
				endereco.setRua(txtRua.getText());
				endereco.setNumeroCasa(Integer.parseInt(txtNumero.getText()));
				endereco.setBairro(txtBairro.getText());
				endereco.setCep(txtCEP.getText());
				endereco.setCidade(txtCidade.getText());
				endereco.setEstado(txtEstado.getText());

				//Endereco endTemp = endController.salvar(endereco);

				funcionario.setEndereco(endereco);

				Usuario usuario = new Usuario();
				usuario.setId(funcionario.getUsuario().getId());
				usuario.setUsuario(txtUsuario.getText());
				// char[] tempSenha = txtSenha.getPassword();
				usuario.setSenha(txtSenha.getText());

				funcionario.setSexo(sexo);
				funcionario.setCargo(cargo);
				funcionario.setUsuario(usuario);

				funcController.salvar(funcionario);
				limparCampos();
				JOptionPane.showMessageDialog(null, "Cadastrado com sucesso!", "Cadastrado com sucesso",
						JOptionPane.INFORMATION_MESSAGE);
			}
		} catch (Exception error) {
			System.out.println(error.getCause());
			System.out.println(error.getMessage());
			JOptionPane.showMessageDialog(null, error);
		}
	}

	public void editarFuncionario(Funcionario pFuncionario) {
		this.funcionario = pFuncionario;
		
		txtNome.setText(this.funcionario.getNome());
		txtDataNascimento.setText(df .format(this.funcionario.getDataNascimento()));
		txtCPF.setText(this.funcionario.getCpf());
		txtRG.setText(this.funcionario.getRg());

		txtRua.setText(this.funcionario.getEndereco().getRua());
		txtNumero.setText(String.valueOf(this.funcionario.getEndereco().getNumeroCasa()));
		txtCEP.setText(this.funcionario.getEndereco().getCep());
		
		txtBairro.setText(this.funcionario.getEndereco().getBairro());
		txtCidade.setText(this.funcionario.getEndereco().getCidade());
		txtEstado.setText(this.funcionario.getEndereco().getEstado());
		
		txtSenha.setText(this.funcionario.getUsuario().getSenha());
		//txtConfirmaSenha.setText(this.funcionario.getUsuario().getSenha());
		txtUsuario.setText(this.funcionario.getUsuario().getUsuario());
	}
	
	public void limparCampos() {
		txtNome.setText("");
		txtDataNascimento.setText("");
		txtCPF.setText("");
		txtCidade.setText("");
		txtEstado.setText("");
		txtSenha.setText("");
		txtConfirmaSenha.setText("");
		txtUsuario.setText("");
		txtRua.setText("");
		txtBairro.setText("");
		txtCEP.setText("");
		txtRG.setText("");
		txtNumero.setText("");
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		setResizable(false);
		setBounds(250, 160, 680, 530);
		
		funcionario = new Funcionario();
		funcionario.setCargo(new Cargo());
		funcionario.setUsuario(new Usuario());
		funcionario.setEndereco(new Endereco());
		
		panelDadosPessoais = new JPanel();
		panelEndereco = new JPanel();
		panelDadosLogin = new JPanel();
		panelBotoes = new JPanel();
		panelTitulo = new JPanel();

		btnCadastrar = new JButton();
		btnLimpar = new JButton();
		btnCancelar = new JButton();

		txtNome = new JTextField();
		txtDataNascimento = new JTextField();
		txtCPF = new JTextField();
		txtRG = new JTextField();
		txtUsuario = new JTextField();
		txtSenha = new JPasswordField();
		txtConfirmaSenha = new JTextField();

		txtRua = new JTextField();
		txtNumero = new JTextField();
		txtBairro = new JTextField();
		txtCEP = new JTextField();
		txtCidade = new JTextField();
		txtEstado = new JTextField();

		lblDataNascimento = new JLabel();
		lblNomeCompleto = new JLabel();
		lblCargo = new JLabel();
		lblCPF = new JLabel();
		lblRG = new JLabel();
		lblSexo = new JLabel();
		lblUsuario = new JLabel();
		lblSenha = new JLabel();
		lblConfirmaSenha = new JLabel();
		lblRua = new JLabel();
		lblNumero = new JLabel();
		lblBairro = new JLabel();
		lblCEP = new JLabel();
		lblCidade = new JLabel();
		lblEstado = new JLabel();
		CadFunc = new JLabel();
		CadFunc.setForeground(Color.BLACK);
		cbCargo = new JComboBox<Object>();
		cbSexo = new JComboBox<Object>();
		checkSenha = new JCheckBox();

		panelDadosPessoais.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(128, 128, 128)), "Dados Pessoais", TitledBorder.CENTER, TitledBorder.ABOVE_TOP, null, new Color(0, 0, 0)));
		
		lblNomeCompleto.setText("Nome Completo");
		lblNomeCompleto.setFont(new Font("Arial", Font.PLAIN, 12));

		lblDataNascimento.setText("Data Nascimento");
		lblDataNascimento.setFont(new Font("Arial", Font.PLAIN, 12));

		lblCPF.setText("CPF");
		lblCPF.setFont(new Font("Arial", Font.PLAIN, 12));

		lblRG.setText("RG");
		lblRG.setFont(new Font("Arial", Font.PLAIN, 12));

		lblSexo.setText("Sexo");
		lblSexo.setFont(new Font("Arial", Font.PLAIN, 12));

		lblCargo.setText("Cargo");
		lblCargo.setFont(new Font("Arial", Font.PLAIN, 12));
		
		CargoEnum[] listCargo = CargoEnum.getList();
		
//		CargoController cController = new CargoController();
//		List<Cargo> listCargo = null;
//		try {
//			listCargo = cController.listar();
//		} catch (SQLException e1) {
//			System.out.println(e1.getCause());
//			System.out.println(e1.getMessage());
//			e1.printStackTrace();
//		}
		CargoComboModel modelCargo = new CargoComboModel(listCargo);

		cbCargo.setModel(modelCargo);
		cbCargo.setRenderer(new CargoCellRenderer());

		SexoEnum[] listSexo = SexoEnum.getList();
		
//		SexoController cSexo = new SexoController();
//		List<Sexo> listSexo = null;
//		try {
//			listSexo = cSexo.listar();
//		} catch (SQLException e1) {
//			System.out.println(e1.getCause());
//			System.out.println(e1.getMessage());
//			e1.printStackTrace();
//		}
		SexoComboModel modelSexo = new SexoComboModel(listSexo);

		cbSexo.setModel(modelSexo);
		cbSexo.setRenderer(new SexoCellRenderer());

		GroupLayout gl_panelDadosPessoais = new GroupLayout(panelDadosPessoais);

		gl_panelDadosPessoais.setHorizontalGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelDadosPessoais.createSequentialGroup().addContainerGap().addGroup(gl_panelDadosPessoais
						.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panelDadosPessoais.createSequentialGroup()
								.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_panelDadosPessoais.createSequentialGroup()
												.addComponent(lblNomeCompleto, GroupLayout.PREFERRED_SIZE, 99,
														GroupLayout.PREFERRED_SIZE)
												.addGap(396))
										.addGroup(gl_panelDadosPessoais.createSequentialGroup()
												.addComponent(txtNome, GroupLayout.DEFAULT_SIZE, 489, Short.MAX_VALUE)
												.addPreferredGap(ComponentPlacement.RELATED)))
								.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
										.addComponent(lblDataNascimento, GroupLayout.PREFERRED_SIZE, 106,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtDataNascimento, GroupLayout.PREFERRED_SIZE, 140,
												GroupLayout.PREFERRED_SIZE))
								.addGap(28))
						.addGroup(gl_panelDadosPessoais.createSequentialGroup()
								.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
										.addComponent(lblCPF, GroupLayout.PREFERRED_SIZE, 24,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtCPF, GroupLayout.PREFERRED_SIZE, 138,
												GroupLayout.PREFERRED_SIZE))
								.addGap(18)
								.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_panelDadosPessoais.createSequentialGroup()
												.addComponent(txtRG, GroupLayout.PREFERRED_SIZE, 140,
														GroupLayout.PREFERRED_SIZE)
												.addGap(18)
												.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
														.addComponent(cbSexo, GroupLayout.PREFERRED_SIZE, 140,
																GroupLayout.PREFERRED_SIZE)
														.addComponent(lblSexo, GroupLayout.PREFERRED_SIZE, 34,
																GroupLayout.PREFERRED_SIZE))
												.addGap(18)
												.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
														.addComponent(lblCargo, GroupLayout.PREFERRED_SIZE, 34,
																GroupLayout.PREFERRED_SIZE)
														.addComponent(cbCargo, GroupLayout.PREFERRED_SIZE, 163,
																GroupLayout.PREFERRED_SIZE)))
										.addComponent(lblRG, GroupLayout.PREFERRED_SIZE, 34,
												GroupLayout.PREFERRED_SIZE))
								.addContainerGap(3, Short.MAX_VALUE)))));
		gl_panelDadosPessoais.setVerticalGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelDadosPessoais.createSequentialGroup()
						.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.BASELINE)
								.addComponent(lblDataNascimento).addComponent(lblNomeCompleto))
						.addPreferredGap(ComponentPlacement.RELATED)
						.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.TRAILING)
								.addComponent(txtDataNascimento, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE)
								.addComponent(txtNome, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
										GroupLayout.PREFERRED_SIZE))
						.addPreferredGap(ComponentPlacement.RELATED)
						.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.TRAILING)
										.addGroup(gl_panelDadosPessoais.createSequentialGroup().addComponent(lblCPF)
												.addPreferredGap(ComponentPlacement.RELATED)
												.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.BASELINE)
														.addComponent(txtCPF, GroupLayout.PREFERRED_SIZE,
																GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
														.addComponent(txtRG, GroupLayout.PREFERRED_SIZE,
																GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
												.addGap(3))
										.addGroup(gl_panelDadosPessoais.createSequentialGroup().addComponent(lblRG)
												.addGap(29)))
								.addGroup(gl_panelDadosPessoais.createSequentialGroup()
										.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.BASELINE)
												.addComponent(lblSexo).addComponent(lblCargo, GroupLayout.DEFAULT_SIZE,
														GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
										.addPreferredGap(ComponentPlacement.RELATED)
										.addGroup(gl_panelDadosPessoais.createParallelGroup(Alignment.BASELINE)
												.addComponent(cbSexo, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
												.addComponent(cbCargo, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		gl_panelDadosPessoais.setHonorsVisibility(false);
		panelDadosPessoais.setLayout(gl_panelDadosPessoais);

		panelEndereco.setBorder(
				new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(128, 128, 128)), "Endere\u00E7o", TitledBorder.CENTER, TitledBorder.ABOVE_TOP, null, new Color(0, 0, 0)));

		lblRua.setText("Rua");
		lblRua.setFont(new Font("Arial", Font.PLAIN, 12));

		lblNumero.setText("Número");
		lblNumero.setFont(new Font("Arial", Font.PLAIN, 12));

		lblBairro.setText("Bairro");
		lblBairro.setFont(new Font("Arial", Font.PLAIN, 12));

		lblCEP.setText("CEP");
		lblCEP.setFont(new Font("Arial", Font.PLAIN, 12));

		lblCidade.setText("Cidade");
		lblCidade.setFont(new Font("Arial", Font.PLAIN, 12));

		lblEstado.setText("Estado");
		lblEstado.setFont(new Font("Arial", Font.PLAIN, 12));

		GroupLayout gl_panelEndereco = new GroupLayout(panelEndereco);
		gl_panelEndereco.setHorizontalGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelEndereco.createSequentialGroup().addContainerGap().addGroup(gl_panelEndereco
						.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_panelEndereco.createSequentialGroup()
								.addGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING)
										.addComponent(lblBairro, GroupLayout.PREFERRED_SIZE, 33,
												GroupLayout.PREFERRED_SIZE)
										.addComponent(txtBairro, GroupLayout.PREFERRED_SIZE, 200,
												GroupLayout.PREFERRED_SIZE))
								.addGap(18)
								.addGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING)
										.addComponent(lblCidade, GroupLayout.PREFERRED_SIZE, 50,
												GroupLayout.PREFERRED_SIZE)
										.addGroup(gl_panelEndereco.createParallelGroup(Alignment.TRAILING)
												.addComponent(txtCidade, GroupLayout.PREFERRED_SIZE, 200,
														GroupLayout.PREFERRED_SIZE)
												.addGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING, false)
														.addComponent(lblNumero, Alignment.TRAILING,
																GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE,
																Short.MAX_VALUE)
														.addComponent(txtNumero, Alignment.TRAILING,
																GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE)))))
						.addComponent(lblRua, GroupLayout.PREFERRED_SIZE, 23, GroupLayout.PREFERRED_SIZE)
						.addComponent(txtRua, GroupLayout.PREFERRED_SIZE, 344, GroupLayout.PREFERRED_SIZE)).addGap(18)
						.addGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING, false)
								.addComponent(lblEstado, GroupLayout.PREFERRED_SIZE, 50, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtEstado, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
								.addComponent(lblCEP, GroupLayout.PREFERRED_SIZE, 69, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtCEP))
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		gl_panelEndereco.setVerticalGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelEndereco.createSequentialGroup()
						.addGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING)
								.addGroup(gl_panelEndereco.createSequentialGroup().addGap(3).addComponent(lblRua))
								.addGroup(gl_panelEndereco.createSequentialGroup()
										.addGroup(gl_panelEndereco.createParallelGroup(Alignment.BASELINE)
												.addComponent(lblCEP).addComponent(lblNumero))
										.addPreferredGap(ComponentPlacement.RELATED)
										.addGroup(gl_panelEndereco.createParallelGroup(Alignment.BASELINE)
												.addComponent(txtRua, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
												.addComponent(txtCEP, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
												.addComponent(txtNumero, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))
						.addPreferredGap(ComponentPlacement.UNRELATED)
						.addGroup(gl_panelEndereco.createParallelGroup(Alignment.TRAILING)
								.addGroup(gl_panelEndereco.createSequentialGroup().addComponent(lblEstado).addGap(9)
										.addComponent(txtEstado, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE,
												GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_panelEndereco.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_panelEndereco.createSequentialGroup().addComponent(lblBairro)
												.addGap(9).addComponent(txtBairro, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
										.addGroup(gl_panelEndereco.createSequentialGroup().addComponent(lblCidade)
												.addGap(9).addComponent(txtCidade, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		gl_panelEndereco.setHonorsVisibility(false);
		panelEndereco.setLayout(gl_panelEndereco);

		panelDadosLogin.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(128, 128, 128)), "Dados de Login", TitledBorder.CENTER, TitledBorder.ABOVE_TOP, null, new Color(0, 0, 0)));

		lblConfirmaSenha.setText("Confirmar Senha");
		lblConfirmaSenha.setFont(new Font("Arial", Font.PLAIN, 12));

		lblUsuario.setText("Usuário");
		lblUsuario.setFont(new Font("Arial", Font.PLAIN, 12));

		lblSenha.setText("Senha");
		lblSenha.setFont(new Font("Arial", Font.PLAIN, 12));

		GroupLayout gl_panelDadosLogin = new GroupLayout(panelDadosLogin);
		gl_panelDadosLogin.setHorizontalGroup(gl_panelDadosLogin.createParallelGroup(Alignment.TRAILING)
				.addGroup(Alignment.LEADING, gl_panelDadosLogin.createSequentialGroup().addContainerGap()
						.addGroup(gl_panelDadosLogin.createParallelGroup(Alignment.LEADING)
								.addComponent(lblUsuario, GroupLayout.PREFERRED_SIZE, 50, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtUsuario, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE))
						.addGap(18)
						.addGroup(gl_panelDadosLogin.createParallelGroup(Alignment.LEADING)
								.addComponent(lblSenha, GroupLayout.PREFERRED_SIZE, 50, GroupLayout.PREFERRED_SIZE)
								.addComponent(txtSenha, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE))
						.addGap(18)
						.addGroup(gl_panelDadosLogin.createParallelGroup(Alignment.LEADING)
								.addComponent(lblConfirmaSenha, GroupLayout.PREFERRED_SIZE, 100,
										GroupLayout.PREFERRED_SIZE)
								.addComponent(txtConfirmaSenha, GroupLayout.PREFERRED_SIZE, 200,
										GroupLayout.PREFERRED_SIZE))
						.addContainerGap(27, Short.MAX_VALUE)));
		gl_panelDadosLogin.setVerticalGroup(gl_panelDadosLogin.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelDadosLogin.createSequentialGroup()
						.addGroup(gl_panelDadosLogin.createParallelGroup(Alignment.TRAILING)
								.addGroup(gl_panelDadosLogin.createSequentialGroup().addComponent(lblConfirmaSenha)
										.addGap(9).addComponent(txtConfirmaSenha, GroupLayout.PREFERRED_SIZE,
												GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
								.addGroup(gl_panelDadosLogin.createParallelGroup(Alignment.LEADING)
										.addGroup(gl_panelDadosLogin.createSequentialGroup().addComponent(lblUsuario)
												.addGap(9).addComponent(txtUsuario, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
										.addGroup(gl_panelDadosLogin.createSequentialGroup().addComponent(lblSenha)
												.addGap(9).addComponent(txtSenha, GroupLayout.PREFERRED_SIZE,
														GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))
						.addContainerGap(15, Short.MAX_VALUE)));
		gl_panelDadosLogin.setHonorsVisibility(false);
		panelDadosLogin.setLayout(gl_panelDadosLogin);

		checkSenha.setText("Visualizar Senha");

		checkSenha.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				if (checkSenha.isSelected()) {
					txtSenha.setEchoChar((char) 0);
				} else {
					txtSenha.setEchoChar('*');
				}
			}
		});

		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarFuncionario();
			}
		});
		btnCadastrar.setForeground(Color.BLACK);
		btnCadastrar.setText("Cadastrar");
		btnCadastrar.setPreferredSize(new Dimension(105, 23));
		btnCadastrar.setMinimumSize(new Dimension(105, 23));
		btnCadastrar.setMaximumSize(new Dimension(105, 23));

		btnLimpar.setText("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampos();
			}
		});
		btnCancelar.setText("Cancelar");

		btnCancelar.setPreferredSize(new Dimension(105, 23));
		btnCancelar.setName("");
		btnCancelar.setMinimumSize(new Dimension(105, 23));
		btnCancelar.setMaximumSize(new Dimension(105, 23));

		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnCancelarActionPerformed(e);
			}
		});

		GroupLayout gl_panelBotoes = new GroupLayout(panelBotoes);
		gl_panelBotoes.setHorizontalGroup(gl_panelBotoes.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelBotoes.createSequentialGroup().addGap(18).addComponent(btnCancelar, 105, 105, 105)
						.addGap(106).addComponent(checkSenha, 150, 150, 150).addGap(27)
						.addComponent(btnLimpar, 105, 105, 105).addGap(33).addComponent(btnCadastrar, 105, 105, 105)
						.addGap(36)));
		gl_panelBotoes.setVerticalGroup(gl_panelBotoes.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelBotoes.createSequentialGroup().addContainerGap()
						.addGroup(gl_panelBotoes.createParallelGroup(Alignment.BASELINE).addComponent(checkSenha)
								.addComponent(btnLimpar).addComponent(btnCadastrar).addComponent(btnCancelar))
						.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		gl_panelBotoes.setHonorsVisibility(false);
		panelBotoes.setLayout(gl_panelBotoes);

		CadFunc.setText("Cadastrar Funcionário");
		CadFunc.setHorizontalAlignment(SwingConstants.CENTER);
		CadFunc.setFont(new Font("Arial Black", Font.PLAIN, 30));
		GroupLayout gl_panelTitulo = new GroupLayout(panelTitulo);
		gl_panelTitulo.setHorizontalGroup(gl_panelTitulo.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panelTitulo.createSequentialGroup().addGap(106)
						.addComponent(CadFunc, GroupLayout.PREFERRED_SIZE, 399, GroupLayout.PREFERRED_SIZE)
						.addContainerGap(163, Short.MAX_VALUE)));
		gl_panelTitulo
				.setVerticalGroup(gl_panelTitulo.createParallelGroup(Alignment.TRAILING).addGroup(Alignment.LEADING,
						gl_panelTitulo.createSequentialGroup()
								.addComponent(CadFunc, GroupLayout.PREFERRED_SIZE, 43, GroupLayout.PREFERRED_SIZE)
								.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		gl_panelTitulo.setHonorsVisibility(false);
		panelTitulo.setLayout(gl_panelTitulo);
		GroupLayout groupLayout = new GroupLayout(this.getContentPane());
		groupLayout.setHorizontalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
						.addComponent(panelDadosPessoais, 660, 660, 660)
						.addComponent(panelDadosLogin, 660, 660, 660)
						.addComponent(panelEndereco, 660, 660, 660)
						.addComponent(panelTitulo, 656, 656, 656)
						.addComponent(panelBotoes, 656, 656, 656))
					.addContainerGap())
		);
		groupLayout.setVerticalGroup(
			groupLayout.createParallelGroup(Alignment.TRAILING)
				.addGroup(groupLayout.createSequentialGroup()
					.addComponent(panelTitulo, 50, 50, 50)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panelDadosPessoais, 135, 135, 135)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panelEndereco, 152, 152, 152)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panelDadosLogin, 90, 90, 90)
					.addPreferredGap(ComponentPlacement.RELATED)
					.addComponent(panelBotoes, 50, 50, 50))
		);
		this.getContentPane().setLayout(groupLayout);
	}

	private void btnCancelarActionPerformed(ActionEvent e) {
		this.dispose();
	}

	public Funcionario getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(Funcionario funcionario) {
		this.funcionario = funcionario;
	}
}
