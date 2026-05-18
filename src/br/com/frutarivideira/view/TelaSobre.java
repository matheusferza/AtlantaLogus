package br.com.frutarivideira.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Image;
import java.awt.Toolkit;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import br.com.frutarivideira.util.AppInfo;
import br.com.frutarivideira.util.UITheme;

public class TelaSobre extends JDialog {
	private static final long serialVersionUID = 1L;

	private final ClassLoader urlLoader = ClassLoader.getSystemClassLoader();

	public TelaSobre(Frame owner) {
		super(owner, "Sobre " + AppInfo.APP_NAME, true);
		UITheme.install();
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setResizable(false);
		setSize(520, 430);
		setLocationRelativeTo(owner);
		aplicarIconeJanela();
		montarConteudo();
	}

	private void montarConteudo() {
		JPanel raiz = new JPanel(new BorderLayout());
		raiz.setBackground(UITheme.BACKGROUND);
		raiz.setBorder(new EmptyBorder(0, 0, 18, 0));

		JPanel topo = new JPanel(new BorderLayout());
		topo.setBackground(UITheme.PRIMARY_DARK);
		topo.setBorder(new EmptyBorder(26, 32, 26, 32));

		JLabel logo = new JLabel();
		logo.setHorizontalAlignment(SwingConstants.CENTER);
		logo.setIcon(criarIcone(AppInfo.HEADER_LOGO_LIGHT, 86, 86));

		JLabel titulo = new JLabel(AppInfo.APP_NAME);
		titulo.setForeground(Color.WHITE);
		titulo.setFont(UITheme.TITLE_FONT);
		titulo.setHorizontalAlignment(SwingConstants.CENTER);

		JLabel subtitulo = new JLabel(AppInfo.COMPANY);
		subtitulo.setForeground(new Color(219, 234, 254));
		subtitulo.setFont(UITheme.BODY_BOLD_FONT);
		subtitulo.setHorizontalAlignment(SwingConstants.CENTER);

		JPanel marca = new JPanel();
		marca.setOpaque(false);
		marca.setLayout(new BoxLayout(marca, BoxLayout.Y_AXIS));
		logo.setAlignmentX(CENTER_ALIGNMENT);
		titulo.setAlignmentX(CENTER_ALIGNMENT);
		subtitulo.setAlignmentX(CENTER_ALIGNMENT);
		marca.add(logo);
		marca.add(Box.createVerticalStrut(10));
		marca.add(titulo);
		marca.add(Box.createVerticalStrut(4));
		marca.add(subtitulo);
		topo.add(marca, BorderLayout.CENTER);

		JPanel conteudo = new JPanel();
		conteudo.setBackground(UITheme.SURFACE);
		conteudo.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(UITheme.BORDER),
				new EmptyBorder(24, 28, 24, 28)));
		conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));

		conteudo.add(linha("Versao", AppInfo.VERSION));
		conteudo.add(Box.createVerticalStrut(14));
		conteudo.add(linha("Plataforma", "Java Swing + PostgreSQL + Hibernate/JPA"));
		conteudo.add(Box.createVerticalStrut(14));
		conteudo.add(linha("Modulo principal", "PDV, caixa, estoque, produtos, funcionarios e relatorios"));
		conteudo.add(Box.createVerticalStrut(18));

		JLabel descricao = new JLabel("<html><body style='width:390px'>" + AppInfo.DESCRIPTION + "</body></html>");
		descricao.setFont(UITheme.BODY_FONT);
		descricao.setForeground(UITheme.MUTED);
		descricao.setAlignmentX(LEFT_ALIGNMENT);
		conteudo.add(descricao);
		conteudo.add(Box.createVerticalStrut(18));

		JLabel direitos = new JLabel(AppInfo.COPYRIGHT);
		direitos.setFont(UITheme.BODY_FONT);
		direitos.setForeground(UITheme.MUTED);
		direitos.setAlignmentX(LEFT_ALIGNMENT);
		conteudo.add(direitos);

		JPanel centro = new JPanel(new BorderLayout());
		centro.setOpaque(false);
		centro.setBorder(new EmptyBorder(20, 32, 18, 32));
		centro.add(conteudo, BorderLayout.CENTER);

		JButton fechar = new JButton("Fechar");
		UITheme.stylePrimaryButton(fechar);
		fechar.setPreferredSize(new Dimension(120, 42));
		fechar.addActionListener(event -> dispose());

		JPanel rodape = new JPanel(new FlowLayout(FlowLayout.RIGHT, 32, 0));
		rodape.setOpaque(false);
		rodape.add(fechar);

		raiz.add(topo, BorderLayout.NORTH);
		raiz.add(centro, BorderLayout.CENTER);
		raiz.add(rodape, BorderLayout.SOUTH);
		setContentPane(raiz);
	}

	private JPanel linha(String rotulo, String valor) {
		JLabel lblRotulo = new JLabel(rotulo);
		lblRotulo.setFont(UITheme.BODY_BOLD_FONT);
		lblRotulo.setForeground(UITheme.TEXT);
		lblRotulo.setPreferredSize(new Dimension(130, 24));

		JLabel lblValor = new JLabel(valor);
		lblValor.setFont(UITheme.BODY_FONT);
		lblValor.setForeground(UITheme.MUTED);

		JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		linha.setOpaque(false);
		linha.setAlignmentX(LEFT_ALIGNMENT);
		linha.add(lblRotulo);
		linha.add(lblValor);
		return linha;
	}

	private ImageIcon criarIcone(String caminho, int largura, int altura) {
		URL url = urlLoader.getResource(caminho);
		if (url == null) {
			return null;
		}
		Image imagem = new ImageIcon(url).getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
		return new ImageIcon(imagem);
	}

	private void aplicarIconeJanela() {
		URL caminhoImagem = urlLoader.getResource(AppInfo.WINDOW_ICON);
		if (caminhoImagem != null) {
			setIconImage(Toolkit.getDefaultToolkit().getImage(caminhoImagem));
		}
	}
}
