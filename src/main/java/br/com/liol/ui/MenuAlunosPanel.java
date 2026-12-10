package br.com.liol.ui;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import br.com.liol.business.AlunoBO;
import br.com.liol.entities.Aluno;
import br.com.liol.entities.enums.Objetivo;
import br.com.liol.entities.enums.StatusMatricula;
import br.com.liol.exceptions.NegocioException;
import br.com.liol.mock.MockupAlunos; //importa o mockup - remover quando conectar com o BD
import br.com.liol.utils.ColunaTabela;
import br.com.liol.utils.Filtro;
import br.com.liol.utils.Ordenador;
import br.com.liol.utils.Paginacao;
import br.com.liol.utils.Pesquisador;
import br.com.liol.utils.TabelaPaginadaModel;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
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
import javax.swing.JPopupMenu;
import java.awt.Component;

public class MenuAlunosPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private MenuBase menuBase;
	private JTable tableAlunos;
	private List<Aluno> alunos;
	private List<Aluno> alunosFiltrados;
	private Paginacao<Aluno> paginacao;
	private TabelaPaginadaModel<Aluno> model;
	private int alunosPorPagina = 10;
	private JTextField txtBuscar;
	private JSpinner spinnerPagina;
	private boolean ordemCrescente = true;
	private JPopupMenu popupMenuFiltros;
	//Filtros:
	private JCheckBox checkBoxAtiva;
	private JCheckBox checkBoxExpirada;
	private JCheckBox checkBoxCancelada;

	private JCheckBox checkBoxHipertrofia;
	private JCheckBox checkBoxEmagrecimento;
	private JCheckBox checkBoxCondicionamento;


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
		btnCadastrar.setBounds(577, 78, 93, 21);
		add(btnCadastrar);
		
		btnCadastrar.addActionListener(e -> {

		    menuBase.mostrarPainel(
		        new PerfilAlunoPanel(menuBase, null));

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
		
		//inicializar paginação
		try {
		    alunos = new AlunoBO().listarTodos();
		} catch (NegocioException e) {
		    alunos = new ArrayList<>();
		    JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
		alunosFiltrados = new ArrayList<>(alunos);
		Ordenador.ordenarAZ(alunosFiltrados, Aluno::getNomeCompleto);
		ordemCrescente = false;
		paginacao = new Paginacao<>(alunosFiltrados, alunosPorPagina);
		
		//mudar pags com o spinner
		spinnerPagina = new JSpinner(new SpinnerNumberModel(1, 1, 5,1));
		spinnerPagina.setModel(new SpinnerNumberModel(1, 1, paginacao.getTotalPaginas(), 1));
		spinnerPagina.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				paginacao.setPaginaAtual((Integer)spinnerPagina.getValue());
				atualizarTabela();
			}
		});
		
		txtBuscar = new JTextField();
		txtBuscar.setBorder(new LineBorder(new Color(124, 77, 255)));
		txtBuscar.setCaretColor(new Color(192, 192, 192));
		txtBuscar.setToolTipText("Pesquisar Aluno (Nome ou CPF)");
		txtBuscar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtBuscar.setForeground(new Color(255, 255, 255));
		txtBuscar.setBackground(new Color(0, 0, 0));
		txtBuscar.setBounds(85, 78, 168, 20);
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
		
		//Configura as colunas e aplica no modelo
		List<ColunaTabela<Aluno>> colunas = new ArrayList<>();
		colunas.add(new ColunaTabela<>("Nome Completo", Aluno::getNomeCompleto));
		colunas.add(new ColunaTabela<>("CPF", Aluno::getCpf));
		colunas.add(new ColunaTabela<>("Status de Matrícula", Aluno::getMatricula));
		colunas.add(new ColunaTabela<>("Objetivo", Aluno::getObjetivo));
		model = new TabelaPaginadaModel<>(paginacao.getPagina(), colunas);
		
		//aplica o modelo da tabela paginada TabelaPaginadaModel em TableAlunos
		tableAlunos.setModel(model);
		atualizarTabela();

        //Limitar os valores possíveis do spinner para o número total de páginas real
		spinnerPagina.setModel(new SpinnerNumberModel(1, 1, paginacao.getTotalPaginas(), 1));   
		
		JLabel lblNewLabel = new JLabel("Pesquisar:");
		lblNewLabel.setFont(new Font("Tahoma", Font.ITALIC, 14));
		lblNewLabel.setForeground(new Color(124, 77, 255));
		lblNewLabel.setBounds(10, 73, 75, 30);
		add(lblNewLabel);
		
		JButton btnOrdenar = new JButton("A-Z");
		btnOrdenar.setBorder(new EmptyBorder(0, 0, 0, 0));
		btnOrdenar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnOrdenar.setBackground(new Color(124, 77, 255));
		btnOrdenar.setForeground(new Color(255, 255, 255));
		btnOrdenar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (ordemCrescente) {
			        Ordenador.ordenarAZ(alunosFiltrados, Aluno::getNomeCompleto);
			        btnOrdenar.setText("A-Z");
			        
			    } else {
			        Ordenador.ordenarZA(alunosFiltrados, Aluno::getNomeCompleto);
			        btnOrdenar.setText("Z-A");
			    }
				
				paginacao.setDados(alunosFiltrados);
				paginacao.setPaginaAtual(1);
				spinnerPagina.setValue(1);
			    ordemCrescente = !ordemCrescente;
			    atualizarTabela();

			}
		});
		btnOrdenar.setBounds(520, 77, 47, 22);
		add(btnOrdenar);
		
		JLabel lblOrdenar = new JLabel("Ordenar:");
		lblOrdenar.setForeground(new Color(124, 77, 255));
		lblOrdenar.setFont(new Font("Tahoma", Font.ITALIC, 14));
		lblOrdenar.setBounds(458, 73, 62, 30);
		add(lblOrdenar);
		
		JButton btnFiltros = new JButton("Filtros ▼");
		btnFiltros.setBackground(new Color(124, 77, 255));
		btnFiltros.setToolTipText("");
		btnFiltros.setForeground(new Color(255, 255, 255));
		btnFiltros.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnFiltros.setBounds(344, 77, 104, 22);
		add(btnFiltros);
		
		popupMenuFiltros = new JPopupMenu();
		addPopup(btnFiltros, popupMenuFiltros);
		
		JPanel panelFiltros = new JPanel();
		panelFiltros.setForeground(new Color(124, 77, 255));
		panelFiltros.setBackground(new Color(0, 0, 0));
		popupMenuFiltros.add(panelFiltros);
		panelFiltros.setLayout(new BoxLayout(panelFiltros, BoxLayout.Y_AXIS));
		
		JButton btnAplicarFiltros = new JButton("Aplicar");
		btnAplicarFiltros.setBackground(new Color(0, 0, 0));
		btnAplicarFiltros.setForeground(new Color(124, 77, 255));
		btnAplicarFiltros.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				aplicarFiltrosSelecionados();
			}
		});
		
		JLabel lblMatricula = new JLabel("Matrícula:");
		lblMatricula.setBackground(new Color(0, 0, 0));
		lblMatricula.setForeground(new Color(124, 77, 255));
		panelFiltros.add(lblMatricula);
		
		checkBoxAtiva = new JCheckBox("Ativa");
		checkBoxAtiva.setBackground(new Color(0, 0, 0));
		checkBoxAtiva.setForeground(new Color(124, 77, 255));
		panelFiltros.add(checkBoxAtiva);
		
		checkBoxExpirada = new JCheckBox("Expirada");
		checkBoxExpirada.setForeground(new Color(124, 77, 255));
		checkBoxExpirada.setBackground(new Color(0, 0, 0));
		panelFiltros.add(checkBoxExpirada);
		
		checkBoxCancelada = new JCheckBox("Cancelada");
		checkBoxCancelada.setForeground(new Color(124, 77, 255));
		checkBoxCancelada.setBackground(Color.BLACK);
		panelFiltros.add(checkBoxCancelada);
		
		JLabel lblObjetivo = new JLabel("Objetivo:");
		lblObjetivo.setBackground(new Color(0, 0, 0));
		lblObjetivo.setForeground(new Color(124, 77, 255));
		panelFiltros.add(lblObjetivo);
		
		checkBoxHipertrofia = new JCheckBox("Hipertrofia");
		checkBoxHipertrofia.setForeground(new Color(124, 77, 255));
		checkBoxHipertrofia.setBackground(new Color(0, 0, 0));
		panelFiltros.add(checkBoxHipertrofia);
		
		checkBoxEmagrecimento = new JCheckBox("Emagrecimento");
		checkBoxEmagrecimento.setForeground(new Color(124, 77, 255));
		checkBoxEmagrecimento.setBackground(Color.BLACK);
		panelFiltros.add(checkBoxEmagrecimento);
		
		checkBoxCondicionamento = new JCheckBox("Condicionamento");
		checkBoxCondicionamento.setForeground(new Color(124, 77, 255));
		checkBoxCondicionamento.setBackground(Color.BLACK);
		panelFiltros.add(checkBoxCondicionamento);
		panelFiltros.add(btnAplicarFiltros);
		
		JButton btnNewButton = new JButton("Limpar Filtros");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparFiltros();
			}
		});
		btnNewButton.setBackground(new Color(0, 0, 0));
		btnNewButton.setFont(new Font("Tahoma", Font.ITALIC, 10));
		btnNewButton.setForeground(new Color(124, 77, 255));
		panelFiltros.add(btnNewButton);
		
		//Faz o menu aparecer ao clicar no botão btnFiltros
		btnFiltros.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				popupMenuFiltros.show(btnFiltros, 0, btnFiltros.getHeight());
			}
		});
		       		
		//Clicar na linha do aluno leva ao perfil do mesmo
        tableAlunos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int linha = tableAlunos.getSelectedRow();
				if (linha >= 0) {
					Aluno aluno = model.getObjeto(linha);
					menuBase.mostrarPainel(new PerfilAlunoPanel(menuBase, aluno));
				}
			}
		});  
	}
	
	//Métodos
	
	private void aplicarFiltrosSelecionados() {
	    List<Aluno> resultado = new ArrayList<>(alunos);
	    List<StatusMatricula> matriculasSelecionadas = new ArrayList<>();

	    if (checkBoxAtiva.isSelected()) {
	        matriculasSelecionadas.add(StatusMatricula.ATIVA);
	    }

	    if (checkBoxExpirada.isSelected()) {
	        matriculasSelecionadas.add(StatusMatricula.EXPIRADA);
	    }

	    if (checkBoxCancelada.isSelected()) {
	        matriculasSelecionadas.add(StatusMatricula.CANCELADA);
	    }

	    resultado = Filtro.filtrar(resultado, Aluno::getMatricula, matriculasSelecionadas);

	    List<Objetivo> objetivosSelecionados = new ArrayList<>();

	    if (checkBoxHipertrofia.isSelected()) {
	        objetivosSelecionados.add(Objetivo.HIPERTROFIA);
	    }

	    if (checkBoxEmagrecimento.isSelected()) {
	        objetivosSelecionados.add(Objetivo.EMAGRECIMENTO);
	    }

	    if (checkBoxCondicionamento.isSelected()) {
	        objetivosSelecionados.add(Objetivo.CONDICIONAMENTO);
	    }
	    
	    resultado = Filtro.filtrar(resultado, Aluno::getObjetivo, objetivosSelecionados);
	    alunosFiltrados = resultado;
	    Ordenador.ordenarAZ(alunosFiltrados, Aluno::getNomeCompleto);
	    paginacao.setDados(alunosFiltrados);
	    paginacao.setPaginaAtual(1);
	    spinnerPagina.setValue(1);
	    atualizarTabela();
	    popupMenuFiltros.setVisible(false);
	}
	
	private void limparFiltros() {

	    checkBoxAtiva.setSelected(false);
	    checkBoxExpirada.setSelected(false);
	    checkBoxCancelada.setSelected(false);

	    checkBoxHipertrofia.setSelected(false);
	    checkBoxEmagrecimento.setSelected(false);
	    checkBoxCondicionamento.setSelected(false);

	    aplicarFiltrosSelecionados();
	}

	private void atualizarTabela() {
		if (model == null) {
	        return;
	    }
	    model.setDados(paginacao.getPagina());
	    model.fireTableDataChanged();
	}

	private void filtrarAlunos() {
		alunosFiltrados = Pesquisador.pesquisar(alunos, txtBuscar.getText(), Aluno::getNomeCompleto, aluno -> aluno.getCpf().replace(".", "").replace("-", ""));
	    paginacao.setDados(alunosFiltrados);
	    paginacao.setPaginaAtual(1);
	    spinnerPagina.setValue(1);
	    atualizarTabela();
	}
	private static void addPopup(Component component, final JPopupMenu popup) {
	}
}
