package br.com.liol.ui;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JLabel;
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

import br.com.liol.entities.RegistroPonto;
import br.com.liol.mock.MockupRegistroPontos; //importa o mockup - remover quando conectar com o BD
import br.com.liol.utils.ColunaTabela;
import br.com.liol.utils.Paginacao;
import br.com.liol.utils.Pesquisador;
import br.com.liol.utils.TabelaPaginadaModel;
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
import javax.swing.SwingConstants;

public class PontoPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private MenuBase menuBase;
	private JTable tableRegistroPontos;
	private List<RegistroPonto> registroPontos;
	private List<RegistroPonto> registroPontosFiltrados;
	private Paginacao<RegistroPonto> paginacao;
	private TabelaPaginadaModel<RegistroPonto> model;
	private int registroPontosPorPagina = 10;
	private JTextField txtBuscar;
	private JSpinner spinnerPagina;
	private boolean ordemCrescente = true;
	private JButton btnOrdenar;
	/**
	 * Create the panel.
	 */
	public PontoPanel(MenuBase menuBase) {
		this.menuBase = menuBase;
		setBackground(new Color(0, 0, 0));
		setLayout(null);
		setBounds(10, 10, 680, 483);		
		
		JLabel lblPonto = new JLabel("Registros de Pontos");
		lblPonto.setHorizontalAlignment(SwingConstants.CENTER);
		lblPonto.setBounds(231, 43, 217, 20);
		add(lblPonto);
		lblPonto.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblPonto.setForeground(new Color(255, 255, 255));
		
		JButton btnRegistrarPonto = new JButton("Registrar Ponto");
		btnRegistrarPonto.setBorder(new EmptyBorder(0, 0, 0, 0));
		btnRegistrarPonto.setForeground(new Color(0, 0, 0));
		btnRegistrarPonto.setBackground(new Color(124, 77, 255));
		btnRegistrarPonto.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnRegistrarPonto.setBounds(545, 76, 125, 21);
		add(btnRegistrarPonto);
		
		btnRegistrarPonto.addActionListener(e -> {
		   menuBase.mostrarPainel(new MeusPontosPanel(menuBase, null));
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
		
		tableRegistroPontos = new JTable();
		tableRegistroPontos.setBorder(new LineBorder(new Color(124, 77, 255), 2));
		tableRegistroPontos.setGridColor(new Color(124, 77, 255));
		tableRegistroPontos.setSelectionBackground(new Color(124, 77, 255));
		tableRegistroPontos.setBackground(new Color(0, 0, 0));
		tableRegistroPontos.setForeground(new Color(255, 255, 255));
		tableRegistroPontos.setFont(new Font("Tahoma", Font.PLAIN, 14));
		tableRegistroPontos.setRowHeight(30);
		tableRegistroPontos.getTableHeader().setBorder(null);
		JTableHeader header = tableRegistroPontos.getTableHeader();
		header.setPreferredSize(new Dimension(header.getWidth(),30));
		
		//Deleta da face da existência as bordas brancas que o windows joga no header
		DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
		headerRenderer.setBackground(new Color(124, 77, 255));
		headerRenderer.setForeground(Color.WHITE);
		headerRenderer.setHorizontalAlignment(JLabel.CENTER);
		headerRenderer.setFont(new Font("Tahoma", Font.BOLD, 14));
		headerRenderer.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, new Color(124, 77, 255)));
		
		//aplica esse render nas colunas
		for (int i = 0; i < tableRegistroPontos.getColumnCount(); i++) {
			    tableRegistroPontos.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
			}
		header.setDefaultRenderer(headerRenderer);
		scrollPane.setViewportView(tableRegistroPontos);
		
		//inicializar paginação
		registroPontos = MockupRegistroPontos.listar();
		registroPontosFiltrados = new ArrayList<>(registroPontos);
		ordenarPorDataAtual();
		ordemCrescente = false;
		paginacao = new Paginacao<>(registroPontosFiltrados, registroPontosPorPagina);
		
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
		txtBuscar.setToolTipText("Pesquisar RegistroPonto (Nome ou CPF)");
		txtBuscar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtBuscar.setForeground(new Color(255, 255, 255));
		txtBuscar.setBackground(new Color(0, 0, 0));
		txtBuscar.setBounds(83, 76, 144, 20);
		add(txtBuscar);
		txtBuscar.setColumns(10);
		//Mecanismo de busca
		txtBuscar.getDocument().addDocumentListener(
			    new DocumentListener() {
			        @Override
			        public void insertUpdate(DocumentEvent e) {
			            filtrarRegistroPontos();
			        }
			        @Override
			        public void removeUpdate(DocumentEvent e) {
			            filtrarRegistroPontos();
			        }
			        @Override
			        public void changedUpdate(DocumentEvent e) {
			            filtrarRegistroPontos();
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
		List<ColunaTabela<RegistroPonto>> colunas = new ArrayList<>();
		colunas.add(new ColunaTabela<>("Matrícula", RegistroPonto::getMatriculaFunc));
		colunas.add(new ColunaTabela<>("Data", RegistroPonto::getDataRegistro));
		colunas.add(new ColunaTabela<>("Entrada", RegistroPonto::getHoraEntrada));
		colunas.add(new ColunaTabela<>("Intervalo", RegistroPonto::getHoraIntervalo));
		colunas.add(new ColunaTabela<>("Retorno", RegistroPonto::getHoraRetorno));
		colunas.add(new ColunaTabela<>("Saída", RegistroPonto::getHoraSaida));
		model = new TabelaPaginadaModel<>(paginacao.getPagina(), colunas);
		
		//aplica o modelo da tabela paginada TabelaPaginadaModel em TableRegistroPontos
		tableRegistroPontos.setModel(model);
		
		atualizarTabela();
       //Limitar os valores possíveis do spinner para o número total de páginas real
		spinnerPagina.setModel(new SpinnerNumberModel(1, 1, paginacao.getTotalPaginas(), 1));  
		
		JLabel lblNewLabel = new JLabel("Pesquisar:");
		lblNewLabel.setFont(new Font("Tahoma", Font.ITALIC, 14));
		lblNewLabel.setForeground(new Color(124, 77, 255));
		lblNewLabel.setBounds(10, 71, 75, 30);
		add(lblNewLabel);
		
		//Ordenação por data
		btnOrdenar = new JButton("Crescente");
		btnOrdenar.setBorder(new EmptyBorder(0, 0, 0, 0));
		btnOrdenar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnOrdenar.setBackground(new Color(124, 77, 255));
		btnOrdenar.setForeground(new Color(0, 0, 0));
		btnOrdenar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (ordemCrescente) {
			        ordenarPorDataAtual();
			        btnOrdenar.setText("Crescente");
			        
			    } else {
			    	ordenarPorDataAtual();
			        btnOrdenar.setText("Decrescente");
			    }
				
				paginacao.setDados(registroPontosFiltrados);
				paginacao.setPaginaAtual(1);
				spinnerPagina.setValue(1);
			    ordemCrescente = !ordemCrescente;
			    atualizarTabela();
			}
		});
		
		btnOrdenar.setBounds(433, 75, 102, 22);
		add(btnOrdenar);
		
		JLabel lblOrdenar = new JLabel("Ordenar data:");
		lblOrdenar.setForeground(new Color(124, 77, 255));
		lblOrdenar.setFont(new Font("Tahoma", Font.ITALIC, 14));
		lblOrdenar.setBounds(340, 71, 104, 30);
		add(lblOrdenar);
		       		
		//Clicar na linha do registroPonto leva ao MeusPontosPanel correspondente
       tableRegistroPontos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int linha = tableRegistroPontos.getSelectedRow();
				if (linha >= 0) {
					RegistroPonto registroPonto = model.getObjeto(linha);
					menuBase.mostrarPainel(new MeusPontosPanel(menuBase, registroPonto));
				}
			}
		}); 
	}
	
	//Métodos
	
	
	private void atualizarTabela() {
		if (model == null) {
	        return;
	    }
	    model.setDados(paginacao.getPagina());
	    model.fireTableDataChanged();
	}
	private void filtrarRegistroPontos() {
	    registroPontosFiltrados = Pesquisador.pesquisar(registroPontos, txtBuscar.getText(), RegistroPonto::getMatriculaFunc);
	    paginacao.setDados(registroPontosFiltrados);
	    paginacao.setPaginaAtual(1);
	    spinnerPagina.setValue(1);
	    atualizarTabela();
	}
	private void ordenarPorDataAtual() {
	    if (ordemCrescente) {
	        registroPontosFiltrados.sort((a,b) -> b.getDataRegistro().compareTo(a.getDataRegistro()));
	        
	    } else {
	        registroPontosFiltrados.sort((a,b) -> a.getDataRegistro().compareTo(b.getDataRegistro()));
	    }
	}

}

