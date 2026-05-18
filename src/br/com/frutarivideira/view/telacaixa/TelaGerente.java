package br.com.frutarivideira.view.telacaixa;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.Color;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.LayoutStyle;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

import br.com.frutarivideira.model.Funcionario;
import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.util.UITheme;
import br.com.frutarivideira.view.TelaSobre;
import br.com.frutarivideira.view.relatorio.TelaControleEstoque;
import br.com.frutarivideira.view.relatorio.TelaPesquisarFuncionario;
import br.com.frutarivideira.view.relatorio.TelaPesquisarProduto;
import br.com.frutarivideira.view.relatorio.TelaRelatorioVendas;
import br.com.frutarivideira.view.telacadastro.TelaCadastroFuncionario;
import br.com.frutarivideira.view.telacadastro.TelaCadastroProduto;


/**
 *
 * @author user
 */
public class TelaGerente extends JFrame {

    // --- Cores da Frutaria ---
    private static final Color COR_VERDE_MELANCIA = UITheme.PRIMARY_DARK;
    private static final Color COR_LARANJA = UITheme.ACCENT;
    private static final Color COR_BRANCO = Color.WHITE;

    // --- Atributo para os botões laterais (agora visível em toda a classe) ---
    private JButton[] botoesLaterais;

    private static final long serialVersionUID = 1L;

    private Funcionario recebeFuncionario;

    // --- Declaração dos seus botões e outros componentes ---
    private JButton btnAbrirVenda;
    private JButton btnCadastroFuncionario;
    private JButton btnCadastroProduto;
    private JButton btnEmitirRelatorio;
    private JButton btnPesquisarFuncionario;
    private JButton btnPesquisarProduto;
    private JMenu menuArquivo;
    private JMenu menuCadastrar;
    private JMenu menuExibir;
    private JMenuItem sMenuExibiProduto;
    private JMenuItem sMenuExibirFuncionario;
    private JMenuItem sMenuFuncionario;
    private JMenuItem sMenuProduto;
    private JMenuItem sMenuVenda;
    private JLabel lblBemVindo; // Agora um JLabel separado
    private JLabel lblTitulo;
    private JLabel lblOperador; // Agora um JLabel separado
    private JMenuBar menuBarPrincipal;
    private JPanel jpPrincipal;
    private JPanel pnTitulo;
    private JPanel pnLateral; // Contém apenas os botões organizados
    // O pnOperador não será mais usado da mesma forma, mas manterei a declaração
    // caso você tenha algum estilo específico associado a ele.
    // Se não tiver, pode remover e usar lblBemVindo e txtNomeGerente diretamente no jpPrincipal.
    private JPanel pnOperador; 
    private JScrollPane spPrincipal;
    private JLabel txtNomeGerente;
    private JMenu menuEstoque;
    private JMenu menuAjuda;
    private JMenuItem sMenuEntradaEstoque;
    private JMenuItem sbMenuExibirEstoque;
    private JMenuItem sMenuSobre;

    private ClassLoader urlLoader = ClassLoader.getSystemClassLoader();

    private TelaAberturaCaixa telaAberturaCaixa;

    public TelaGerente(Funcionario funcTemp) {
        this.recebeFuncionario = funcTemp;
        initComponents();
        txtNomeGerente.setText(funcTemp.getNome());
        aplicarEstilosBotoes();
    }

    public TelaGerente(Funcionario funcTemp, String string) {
        this.recebeFuncionario = funcTemp;
        initComponents();
        txtNomeGerente.setText(funcTemp.getNome());
        aplicarEstilosBotoes();
    }

