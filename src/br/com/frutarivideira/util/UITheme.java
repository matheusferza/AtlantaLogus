package br.com.frutarivideira.util;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.table.JTableHeader;

public final class UITheme {
	public static final Color BACKGROUND = new Color(245, 248, 250);
	public static final Color SURFACE = Color.WHITE;
	public static final Color SURFACE_ALT = new Color(232, 241, 245);
	public static final Color PRIMARY = new Color(0, 82, 170);
	public static final Color PRIMARY_DARK = new Color(11, 63, 128);
	public static final Color ACCENT = new Color(255, 149, 0);
	public static final Color SUCCESS = new Color(0, 157, 87);
	public static final Color TEXT = new Color(31, 41, 55);
	public static final Color MUTED = new Color(107, 114, 128);
	public static final Color BORDER = new Color(209, 216, 214);

	public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 28);
	public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.BOLD, 18);
	public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 14);
	public static final Font BODY_BOLD_FONT = new Font("Segoe UI", Font.BOLD, 14);
	public static final Font ACTION_FONT = new Font("Segoe UI", Font.BOLD, 15);
	public static final Font DISPLAY_FONT = new Font("Segoe UI", Font.BOLD, 42);

	private UITheme() {
	}

	public static void install() {
		UIManager.put("control", BACKGROUND);
		UIManager.put("Panel.background", BACKGROUND);
		UIManager.put("Label.font", BODY_FONT);
		UIManager.put("Button.font", ACTION_FONT);
		UIManager.put("TextField.font", BODY_FONT);
		UIManager.put("PasswordField.font", BODY_FONT);
		UIManager.put("Table.font", BODY_FONT);
		UIManager.put("TableHeader.font", BODY_BOLD_FONT);
		UIManager.put("Menu.font", BODY_FONT);
		UIManager.put("MenuItem.font", BODY_FONT);
	}

	public static void styleFrame(JFrame frame) {
		frame.getContentPane().setBackground(BACKGROUND);
	}

	public static void styleCard(JComponent component) {
		component.setBackground(SURFACE);
		component.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(BORDER),
				BorderFactory.createEmptyBorder(18, 22, 18, 22)));
	}

	public static void stylePrimaryButton(JButton button) {
		button.setBackground(PRIMARY);
		button.setForeground(Color.WHITE);
		button.setFont(ACTION_FONT);
		button.setFocusPainted(false);
		button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		button.setBorder(buttonBorder(PRIMARY_DARK));
		button.setMargin(new Insets(10, 18, 10, 18));
		button.setPreferredSize(new Dimension(button.getPreferredSize().width, 42));
	}

	public static void styleSecondaryButton(JButton button) {
		button.setBackground(SURFACE);
		button.setForeground(PRIMARY_DARK);
		button.setFont(ACTION_FONT);
		button.setFocusPainted(false);
		button.setContentAreaFilled(true);
		button.setOpaque(true);
		button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		button.setBorder(buttonBorder(BORDER));
		button.setMargin(new Insets(10, 18, 10, 18));
		button.setPreferredSize(new Dimension(button.getPreferredSize().width, 42));
	}

	public static void styleInput(JTextField field) {
		field.setBackground(Color.WHITE);
		field.setForeground(TEXT);
		field.setFont(BODY_FONT);
		field.setCaretColor(PRIMARY);
		field.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(BORDER),
				BorderFactory.createEmptyBorder(8, 10, 8, 10)));
		field.setPreferredSize(new Dimension(field.getPreferredSize().width, 38));
	}

	public static void styleLabel(JLabel label) {
		label.setFont(BODY_BOLD_FONT);
		label.setForeground(TEXT);
	}

	public static void styleMutedLabel(JLabel label) {
		label.setFont(BODY_FONT);
		label.setForeground(MUTED);
	}

	public static void styleTitle(JLabel label) {
		label.setFont(TITLE_FONT);
		label.setForeground(TEXT);
	}

	public static void styleMenuBar(JMenuBar menuBar) {
		menuBar.setBackground(SURFACE);
		menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
	}

	public static void styleTable(JTable table) {
		table.setBackground(SURFACE);
		table.setForeground(TEXT);
		table.setGridColor(new Color(229, 234, 232));
		table.setRowHeight(30);
		table.setShowVerticalLines(false);
		table.setIntercellSpacing(new Dimension(0, 1));
		table.setSelectionBackground(new Color(209, 250, 229));
		table.setSelectionForeground(TEXT);

		JTableHeader header = table.getTableHeader();
		header.setBackground(SURFACE_ALT);
		header.setForeground(TEXT);
		header.setFont(BODY_BOLD_FONT);
		header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
	}

	private static Border buttonBorder(Color color) {
		return BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(color),
				BorderFactory.createEmptyBorder(8, 14, 8, 14));
	}
}
