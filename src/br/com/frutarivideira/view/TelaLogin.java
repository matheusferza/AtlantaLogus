package br.com.frutarivideira.view;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.net.URL;
import java.sql.SQLException; // Importar SQLException
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.persistence.NoResultException; // Importar NoResultException
import javax.persistence.NonUniqueResultException; // Importar NonUniqueResultException

import br.com.frutarivideira.controller.FuncionarioController;
import br.com.frutarivideira.controller.UsuarioController;
import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.model.Usuario;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.util.UITheme;
import br.com.frutarivideira.view.telacaixa.TelaAberturaCaixa;
import br.com.frutarivideira.view.telacaixa.TelaGerente;
import br.com.frutarivideira.view.telacaixa.TelaInicial;

public class TelaLogin extends JFrame {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static String senha;
    private TelaGerente telaGerente;
    private TelaInicial telaInicial;
    private TelaAberturaCaixa telaAberturaCaixa;

    private javax.swing.JButton ButtonCancelar;
    private javax.swing.JButton ButtonEntrar;
    private javax.swing.JLabel LabelSenha;
    private javax.swing.JLabel LabelUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPasswordField txtSenha;
    private javax.swing.JTextField txtUsuario;

    public TelaLogin() throws ClassNotFoundException {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("deprecation")
    public void logar() throws ClassNotFoundException {
        // Obtenha os dados digitados pelo usuário
        String nomeDigitado = txtUsuario.getText().trim();
        String senhaDigitada = new String(txtSenha.getPassword()); // Boa prática para JPasswordField

        try {
            UsuarioController usuarioController = new UsuarioController();
            FuncionarioController funcController = new FuncionarioController();

            // 1. Tenta encontrar o usuário APENAS pelo nome de usuário.
            // O getByName() DEVE retornar null se não encontrar, sem lançar NoResultException.
            Usuario usuarioEncontrado = usuarioController.getByName(nomeDigitado);

            if (usuarioEncontrado != null) {
                // 2. Se o usuário foi encontrado, verifica a senha.
                if (usuarioEncontrado.getSenha().equals(senhaDigitada)) {
                    // Autenticação básica do usuário bem-sucedida!
                    
                    // Agora, tenta buscar o funcionário associado para verificar o cargo
                    Funcionario funcionario = null;
                    try {
                        funcionario = funcController.getByUsuario(usuarioEncontrado);
                    } catch (NoResultException | NonUniqueResultException e) {
                        // Isso significa que o usuário autenticado não está associado a um funcionário
                        // ou há um problema de dados (múltiplos funcionários para o mesmo usuário_id)
                        Logger.getLogger(TelaLogin.class.getName()).log(Level.WARNING, "Usuário " + nomeDigitado + " logado mas sem funcionário associado ou com erro na associação.", e);
                        JOptionPane.showMessageDialog(null, "Usuário autenticado, mas sem perfil de funcionário associado. Entre em contato com o administrador.");
                        return; // Para a execução, pois não há funcionário para determinar a tela
                    }
                    
                    // Se o funcionário foi encontrado, procede com a lógica de cargo
                    if (funcionario != null && funcionario.getCargo() != null) {
                        int idCargo = funcionario.getCargo().getId();
                        senha = senhaDigitada; // Armazena a senha, se necessário

                        if (idCargo == 1) { // Cargo de Gerente (id 1)
                            if (telaGerente == null) {
                                telaGerente = new TelaGerente(funcionario);
                            }
                            telaGerente.setVisible(true);
                            dispose();
                        } else if (idCargo == 2) { // Cargo de Caixa (id 2)
                            if (telaAberturaCaixa == null) {
                                telaAberturaCaixa = new TelaAberturaCaixa(funcionario);
                            }
                            telaAberturaCaixa.setVisible(true);
                            dispose();
                        } else {
                            // Cargo válido, mas sem tela mapeada no login
                            JOptionPane.showMessageDialog(null, "Seu cargo não tem uma tela de acesso definida neste sistema.");
                            // Talvez redirecionar para uma tela genérica ou impedir o acesso
                        }
                    } else {
                        // Isso pode acontecer se o funcionário for encontrado mas o cargo for nulo (problema de dados)
                        JOptionPane.showMessageDialog(null, "Erro: Perfil de funcionário inválido ou cargo não definido. Contate o administrador.");
                    }
                } else {
                    // Senha incorreta
                    JOptionPane.showMessageDialog(null, "Usuário ou senha inválidos!");
                }
            } else {
                // Usuário não encontrado no banco de dados
                JOptionPane.showMessageDialog(null, "Usuário ou senha inválidos!");
            }

        } catch (SQLException ex) {
            // Logar exceções de SQL (problemas de conexão, queries, etc.)
            Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, "Erro de banco de dados durante o login.", ex);
            JOptionPane.showMessageDialog(null, "Erro no banco de dados ao tentar logar: " + ex.getMessage());
        } catch (Exception ex) {
            // Captura qualquer outra exceção inesperada
            Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, "Erro inesperado durante o login.", ex);
            JOptionPane.showMessageDialog(null, "Ocorreu um erro inesperado: " + ex.getMessage());
        }
    }

    
	private void initComponents() {
		UITheme.install();
		URL caminhoImagem = this.getClass().getClassLoader().getResource(AppInfo.WINDOW_ICON);
	    Image iconeTitulo = Toolkit.getDefaultToolkit().getImage(caminhoImagem);
	    setIconImage(iconeTitulo);
		
		
		jPanel1 = new javax.swing.JPanel();
		jPanel3 = new javax.swing.JPanel();
		ButtonEntrar = new javax.swing.JButton();
		ButtonCancelar = new javax.swing.JButton();
		txtUsuario = new javax.swing.JTextField();
		LabelUsuario = new javax.swing.JLabel();
		txtSenha = new javax.swing.JPasswordField();
		LabelSenha = new javax.swing.JLabel();
		jLabel2 = new javax.swing.JLabel();
		jLabel1 = new javax.swing.JLabel();

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
		setTitle(AppInfo.APP_NAME);
		setLocation(new java.awt.Point(500, 250));
		setUndecorated(false);
		setResizable(false);
		UITheme.styleFrame(this);

		jPanel1.setBackground(UITheme.BACKGROUND);
		jPanel1.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
		jPanel1.setToolTipText("");
		jPanel1.setName(""); // NOI18N
		jPanel1.setOpaque(true);

		UITheme.styleCard(jPanel3);

		ButtonEntrar.setText("Entrar");
		UITheme.stylePrimaryButton(ButtonEntrar);
		ButtonEntrar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				ButtonEntrarActionPerformed(evt);
			}
		});

		ButtonCancelar.setText("Cancelar");
		UITheme.styleSecondaryButton(ButtonCancelar);
		ButtonCancelar.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				ButtonCancelarActionPerformed(evt);
			}
		});

		txtUsuario.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				txtUsuarioActionPerformed(evt);
			}
		});

		LabelUsuario.setText("Usuário");
		UITheme.styleLabel(LabelUsuario);
		UITheme.styleInput(txtUsuario);

		txtSenha.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent evt) {
				txtSenhaActionPerformed(evt);
			}
		});
		
		txtSenha.addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent evt) {
				int key = evt.getKeyCode();
				if (key == KeyEvent.VK_ENTER) {
					Toolkit.getDefaultToolkit().beep();
					try {
						logar();
					} catch (ClassNotFoundException e) {
						e.printStackTrace();
						Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, null, e);
					}
				}
			}
		});

		LabelSenha.setText("Senha");
		UITheme.styleLabel(LabelSenha);
		UITheme.styleInput(txtSenha);

		jLabel2.setBackground(UITheme.SURFACE);
		UITheme.styleTitle(jLabel2);
		jLabel2.setText(AppInfo.APP_NAME);

		javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
		jPanel3.setLayout(jPanel3Layout);
		jPanel3Layout.setHorizontalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel3Layout.createSequentialGroup().addGap(26, 26, 26).addGroup(jPanel3Layout
						.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
						.addGroup(jPanel3Layout.createSequentialGroup()
								.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
										.addComponent(LabelSenha).addComponent(LabelUsuario))
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
								.addGroup(jPanel3Layout
										.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
										.addComponent(txtSenha).addComponent(txtUsuario,
												javax.swing.GroupLayout.PREFERRED_SIZE, 244,
												javax.swing.GroupLayout.PREFERRED_SIZE)))
						.addGroup(jPanel3Layout.createSequentialGroup().addComponent(ButtonCancelar)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
								.addComponent(ButtonEntrar)))
						.addContainerGap(34, Short.MAX_VALUE))
				.addGroup(javax.swing.GroupLayout.Alignment.TRAILING,
						jPanel3Layout.createSequentialGroup()
								.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(jLabel2).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
		jPanel3Layout.setVerticalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel3Layout.createSequentialGroup().addGap(34, 34, 34).addComponent(jLabel2)
						.addGap(34, 34, 34)
						.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addComponent(LabelUsuario))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE,
										javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
								.addComponent(LabelSenha))
						.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
						.addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
								.addComponent(ButtonEntrar).addComponent(ButtonCancelar))
						.addGap(34, 34, 34)));

		ClassLoader urlLoader = ClassLoader.getSystemClassLoader();
		jLabel1.setIcon(new ImageIcon(urlLoader.getResource(AppInfo.LOGIN_LOGO)));

		javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
		jPanel1.setLayout(jPanel1Layout);
		jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGroup(jPanel1Layout.createSequentialGroup().addComponent(jLabel1).addGap(0, 0, Short.MAX_VALUE)
						.addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE,
								javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)));
		jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE)
				.addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE));

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(
				jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
		layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(
				jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
				javax.swing.GroupLayout.PREFERRED_SIZE));

		jPanel1.getAccessibleContext().setAccessibleName(AppInfo.APP_NAME);

		pack();
	}

	// ... (Seu código initComponents e outros métodos) ...

    private void txtSenhaActionPerformed(java.awt.event.ActionEvent evt) {
        // Nada a fazer aqui se a lógica principal está no KeyListener
    }

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {
        // Nada a fazer aqui
    }

    private void ButtonEntrarActionPerformed(ActionEvent evt) {
        try {
            logar();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void ButtonCancelarActionPerformed(java.awt.event.ActionEvent evt) {
        System.exit(0);
    }

    public static String getSenha() {
        return senha;
    }

    public static void setSenha(String senha) {
        TelaLogin.senha = senha;
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    new TelaLogin().setVisible(true);
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }
}