    private void initComponents() {
        UITheme.install();

        URL caminhoImagem = this.getClass().getClassLoader().getResource(AppInfo.WINDOW_ICON);
        Image iconeTitulo = Toolkit.getDefaultToolkit().getImage(caminhoImagem);
        setIconImage(iconeTitulo);

        spPrincipal = new JScrollPane();
        jpPrincipal = new JPanel();
        pnTitulo = new JPanel();
        lblTitulo = new JLabel();
        pnLateral = new JPanel(); 
        pnOperador = new JPanel(); // Manter por enquanto, mas seu uso é diferente agora

        // --- Instanciação dos botões ---
        btnAbrirVenda = new JButton();
        btnCadastroProduto = new JButton();
        btnCadastroFuncionario = new JButton();
        btnPesquisarProduto = new JButton();
        btnPesquisarFuncionario = new JButton();
        btnEmitirRelatorio = new JButton();

        // --- Inicialização do array de botões ---
        botoesLaterais = new JButton[]{
            btnAbrirVenda, btnCadastroProduto, btnCadastroFuncionario,
            btnPesquisarProduto, btnPesquisarFuncionario, btnEmitirRelatorio
        };

        // --- Componentes que estavam no pnOperador, agora manipulados no jpPrincipal ---
        lblBemVindo = new JLabel();
        txtNomeGerente = new JLabel();
        lblOperador = new JLabel(); // Copyright label

        // --- Outros componentes de menu ---
        menuBarPrincipal = new JMenuBar();
        menuArquivo = new JMenu();
        sMenuVenda = new JMenuItem();
        menuCadastrar = new JMenu();
        sMenuProduto = new JMenuItem();
        sMenuFuncionario = new JMenuItem();
        menuExibir = new JMenu();
        sMenuExibiProduto = new JMenuItem();
        sMenuExibirFuncionario = new JMenuItem();
        menuEstoque = new JMenu();
        sMenuEntradaEstoque = new JMenuItem();
        sbMenuExibirEstoque = new JMenuItem();
        menuAjuda = new JMenu();
        sMenuSobre = new JMenuItem();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle(AppInfo.APP_NAME + " - Gerente");
        setExtendedState(6); // Maximize a janela
        UITheme.styleFrame(this);

        // --- Configuração do pnTitulo ---
        pnTitulo.setBackground(UITheme.PRIMARY_DARK);
        pnTitulo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(7, 44, 91)));
        lblTitulo.setIcon(new ImageIcon(urlLoader.getResource(AppInfo.HEADER_LOGO_LIGHT)));
        lblTitulo.setText("");
        lblTitulo.setFont(UITheme.TITLE_FONT);
        lblTitulo.setForeground(UITheme.PRIMARY_DARK);

        GroupLayout gl_pnTitulo = new GroupLayout(pnTitulo);
        pnTitulo.setLayout(gl_pnTitulo);
        gl_pnTitulo.setHorizontalGroup(gl_pnTitulo.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(gl_pnTitulo.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblTitulo)
                        .addGap(0, 627, Short.MAX_VALUE)));
        gl_pnTitulo.setVerticalGroup(gl_pnTitulo.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(gl_pnTitulo.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(lblTitulo)
                        .addGap(15, 15, 15)));
                        
        // --- Definições de texto e ícones para os botões ---
        btnAbrirVenda.setIcon(new ImageIcon(urlLoader.getResource("Icones/MercadosNLAbrirVenda.png")));
        btnAbrirVenda.setText("F1 - Abrir Venda");
        btnAbrirVenda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAbrirVenda.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { btnAbrirVenda(evt); }
        });

        // **** CORRIGIDO AQUI: TEXTO F2 E AÇÃO DE PESQUISAR PRODUTO ****
        btnPesquisarProduto.setIcon(new ImageIcon(urlLoader.getResource("Icones/MercadosNLPesquisarProd.png")));
        btnPesquisarProduto.setText("F2 - Pesquisar Produto");
        btnPesquisarProduto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPesquisarProduto.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { btnPesquisarProduto(evt); }
        });

        // **** CORRIGIDO AQUI: TEXTO F3 E AÇÃO DE CADASTRAR PRODUTO ****
        btnCadastroProduto.setIcon(new ImageIcon(urlLoader.getResource("Icones/MercadosNLProdutoNovo.png")));
        btnCadastroProduto.setText("F3 - Cadastrar Produto");
        btnCadastroProduto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCadastroProduto.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { btnCadastroProduto(evt); }
        });

        // **** CORRIGIDO AQUI: TEXTO F4 E AÇÃO DE CADASTRAR FUNCIONÁRIO ****
        btnCadastroFuncionario.setIcon(new ImageIcon(urlLoader.getResource("Icones/MercadosNLAdicionaFunc.png")));
        btnCadastroFuncionario.setText("F4 - Cadastrar Funcionário");
        btnCadastroFuncionario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCadastroFuncionario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { btnCadastroFuncionario(evt); }
        });

        // **** CORRIGIDO AQUI: TEXTO F5 E AÇÃO DE PESQUISAR FUNCIONÁRIO ****
        btnPesquisarFuncionario.setIcon(new ImageIcon(urlLoader.getResource("Icones/MercadosNLPesquisarFunc.png")));
        btnPesquisarFuncionario.setText("F5 - Pesquisar Funcionário");
        btnPesquisarFuncionario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPesquisarFuncionario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { btnPesquisarFuncionario(evt); }
        });

        btnEmitirRelatorio.setIcon(new ImageIcon(urlLoader.getResource("Icones/MercadosNLProduto.png")));
        btnEmitirRelatorio.setText("Emitir Relatório");
        btnEmitirRelatorio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEmitirRelatorio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { btnEmitirRelatorio(evt); }
        });

        // --- Configuração dos JLabels Bem-Vindo e Copyright ---
        lblBemVindo.setFont(UITheme.SUBTITLE_FONT);
        lblBemVindo.setText("Bem-vindo,");
        lblBemVindo.setForeground(new Color(219, 234, 254));

        txtNomeGerente.setFont(UITheme.DISPLAY_FONT);
        txtNomeGerente.setText("Nome do Admin"); // Será atualizado no construtor
        txtNomeGerente.setForeground(COR_BRANCO); // Texto branco

        lblOperador.setText(AppInfo.COPYRIGHT);
        lblOperador.setHorizontalAlignment(SwingConstants.CENTER); // Centraliza o texto do copyright
        lblOperador.setForeground(COR_BRANCO); // Texto branco
        lblOperador.setFont(UITheme.BODY_FONT);

        // O pnOperador não será mais usado para o layout principal, mas mantido caso contenha outros estilos/bordas.
        // Se ele não tiver estilos próprios, pode ser removido e os JLabels adicionados diretamente.
        pnOperador.setVisible(false); // Esconde o painel se não for mais usado para agrupar

        // --- Layout dos botões dentro do pnLateral (como era o centralizarBotoesNoPainelLateral) ---
        centralizarBotoesNoPainelLateral(); // Configura o layout interno do pnLateral aqui

        // --- Configuração do jpPrincipal (Agora, o painel principal que contém tudo) ---
        jpPrincipal.setBackground(COR_VERDE_MELANCIA); // Fundo verde para o painel principal

        GroupLayout gl_jpPrincipal = new GroupLayout(jpPrincipal);
        jpPrincipal.setLayout(gl_jpPrincipal);

        gl_jpPrincipal.setHorizontalGroup(
            gl_jpPrincipal.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(pnTitulo, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Título no topo
                .addGroup(gl_jpPrincipal.createSequentialGroup()
                    .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Espaçamento flexível para centralizar
                    .addGroup(gl_jpPrincipal.createParallelGroup(GroupLayout.Alignment.CENTER) // Centraliza horizontalmente o grupo
                        .addGroup(gl_jpPrincipal.createSequentialGroup() // Agrupa Bem-vindo e Nome do Gerente
                            .addComponent(lblBemVindo)
                            .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED) // Pequeno espaço entre Bem-vindo e Nome
                            .addComponent(txtNomeGerente)
                        )
                        .addComponent(pnLateral, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE) // Botões
                        .addComponent(lblOperador, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE) // Copyright
                    )
                    .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Espaçamento flexível para centralizar
                )
        );
        gl_jpPrincipal.setVerticalGroup(
            gl_jpPrincipal.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(gl_jpPrincipal.createSequentialGroup()
                    .addComponent(pnTitulo, GroupLayout.PREFERRED_SIZE, 76, GroupLayout.PREFERRED_SIZE) // Título
                    .addGap(48, 48, 48) // Espaço entre o título e o "Bem-vindo"
                    .addGroup(gl_jpPrincipal.createParallelGroup(GroupLayout.Alignment.BASELINE) // Alinha Bem-vindo e Nome
                        .addComponent(lblBemVindo)
                        .addComponent(txtNomeGerente)
                    )
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Espaço flexível
                    .addComponent(pnLateral, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE) // Botões
                    .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE) // Espaço flexível
                    .addComponent(lblOperador) // Copyright
                    .addGap(10, 10, 10) // Espaço abaixo do copyright
                )
        );

        spPrincipal.setViewportView(jpPrincipal); // A tela principal agora é o jpPrincipal

        // --- Configuração da Barra de Menu ---
        menuArquivo.setText("Arquivo");
        sMenuVenda.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        sMenuVenda.setText("Abrir Venda");
        sMenuVenda.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuVenda(evt); }
        });
        menuArquivo.add(sMenuVenda);
        menuBarPrincipal.add(menuArquivo);

        menuCadastrar.setText("Cadastrar");
        // **** CORRIGIDO AQUI: SMenuProduto agora é F3 ****
        sMenuProduto.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F3, 0));
        sMenuProduto.setText("Produto");
        sMenuProduto.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuProduto(evt); }
        });
        menuCadastrar.add(sMenuProduto);

        // **** CORRIGIDO AQUI: SMenuFuncionario agora é F4 ****
        sMenuFuncionario.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F4, 0));
        sMenuFuncionario.setText("Funcionário");
        sMenuFuncionario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuFuncionario(evt); }
        });
        menuCadastrar.add(sMenuFuncionario);
        menuBarPrincipal.add(menuCadastrar);

        menuExibir.setText("Exibir");
        // **** CORRIGIDO AQUI: SMenuExibiProduto agora é F2 ****
        sMenuExibiProduto.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F2, 0));
        sMenuExibiProduto.setText("Produtos");
        sMenuExibiProduto.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuExibiProduto(evt); }
        });
        menuExibir.add(sMenuExibiProduto);

        // **** CORRIGIDO AQUI: SMenuExibirFuncionario agora é F5 ****
        sMenuExibirFuncionario.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0));
        sMenuExibirFuncionario.setText("Funcionário");
        sMenuExibirFuncionario.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuExibirFuncionario(evt); }
        });
        menuExibir.add(sMenuExibirFuncionario);

        menuEstoque = new JMenu();
        menuEstoque.setText("Estoque");
        sMenuEntradaEstoque = new JMenuItem();
        sMenuEntradaEstoque.setText("Entrada de Produtos");
        sMenuEntradaEstoque.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuEntradaEstoque(evt); }
        });
        menuEstoque.add(sMenuEntradaEstoque);

        sbMenuExibirEstoque = new JMenuItem();
        sbMenuExibirEstoque.setText("Listar Estoque de Produtos");
        sbMenuExibirEstoque.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuExibirEstoque(evt); }
        });
        menuEstoque.add(sbMenuExibirEstoque);
        menuBarPrincipal.add(menuEstoque); 

        menuBarPrincipal.add(menuExibir); 

        menuAjuda.setText("Ajuda");
        sMenuSobre.setText("Sobre " + AppInfo.APP_NAME);
        sMenuSobre.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) { sbMenuSobre(evt); }
        });
        menuAjuda.add(sMenuSobre);
        menuBarPrincipal.add(menuAjuda);
        UITheme.styleMenuBar(menuBarPrincipal);

        setJMenuBar(menuBarPrincipal);

        // --- Layout do Conteúdo Principal do JFrame ---
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(spPrincipal, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addComponent(spPrincipal, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        aplicarLayoutPremium();
    }

    private void aplicarLayoutPremium() {
        getContentPane().removeAll();

        jpPrincipal.removeAll();
        jpPrincipal.setLayout(new BorderLayout());
        jpPrincipal.setBackground(UITheme.BACKGROUND);

        pnTitulo.removeAll();
        pnTitulo.setLayout(new BorderLayout());
        pnTitulo.setBackground(UITheme.PRIMARY_DARK);
        pnTitulo.setBorder(new EmptyBorder(14, 28, 14, 28));
        lblTitulo.setIcon(new ImageIcon(urlLoader.getResource(AppInfo.HEADER_LOGO_LIGHT)));

        JLabel nomeSistema = new JLabel(AppInfo.APP_NAME);
        nomeSistema.setForeground(Color.WHITE);
        nomeSistema.setFont(UITheme.TITLE_FONT);

        JPanel marca = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        marca.setOpaque(false);
        marca.add(lblTitulo);
        marca.add(nomeSistema);
        pnTitulo.add(marca, BorderLayout.WEST);

        JPanel conteudo = new JPanel(new BorderLayout());
        conteudo.setBackground(UITheme.BACKGROUND);
        conteudo.setBorder(new EmptyBorder(34, 48, 24, 48));

        JPanel saudacao = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        saudacao.setOpaque(false);
        lblBemVindo.setForeground(UITheme.MUTED);
        txtNomeGerente.setForeground(UITheme.TEXT);
        saudacao.add(lblBemVindo);
        saudacao.add(txtNomeGerente);
        conteudo.add(saudacao, BorderLayout.NORTH);

        pnLateral.removeAll();
        pnLateral.setLayout(new GridLayout(2, 3, 18, 18));
        pnLateral.setOpaque(false);
        pnLateral.setBorder(new EmptyBorder(30, 0, 10, 0));
        pnLateral.add(btnAbrirVenda);
        pnLateral.add(btnPesquisarProduto);
        pnLateral.add(btnCadastroProduto);
        pnLateral.add(btnCadastroFuncionario);
        pnLateral.add(btnPesquisarFuncionario);
        pnLateral.add(btnEmitirRelatorio);
        conteudo.add(pnLateral, BorderLayout.CENTER);

        lblOperador.setForeground(UITheme.MUTED);
        lblOperador.setBorder(new EmptyBorder(0, 48, 18, 48));

        jpPrincipal.add(pnTitulo, BorderLayout.NORTH);
        jpPrincipal.add(conteudo, BorderLayout.CENTER);
        jpPrincipal.add(lblOperador, BorderLayout.SOUTH);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(jpPrincipal, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    // --- Método para aplicar estilos aos botões ---
    private void aplicarEstilosBotoes() {
        // Estiliza o painel lateral que contém os botões
        pnLateral.setBackground(COR_VERDE_MELANCIA); // Mantém o fundo verde para o painel dos botões

        // Define um tamanho preferencial para os botões.
        int larguraPadraoBotao = 300;
        int alturaPadraoBotao = 82;

        for (JButton botao : botoesLaterais) {
            UITheme.styleSecondaryButton(botao);
            botao.setForeground(UITheme.PRIMARY_DARK);
            botao.setHorizontalAlignment(SwingConstants.LEFT);
            botao.setIconTextGap(14);
            botao.setFocusPainted(false);
            botao.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UITheme.BORDER),
                    BorderFactory.createEmptyBorder(12, 18, 12, 18)));
            botao.setPreferredSize(new java.awt.Dimension(larguraPadraoBotao, alturaPadraoBotao));
            botao.setMinimumSize(new Dimension(larguraPadraoBotao, alturaPadraoBotao));
        }
        // O lblTitulo já está com foreground branco no initComponents()
    }

    // --- Método para organizar os botões em 2 linhas e 3 colunas, dentro do pnLateral ---
    private void centralizarBotoesNoPainelLateral() {
        GroupLayout gl_pnLateral = new GroupLayout(pnLateral);
        pnLateral.setLayout(gl_pnLateral);

        gl_pnLateral.setHorizontalGroup(
            gl_pnLateral.createSequentialGroup()
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(gl_pnLateral.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(btnAbrirVenda)
                    .addComponent(btnCadastroFuncionario)
                )
                .addGap(15, 15, 15)
                .addGroup(gl_pnLateral.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(btnPesquisarProduto)
                    .addComponent(btnPesquisarFuncionario)
                )
                .addGap(15, 15, 15)
                .addGroup(gl_pnLateral.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(btnCadastroProduto)
                    .addComponent(btnEmitirRelatorio)
                )
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        gl_pnLateral.setVerticalGroup(
            gl_pnLateral.createSequentialGroup()
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(gl_pnLateral.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAbrirVenda)
                    .addComponent(btnPesquisarProduto)
                    .addComponent(btnCadastroProduto)
                )
                .addGap(15, 15, 15)
                .addGroup(gl_pnLateral.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCadastroFuncionario)
                    .addComponent(btnPesquisarFuncionario)
                    .addComponent(btnEmitirRelatorio)
                )
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        gl_pnLateral.linkSize(SwingConstants.HORIZONTAL, btnAbrirVenda, btnCadastroFuncionario);
        gl_pnLateral.linkSize(SwingConstants.HORIZONTAL, btnPesquisarProduto, btnPesquisarFuncionario);
        gl_pnLateral.linkSize(SwingConstants.HORIZONTAL, btnCadastroProduto, btnEmitirRelatorio);

        gl_pnLateral.linkSize(SwingConstants.VERTICAL, btnAbrirVenda, btnPesquisarProduto, btnCadastroProduto);
        gl_pnLateral.linkSize(SwingConstants.VERTICAL, btnCadastroFuncionario, btnPesquisarFuncionario, btnEmitirRelatorio);
    }

    protected void sbMenuExibirEstoque(ActionEvent evt) {
        TelaPesquisarProduto telaPesquisarProduto = new TelaPesquisarProduto();
        telaPesquisarProduto.setVisible(true);
    }

    private void sbMenuEntradaEstoque(ActionEvent evt) {
        try {
            TelaControleEstoque telaControleEstoque = new TelaControleEstoque();
            telaControleEstoque.setVisible(true);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void btnCadastroProduto(ActionEvent evt) {
        try {
            new TelaCadastroProduto().setVisible(true);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TelaGerente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void btnCadastroFuncionario(ActionEvent evt) {
        try {
            new TelaCadastroFuncionario().setVisible(true);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TelaGerente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void btnAbrirVenda(ActionEvent evt) {
        telaAberturaCaixa = new TelaAberturaCaixa(this.recebeFuncionario);
        telaAberturaCaixa.setVisible(true);
    }

    private void btnPesquisarProduto(ActionEvent evt) {
        TelaPesquisarProduto telaPesquisarProduto = new TelaPesquisarProduto();
        telaPesquisarProduto.setVisible(true);
    }

    private void btnPesquisarFuncionario(ActionEvent evt) {
        try {
            new TelaPesquisarFuncionario().setVisible(true);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TelaGerente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void sbMenuVenda(ActionEvent evt) {
        telaAberturaCaixa = new TelaAberturaCaixa(this.recebeFuncionario);
        telaAberturaCaixa.setVisible(true);
    }

    private void sbMenuFuncionario(ActionEvent evt) {
        try {
            new TelaCadastroFuncionario().setVisible(true);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TelaGerente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void sbMenuProduto(ActionEvent evt) {
        try {
            new TelaCadastroProduto().setVisible(true);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TelaGerente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void sbMenuExibiProduto(ActionEvent evt) {
        TelaPesquisarProduto telaPesquisarProduto = new TelaPesquisarProduto();
        telaPesquisarProduto.setVisible(true);
        telaPesquisarProduto.listarProdutos();
    }

    private void sbMenuExibirFuncionario(ActionEvent evt) {
        try {
            new TelaPesquisarFuncionario().setVisible(true);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TelaGerente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void btnEmitirRelatorio(ActionEvent evt) {
        TelaRelatorioVendas teleRelatorio = new TelaRelatorioVendas(this);
        teleRelatorio.setVisible(true);
    }

    private void sbMenuSobre(ActionEvent evt) {
        TelaSobre telaSobre = new TelaSobre(this);
        telaSobre.setVisible(true);
    }

    public Funcionario getRecebeFuncionario() {
        return recebeFuncionario;
    }

    public void setRecebeFuncionario(Funcionario recebeFuncionario) {
        this.recebeFuncionario = recebeFuncionario;
    }
}
