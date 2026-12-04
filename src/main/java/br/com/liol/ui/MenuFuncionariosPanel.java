package br.com.liol.ui;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import br.com.liol.entities.Aluno;
import br.com.liol.entities.Funcionario;
import br.com.liol.mock.MockupAlunos;
import br.com.liol.mock.MockupFuncionarios;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import javax.swing.ListSelectionModel;

public class MenuFuncionariosPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private MenuBase menuBase;

	/**
	 * Create the panel.
	 * @param funcionario 
	 */
	public MenuFuncionariosPanel(MenuBase menuBase) {
		this.menuBase = menuBase;
		setBackground(new Color(0, 0, 0));
		setBounds(10, 10, 680, 483);
		setLayout(null);
		
		JLabel lblMenuFuncionarios = new JLabel("Menu Funcionários");
		lblMenuFuncionarios.setBounds(259, 43, 161, 20);
		lblMenuFuncionarios.setHorizontalAlignment(SwingConstants.CENTER);
		add(lblMenuFuncionarios);
		lblMenuFuncionarios.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblMenuFuncionarios.setForeground(new Color(255, 255, 255));
		
		JButton btnVoltar = new JButton("←");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				menuBase.mostrarPainel(new MenuFuncionariosPanel(menuBase));
			}
		});
		btnVoltar.setBorder(new LineBorder(new Color(124, 77, 255), 2));
		btnVoltar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnVoltar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnVoltar.setForeground(new Color(124, 77, 255));
		btnVoltar.setBackground(new Color(255, 255, 255));
		btnVoltar.setFocusPainted(false);
		btnVoltar.setBounds(30, 25, 55, 38);
		add(btnVoltar);
		
		JButton btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.setForeground(new Color(124, 77, 255));
		btnCadastrar.setBounds(284, 415, 111, 21);
		btnCadastrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		add(btnCadastrar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setOpaque(false);
		scrollPane.setBorder(null);
		scrollPane.setBounds(71, 107, 537, 268);
		add(scrollPane);
		
		JPanel FuncionariosPanel = new JPanel();
		FuncionariosPanel.setForeground(new Color(255, 255, 255));
		FuncionariosPanel.setBackground(new Color(0, 0, 0));
		scrollPane.setViewportView(FuncionariosPanel);
		FuncionariosPanel.setLayout(new GridLayout(0, 3, 15, 15));
		
		btnCadastrar.addActionListener(e -> {

		    menuBase.mostrarPainel(
		        new PerfilFuncionarioPanel(menuBase, null)
		    );

		});
		
        List<Funcionario> funcionarios = MockupFuncionarios.listar();

        for (Funcionario funcionario : funcionarios) {

            JButton btnFuncionario = new JButton(funcionario.getNomeCompleto());

            btnFuncionario.setBackground(new Color(124, 77, 255));
            btnFuncionario.setForeground(Color.WHITE);
            btnFuncionario.setPreferredSize(new Dimension(100, 50));
            btnFuncionario.setFocusPainted(false);

            btnFuncionario.setFont(new Font("Tahoma",Font.PLAIN,15));

            btnFuncionario.addActionListener(e -> {

            	menuBase.mostrarPainel(
                        new PerfilFuncionarioPanel(menuBase, funcionario));

            });

            FuncionariosPanel.add(btnFuncionario);
            
        scrollPane.setViewportView(FuncionariosPanel);
		
        }
	
	}
	

	
}
