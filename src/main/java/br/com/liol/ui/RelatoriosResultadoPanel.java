package br.com.liol.ui;

import java.awt.Color;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BoxLayout;
import java.awt.CardLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Font;
import java.awt.Insets;

public class RelatoriosResultadoPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public RelatoriosResultadoPanel() {
		
		setBackground(new Color(0, 0, 0));
		setLayout(null);
		setBounds(340, 80, 330, 390);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setForeground(new Color(255, 255, 255));
		scrollPane.setBackground(new Color(0, 0, 0));
		scrollPane.setBounds(10, 10, 310, 370);
		add(scrollPane);
		


	}
}
