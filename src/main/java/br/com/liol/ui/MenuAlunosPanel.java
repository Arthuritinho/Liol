package br.com.liol.ui;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import br.com.liol.entities.Aluno;


import br.com.liol.mock.MockupAlunos; //importa o mockup - remover quando conectar com o BD

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MenuAlunosPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private MenuBase menuBase;
	private JTable tableAlunos;
	private List<Aluno> alunos;
	private List<Aluno> alunosFiltrados;
	private int paginaAtual = 1;
	private int alunosPorPagina = 10;
	private JTextField txtBuscar;
	private JSpinner spinnerPagina;
	private boolean ordemCrescente = true;

	/**
	 * Create the panel.
	 */
	public MenuAlunosPanel(MenuBase menuBase) {
		this.menuBase = menuBase;
		setBackground(new Color(0, 0, 0));
		setLayout(null);
		setBounds(10, 10, 680, 483);		
		
		JLabel lblMenuAlunos = new JLabel("Menu Alunos");
		lblMenuAlunos.setBounds(288, 43, 104, 20);
		add(lblMenuAlunos);
		lblMenuAlunos.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblMenuAlunos.setForeground(new Color(255, 255, 255));
		
		JButton btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.setBorder(new EmptyBorder(0, 0, 0, 0));
		btnCadastrar.setForeground(new Color(255, 255, 255));
		btnCadastrar.setBackground(new Color(124, 77, 255));
		btnCadastrar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnCadastrar.setBounds(559, 76, 111, 21);
		add(btnCadastrar);
		
		btnCadastrar.addActionListener(e -> {

		    menuBase.mostrarPainel(
		        new PerfilAlunoPanel(menuBase, null)
		    );

		});
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.getViewport().setBackground(new Color(0, 0, 0));
		scrollPane.setOpaque(false);
		scrollPane.setBorder(new LineBorder(new Color(124, 77, 255), 2));
		scrollPane.setBounds(10, 107, 660, 300);
		add(scrollPane);
		
		JPanel canto = new JPanel();
		Color roxo = new Color(124, 77, 255);
		canto.setBackground(roxo);
		scrollPane.setCorner(JScrollPane.UPPER_RIGHT_CORNER, canto);

		
		tableAlunos = new JTable();
		tableAlunos.setBorder(new LineBorder(new Color(124, 77, 255), 2));
		tableAlunos.setGridColor(new Color(124, 77, 255));
		tableAlunos.setSelectionBackground(new Color(124, 77, 255));
		tableAlunos.setBackground(new Color(0, 0, 0));
		tableAlunos.setForeground(new Color(255, 255, 255));
		tableAlunos.setFont(new Font("Tahoma", Font.PLAIN, 14));
		tableAlunos.setRowHeight(30);
		tableAlunos.getTableHeader().setBorder(null);
		JTableHeader header = tableAlunos.getTableHeader();
		header.setPreferredSize(new Dimension(header.getWidth(),30));
		//Deleta da face da existência as bordas brancas que o windows joga no header
		DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
		headerRenderer.setBackground(new Color(124, 77, 255));
		headerRenderer.setForeground(Color.WHITE);
		headerRenderer.setHorizontalAlignment(JLabel.CENTER);
		headerRenderer.setFont(new Font("Tahoma", Font.BOLD, 14));
		headerRenderer.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(124, 77, 255)));
		//aplica esse render nas colunas
		for (int i = 0; i < tableAlunos.getColumnCount(); i++) {
			    tableAlunos.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
			}
		header.setDefaultRenderer(headerRenderer);
		scrollPane.setViewportView(tableAlunos);
		
		//mudar pags com o spinner
		spinnerPagina = new JSpinner(new SpinnerNumberModel(1, 1, 5,1));
		spinnerPagina.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				paginaAtual = (Integer) spinnerPagina.getValue();
				carregarPagina();
			}
		});
		
		txtBuscar = new JTextField();
		txtBuscar.setBorder(new LineBorder(new Color(124, 77, 255)));
		txtBuscar.setCaretColor(new Color(192, 192, 192));
		txtBuscar.setToolTipText("Pesquisar Aluno (Nome ou CPF)");
		txtBuscar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtBuscar.setForeground(new Color(255, 255, 255));
		txtBuscar.setBackground(new Color(0, 0, 0));
		txtBuscar.setBounds(80, 77, 195, 20);
		add(txtBuscar);
		txtBuscar.setColumns(10);

		//Mecanismo de busca
		txtBuscar.getDocument().addDocumentListener(
			    new DocumentListener() {

			        @Override
			        public void insertUpdate(DocumentEvent e) {
			            filtrarAlunos();
			        }

			        @Override
			        public void removeUpdate(DocumentEvent e) {
			            filtrarAlunos();
			        }

			        @Override
			        public void changedUpdate(DocumentEvent e) {
			            filtrarAlunos();
			        }
			    }
			);
		
		//configs do spinner
		spinnerPagina.setBorder(null);
		spinnerPagina.setForeground(new Color(0, 0, 0));
		spinnerPagina.setFont(new Font("Tahoma", Font.PLAIN, 14));
		spinnerPagina.setBackground(new Color(0, 0, 0));
		spinnerPagina.setBounds(320, 415, 40, 20);
		add(spinnerPagina);
		JComponent editor = spinnerPagina.getEditor();
		JFormattedTextField txt = ((JSpinner.DefaultEditor) editor).getTextField();
		txt.setBackground(new Color(30, 30, 30));
		txt.setForeground(Color.WHITE);
		
		//abrir o painel com a lista de alunos
		alunos = MockupAlunos.listar();
		alunosFiltrados = new ArrayList<>(alunos);
		
		//configs/modelo da tabela tableAlunos
		DefaultTableModel model = new DefaultTableModel(
			    new Object[][] {},
			    new String[] {"Nome Completo", "CPF", "Status de Matrícula"}) {
			    @Override
			    public boolean isCellEditable(int row, int column) {
			        return false;
			    }
			};

		tableAlunos.setModel(model);

        //Limitar os valores possíveis do spinner para o número total de páginas real
		spinnerPagina.setModel(new SpinnerNumberModel(1, 1, getTotalPaginas(), 1));   
		
		JLabel lblNewLabel = new JLabel("Pesquisar:");
		lblNewLabel.setFont(new Font("Tahoma", Font.ITALIC, 14));
		lblNewLabel.setForeground(new Color(124, 77, 255));
		lblNewLabel.setBounds(10, 71, 75, 30);
		add(lblNewLabel);
		
		JButton btnOrdenar = new JButton("Ordenar: A-Z | Z-A");
		btnOrdenar.setBorder(new EmptyBorder(0, 0, 0, 0));
		btnOrdenar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnOrdenar.setBackground(new Color(124, 77, 255));
		btnOrdenar.setForeground(new Color(255, 255, 255));
		btnOrdenar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (ordemCrescente) {
			        alunosFiltrados.sort(Comparator.comparing(Aluno::getNomeCompleto, String.CASE_INSENSITIVE_ORDER));
			        
			    } else {
			        alunosFiltrados.sort(Comparator.comparing(Aluno::getNomeCompleto,String.CASE_INSENSITIVE_ORDER).reversed());
			    }

			    ordemCrescente = !ordemCrescente;

			    carregarPagina();
			}
		});
		btnOrdenar.setBounds(410, 76, 139, 22);
		add(btnOrdenar);
		
        tableAlunos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int linha = tableAlunos.getSelectedRow();
				int indiceReal = ((paginaAtual - 1) * alunosPorPagina) + linha;
				if (linha >= 0) {
					Aluno aluno = alunosFiltrados.get(indiceReal);
					menuBase.mostrarPainel(new PerfilAlunoPanel(menuBase, aluno));
				}
			}
		});
		paginaAtual = 1;
		carregarPagina();
	}
	//Métodos
	
	private int getTotalPaginas() {
		if (alunosFiltrados == null || alunosFiltrados.isEmpty()) {
			return 1;
		}
		return (int) Math.ceil((double) alunosFiltrados.size() / alunosPorPagina);
	}
	
	private void carregarPagina() {
		if (alunosFiltrados == null) {
			return;
		}

	    DefaultTableModel model = (DefaultTableModel) tableAlunos.getModel();
	    model.setRowCount(0);

	    int inicio = (paginaAtual - 1) * alunosPorPagina;
	    int fim = Math.min(inicio + alunosPorPagina, alunosFiltrados.size());

	    for (int i = inicio; i < fim; i++) {
	        Aluno aluno = alunosFiltrados.get(i);

	        model.addRow(new Object[] {
	            aluno.getNomeCompleto(),
	            aluno.getCpf(),
	            aluno.getMatricula()
	        });
	    }
	}

	private void filtrarAlunos() {
	    String busca = txtBuscar.getText().trim().toLowerCase();
	    String buscaCpf = busca.replace(".", "").replace("-", "");

	    alunosFiltrados.clear();

	    if (busca.isEmpty()) {
	        alunosFiltrados.addAll(alunos);
	        
	    } else {
	        for (Aluno aluno : alunos) {
	            String cpfAluno =
	                    aluno.getCpf().replace(".", "").replace("-", "");

	            if (aluno.getNomeCompleto().toLowerCase().contains(busca) || cpfAluno.contains(buscaCpf)) {
	                alunosFiltrados.add(aluno);
	            }
	        }
	    }

	    paginaAtual = 1;

	    spinnerPagina.setModel(new SpinnerNumberModel(1, 1, Math.max(1, getTotalPaginas()), 1));

	    carregarPagina();
	}
}
