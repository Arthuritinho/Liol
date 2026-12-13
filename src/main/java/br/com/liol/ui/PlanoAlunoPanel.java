package br.com.liol.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import br.com.liol.business.PagamentoBO;
import br.com.liol.entities.Aluno;
import br.com.liol.entities.Pagamento;
import br.com.liol.entities.enums.StatusMatricula;
import br.com.liol.entities.enums.StatusPagamento;
import br.com.liol.entities.enums.TipoPlano;
import br.com.liol.exceptions.NegocioException;

public class PlanoAlunoPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private MenuBase menuBase;
	private Aluno aluno;
	private JRadioButton rdbtnMensal;
	private JRadioButton rdbtnTrimestral;
	private JRadioButton rdbtnSemestral;
	private JRadioButton rdbtnAnual;
	private JLabel lblValorAtual;
	private JLabel lblVencimento;
	private JLabel lblUltimosPagamentos;
	private JButton btnEditar;
	private JButton btnSalvar;
	private JButton btnRenovar;
	private JButton btnCancelar;
	private JPanel painelListaPagamentos;
	private LocalDate dataVencimento;
	private int proximaPosY = 15;

	public PlanoAlunoPanel(MenuBase menuBase, Aluno aluno) {
		this.menuBase = menuBase;
		this.aluno = aluno;
		setBackground(new Color(0, 0, 0));
		setLayout(null);
		setBounds(0, 0, 960, 540);

		JButton btnVoltar = new JButton("←");
		btnVoltar.setBorder(new LineBorder(new Color(124, 77, 255), 2));
		btnVoltar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnVoltar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnVoltar.setForeground(new Color(124, 77, 255));
		btnVoltar.setBackground(new Color(255, 255, 255));
		btnVoltar.setFocusPainted(false);
		btnVoltar.setBounds(30, 25, 55, 38);
		add(btnVoltar);

		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				menuBase.mostrarPainel(new PerfilAlunoPanel(menuBase, aluno));
			}
		});

		JLabel lblTitulo = new JLabel("Plano do aluno");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(255, 255, 255));
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblTitulo.setBounds(399, 43, 161, 20);
		add(lblTitulo);

		JLabel lblTipoPlano = new JLabel("Tipo do plano");
		lblTipoPlano.setForeground(Color.WHITE);
		lblTipoPlano.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblTipoPlano.setBounds(115, 100, 150, 25);
		add(lblTipoPlano);

		ButtonGroup grupoPlanos = new ButtonGroup();

		rdbtnMensal = new JRadioButton("Mensal");
		rdbtnMensal.setEnabled(false);
		rdbtnMensal.setBackground(Color.BLACK);
		rdbtnMensal.setForeground(Color.WHITE);
		rdbtnMensal.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnMensal.setFocusPainted(false);
		rdbtnMensal.setBounds(175, 138, 130, 28);
		grupoPlanos.add(rdbtnMensal);
		add(rdbtnMensal);

		rdbtnTrimestral = new JRadioButton("Trimestral");
		rdbtnTrimestral.setEnabled(false);
		rdbtnTrimestral.setBackground(Color.BLACK);
		rdbtnTrimestral.setForeground(Color.WHITE);
		rdbtnTrimestral.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnTrimestral.setFocusPainted(false);
		rdbtnTrimestral.setBounds(175, 173, 130, 28);
		grupoPlanos.add(rdbtnTrimestral);
		add(rdbtnTrimestral);

		rdbtnSemestral = new JRadioButton("Semestral");
		rdbtnSemestral.setEnabled(false);
		rdbtnSemestral.setBackground(Color.BLACK);
		rdbtnSemestral.setForeground(Color.WHITE);
		rdbtnSemestral.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnSemestral.setFocusPainted(false);
		rdbtnSemestral.setBounds(175, 208, 130, 28);
		grupoPlanos.add(rdbtnSemestral);
		add(rdbtnSemestral);

		rdbtnAnual = new JRadioButton("Anual");
		rdbtnAnual.setEnabled(false);
		rdbtnAnual.setSelected(true);
		rdbtnAnual.setBackground(Color.BLACK);
		rdbtnAnual.setForeground(Color.WHITE);
		rdbtnAnual.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbtnAnual.setFocusPainted(false);
		rdbtnAnual.setBounds(175, 243, 130, 28);
		grupoPlanos.add(rdbtnAnual);
		add(rdbtnAnual);

		lblValorAtual = new JLabel("Valor atual: R$720,00");
		lblValorAtual.setOpaque(true);
		lblValorAtual.setBackground(new Color(149, 117, 255));
		lblValorAtual.setForeground(Color.WHITE);
		lblValorAtual.setHorizontalAlignment(SwingConstants.CENTER);
		lblValorAtual.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblValorAtual.setBounds(115, 295, 210, 32);
		add(lblValorAtual);

		lblVencimento = new JLabel("Vencimento: 01/2027");
		lblVencimento.setOpaque(true);
		lblVencimento.setBackground(new Color(149, 117, 255));
		lblVencimento.setForeground(Color.WHITE);
		lblVencimento.setHorizontalAlignment(SwingConstants.CENTER);
		lblVencimento.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblVencimento.setBounds(115, 340, 210, 32);
		add(lblVencimento);

		lblUltimosPagamentos = new JLabel("Plano atual:");
		lblUltimosPagamentos.setForeground(Color.WHITE);
		lblUltimosPagamentos.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblUltimosPagamentos.setBounds(415, 100, 450, 25);
		add(lblUltimosPagamentos);

		painelListaPagamentos = new JPanel();
		painelListaPagamentos.setBackground(Color.BLACK);
		painelListaPagamentos.setLayout(null);
		painelListaPagamentos.setPreferredSize(new Dimension(420, 235));

		JScrollPane scrollPagamentos = new JScrollPane(painelListaPagamentos);
		scrollPagamentos.setBounds(415, 138, 450, 235);
		scrollPagamentos.setBorder(new LineBorder(new Color(124, 77, 255), 2, true));
		scrollPagamentos.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
		scrollPagamentos.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPagamentos.getViewport().setBackground(Color.BLACK);
		add(scrollPagamentos);

		btnEditar = new JButton("Editar");
		btnEditar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnEditar.setForeground(new Color(124, 77, 255));
		btnEditar.setBackground(new Color(240, 240, 240));
		btnEditar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnEditar.setBounds(282, 435, 91, 21);
		add(btnEditar);

		btnEditar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				alternarModoEdicao(true);
			}
		});

		btnSalvar = new JButton("Salvar");
		btnSalvar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnSalvar.setForeground(Color.WHITE);
		btnSalvar.setBackground(new Color(125, 77, 255));
		btnSalvar.setBorder(new LineBorder(new Color(124, 77, 255), 2));
		btnSalvar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnSalvar.setFocusPainted(false);
		btnSalvar.setBounds(282, 435, 91, 21);
		btnSalvar.setVisible(false);
		add(btnSalvar);

		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				salvarAlteracaoPlano();
			}
		});

		btnRenovar = new JButton("Renovar");
		btnRenovar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnRenovar.setForeground(new Color(124, 77, 255));
		btnRenovar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnRenovar.setEnabled(true);
		btnRenovar.setBounds(434, 435, 91, 21);
		add(btnRenovar);

		btnRenovar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				renovarPlano();
			}
		});

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnCancelar.setForeground(new Color(124, 77, 255));
		btnCancelar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnCancelar.setEnabled(true);
		btnCancelar.setBounds(586, 435, 91, 21);
		add(btnCancelar);

		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cancelarPlano();
			}
		});

		carregarDadosPlano();
		carregarHistoricoPagamentos();

		if (!eGerenteOuRecepcionista()) {
			btnEditar.setVisible(false);
			btnSalvar.setVisible(false);
			btnRenovar.setVisible(false);
			btnCancelar.setVisible(false);
		}
	}

	private void carregarHistoricoPagamentos() {
		painelListaPagamentos.removeAll();
		proximaPosY = 15;

		if (aluno == null || aluno.getMatriculaAluno() == null || aluno.getMatriculaAluno().isBlank()) {
			lblUltimosPagamentos.setText("Plano atual: Nenhuma parcela registrada");
			painelListaPagamentos.revalidate();
			painelListaPagamentos.repaint();
			return;
		}

		try {
			PagamentoBO bo = new PagamentoBO();

			List<Pagamento> todos = bo.listarPorAluno(aluno.getMatriculaAluno());
			List<Pagamento> parcelasAtuais = bo.listarParcelasPlanoAtual(aluno.getMatriculaAluno(), aluno.getDataInscricao());
			String resumoQuitacao = bo.verificarStatusQuitacao(parcelasAtuais);

			lblUltimosPagamentos.setText("Plano atual: " + resumoQuitacao);
			if (resumoQuitacao.startsWith("100%")) {
				lblUltimosPagamentos.setForeground(new Color(46, 204, 113));
			} else if (parcelasAtuais.isEmpty()) {
				lblUltimosPagamentos.setForeground(Color.WHITE);
			} else {
				lblUltimosPagamentos.setForeground(new Color(241, 196, 15));
			}

			DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM/yyyy");
			for (Pagamento p : todos) {
				String data = (p.getDataPagamento() != null) ? p.getDataPagamento().format(fmt) : "--/----";
				String descricao = (p.getFormaPagamento() != null) ? p.getFormaPagamento() : "Parcela";
				String status = (p.getStatusPagamento() == StatusPagamento.PAGO) ? "Pago" : "Pendente";
				String valor = String.format("R$ %.2f", p.getValorPago());

				adicionarLinhaPagamento(painelListaPagamentos, proximaPosY, p, data, descricao, status, valor);
				proximaPosY += 50;
			}

			painelListaPagamentos.setPreferredSize(new Dimension(420, Math.max(235, proximaPosY + 15)));
			painelListaPagamentos.revalidate();
			painelListaPagamentos.repaint();

		} catch (NegocioException e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void adicionarLinhaPagamento(JPanel container, int posY, Pagamento pagamento, String data, String descricao, String status, String valor) {
		JPanel linha = new JPanel();
		linha.setLayout(null);
		linha.setBackground(Color.BLACK);
		linha.setBounds(0, posY, 425, 32);

		JLabel lblData = new JLabel(data);
		lblData.setOpaque(true);
		lblData.setBackground(new Color(149, 117, 255));
		lblData.setForeground(Color.WHITE);
		lblData.setHorizontalAlignment(SwingConstants.CENTER);
		lblData.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblData.setBounds(6, 2, 68, 28);
		linha.add(lblData);

		JLabel lblDescricao = new JLabel(descricao);
		lblDescricao.setHorizontalAlignment(SwingConstants.CENTER);
		lblDescricao.setForeground(Color.WHITE);
		lblDescricao.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblDescricao.setBounds(78, 2, 112, 28);
		linha.add(lblDescricao);

		JLabel lblStatus = new JLabel(status);
		lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
		lblStatus.setFont(new Font("Tahoma", Font.BOLD, 12));
		if (pagamento.getStatusPagamento() == StatusPagamento.PAGO) {
			lblStatus.setForeground(new Color(46, 204, 113));
		} else {
			lblStatus.setForeground(new Color(241, 196, 15));
		}
		lblStatus.setBounds(192, 2, 64, 28);
		linha.add(lblStatus);

		JLabel lblValor = new JLabel(valor);
		lblValor.setHorizontalAlignment(SwingConstants.RIGHT);
		lblValor.setForeground(Color.WHITE);
		lblValor.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblValor.setBounds(258, 2, 74, 28);
		linha.add(lblValor);

		if (eGerenteOuRecepcionista()) {
			if (pagamento.getStatusPagamento() != StatusPagamento.PAGO) {
				JButton btnPagar = new JButton("Pagar");
				btnPagar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
				btnPagar.setForeground(Color.WHITE);
				btnPagar.setBackground(new Color(39, 174, 96));
				btnPagar.setFont(new Font("Tahoma", Font.BOLD, 11));
				btnPagar.setBorder(new LineBorder(new Color(39, 174, 96), 1));
				btnPagar.setFocusPainted(false);
				btnPagar.setBounds(336, 3, 50, 24);
				linha.add(btnPagar);

				btnPagar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						darBaixaParcela(pagamento);
					}
				});
			}

			JButton btnRemover = new JButton("X");
			btnRemover.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
			btnRemover.setForeground(Color.WHITE);
			btnRemover.setBackground(new Color(180, 50, 50));
			btnRemover.setFont(new Font("Tahoma", Font.BOLD, 12));
			btnRemover.setBorder(new LineBorder(new Color(180, 50, 50), 1));
			btnRemover.setFocusPainted(false);
			btnRemover.setBounds(390, 3, 28, 24);
			linha.add(btnRemover);

			btnRemover.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					int opcao = JOptionPane.showConfirmDialog(
							PlanoAlunoPanel.this,
							"Deseja remover a parcela de " + data + " (" + valor + ") do histórico?",
							"Remover Pagamento",
							JOptionPane.YES_NO_OPTION);
					if (opcao == JOptionPane.YES_OPTION) {
						try {
							new PagamentoBO().excluirPagamento(pagamento.getIdPagamento());
							carregarHistoricoPagamentos();
						} catch (NegocioException ex) {
							JOptionPane.showMessageDialog(PlanoAlunoPanel.this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
			});
		}

		container.add(linha);
	}

	private void darBaixaParcela(Pagamento pagamento) {
		String[] formas = { "Pix", "Cartão", "Dinheiro" };
		String formaEscolhida = (String) JOptionPane.showInputDialog(
				this,
				"Selecione a forma de pagamento para quitar esta parcela (" + String.format("R$ %.2f", pagamento.getValorPago()) + "):",
				"Confirmar Pagamento",
				JOptionPane.QUESTION_MESSAGE,
				null,
				formas,
				formas[0]);

		if (formaEscolhida == null) {
			return;
		}

		try {
			new PagamentoBO().pagarParcela(pagamento.getIdPagamento(), formaEscolhida);
			carregarHistoricoPagamentos();
			JOptionPane.showMessageDialog(this, "Parcela quitada com sucesso!");
		} catch (NegocioException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
		}
	}

	private boolean gerarCobrancaNoBanco(TipoPlano plano) {
		int mesesMax = getMesesPlano(plano);
		double valorTotal = getValorPlano(plano);

		String[] opcoesParcelas = new String[mesesMax];
		for (int i = 1; i <= mesesMax; i++) {
			double valorCada = valorTotal / i;
			if (i == 1) {
				opcoesParcelas[0] = String.format("1x de R$ %.2f (À vista)", valorCada);
			} else {
				opcoesParcelas[i - 1] = String.format("%dx de R$ %.2f", i, valorCada);
			}
		}

		String condicao = (String) JOptionPane.showInputDialog(
				this,
				"Escolha o parcelamento do plano " + getNomePlano(plano) + ":",
				"Condição de Pagamento",
				JOptionPane.QUESTION_MESSAGE,
				null,
				opcoesParcelas,
				opcoesParcelas[0]);

		if (condicao == null) {
			return false;
		}

		int quantidadeParcelas = Integer.parseInt(condicao.split("x")[0]);

		String[] formas;
		if (quantidadeParcelas > 1) {
			formas = new String[] { "Cartão de Crédito" };
		} else {
			formas = new String[] { "Pix", "Cartão de Crédito", "Cartão de Débito", "Dinheiro" };
		}

		String formaPagamento = (String) JOptionPane.showInputDialog(
				this,
				"Selecione a forma de pagamento:",
				"Forma de Pagamento",
				JOptionPane.QUESTION_MESSAGE,
				null,
				formas,
				formas[0]);

		if (formaPagamento == null) {
			return false;
		}

		try {
			new PagamentoBO().gerarParcelas(aluno.getMatriculaAluno(), plano, quantidadeParcelas, formaPagamento);
			carregarHistoricoPagamentos();
			return true;
		} catch (NegocioException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro ao gerar parcelas", JOptionPane.ERROR_MESSAGE);
			return false;
		}
	}

	private void alternarModoEdicao(boolean editando) {
		rdbtnMensal.setEnabled(editando);
		rdbtnTrimestral.setEnabled(editando);
		rdbtnSemestral.setEnabled(editando);
		rdbtnAnual.setEnabled(editando);

		btnEditar.setVisible(!editando);
		btnSalvar.setVisible(editando);
		btnRenovar.setEnabled(!editando && podeRenovar());
		btnCancelar.setEnabled(!editando);
	}

	private void carregarDadosPlano() {
		if (aluno == null) {
			aluno = new Aluno();
		}

		TipoPlano planoAtual = aluno.getTipoPlano();
		if (planoAtual == null) {
			planoAtual = TipoPlano.ANUAL;
			aluno.setTipoPlano(planoAtual);
		}

		selecionarRadioPlano(planoAtual);

		if (aluno.getDataInscricao() != null) {
			dataVencimento = aluno.getDataInscricao().plusMonths(getMesesPlano(planoAtual));
		} else {
			dataVencimento = LocalDate.of(2027, 1, 1);
		}

		atualizarEtiquetasPlano(planoAtual);

		if (aluno.getMatricula() == StatusMatricula.CANCELADA) {
			lblVencimento.setText("Status: Cancelado");
			lblVencimento.setBackground(new Color(180, 50, 50));
			btnEditar.setEnabled(false);
			btnRenovar.setEnabled(false);
			btnCancelar.setEnabled(false);
		} else {
			btnRenovar.setEnabled(podeRenovar());
		}
	}

	private void salvarAlteracaoPlano() {
		TipoPlano novoPlano = getPlanoSelecionado();

		if (novoPlano == aluno.getTipoPlano()) {
			alternarModoEdicao(false);
			return;
		}

		String nomePlano = getNomePlano(novoPlano);
		String valorFormatado = String.format("R$ %.2f", getValorPlano(novoPlano));

		int opcao = JOptionPane.showConfirmDialog(
				this,
				"Substituir o plano atual pelo plano " + nomePlano + " (" + valorFormatado + ")?\nAs parcelas pendentes do plano anterior serão removidas.",
				"Substituir Plano",
				JOptionPane.YES_NO_OPTION);

		if (opcao != JOptionPane.YES_OPTION) {
			selecionarRadioPlano(aluno.getTipoPlano());
			alternarModoEdicao(false);
			return;
		}

		try {
			new PagamentoBO().removerParcelasPendentes(aluno.getMatriculaAluno());
		} catch (NegocioException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
			return;
		}

		aluno.setTipoPlano(novoPlano);
		aluno.setDataInscricao(LocalDate.now());
		aluno.setMatricula(StatusMatricula.ATIVA);

		dataVencimento = LocalDate.now().plusMonths(getMesesPlano(novoPlano));
		atualizarEtiquetasPlano(novoPlano);
		gerarCobrancaNoBanco(novoPlano);

		alternarModoEdicao(false);
		JOptionPane.showMessageDialog(this, "Plano substituído para " + nomePlano + " com sucesso!");
	}

	private void selecionarRadioPlano(TipoPlano plano) {
		switch (plano) {
		case MENSAL:
			rdbtnMensal.setSelected(true);
			break;
		case TRIMESTRAL:
			rdbtnTrimestral.setSelected(true);
			break;
		case SEMESTRAL:
			rdbtnSemestral.setSelected(true);
			break;
		default:
			rdbtnAnual.setSelected(true);
			break;
		}
	}

	private void renovarPlano() {
		TipoPlano planoAtual = getPlanoSelecionado();

		String[] opcoesPlanos = {
			"Mensal - R$ 60,00",
			"Trimestral - R$ 180,00",
			"Semestral - R$ 360,00",
			"Anual - R$ 720,00"
		};

		int indicePadrao = 0;
		switch (planoAtual) {
		case TRIMESTRAL:
			indicePadrao = 1;
			break;
		case SEMESTRAL:
			indicePadrao = 2;
			break;
		case ANUAL:
			indicePadrao = 3;
			break;
		default:
			indicePadrao = 0;
			break;
		}

		String escolha = (String) JOptionPane.showInputDialog(
				this,
				"Para qual plano o aluno deseja renovar?",
				"Escolher Plano para Renovação",
				JOptionPane.QUESTION_MESSAGE,
				null,
				opcoesPlanos,
				opcoesPlanos[indicePadrao]);

		if (escolha == null) {
			return;
		}

		TipoPlano planoEscolhido;
		if (escolha.startsWith("Mensal")) {
			planoEscolhido = TipoPlano.MENSAL;
		} else if (escolha.startsWith("Trimestral")) {
			planoEscolhido = TipoPlano.TRIMESTRAL;
		} else if (escolha.startsWith("Semestral")) {
			planoEscolhido = TipoPlano.SEMESTRAL;
		} else {
			planoEscolhido = TipoPlano.ANUAL;
		}

		int meses = getMesesPlano(planoEscolhido);
		LocalDate baseRenovacao = dataVencimento.isAfter(LocalDate.now()) ? dataVencimento : LocalDate.now();
		LocalDate novoVencimento = baseRenovacao.plusMonths(meses);

		String dataFormatada = novoVencimento.format(DateTimeFormatter.ofPattern("MM/yyyy"));
		String valorFormatado = String.format("R$ %.2f", getValorPlano(planoEscolhido));

		int opcao = JOptionPane.showConfirmDialog(
				this,
				"Confirmar renovação para o plano " + getNomePlano(planoEscolhido) + " (" + valorFormatado + ")?\nNovo vencimento: " + dataFormatada,
				"Renovar Plano",
				JOptionPane.YES_NO_OPTION);

		if (opcao == JOptionPane.YES_OPTION) {
			boolean cobrancaGerada = gerarCobrancaNoBanco(planoEscolhido);
			if (!cobrancaGerada) {
				return;
			}

			dataVencimento = novoVencimento;
			aluno.setTipoPlano(planoEscolhido);
			aluno.setDataInscricao(LocalDate.now());
			aluno.setMatricula(StatusMatricula.ATIVA);

			selecionarRadioPlano(planoEscolhido);
			atualizarEtiquetasPlano(planoEscolhido);

			btnRenovar.setEnabled(podeRenovar());
			JOptionPane.showMessageDialog(this, "Plano renovado para " + getNomePlano(planoEscolhido) + " com sucesso até " + dataFormatada + "!");
		}
	}
	private void cancelarPlano() {
		int opcao = JOptionPane.showConfirmDialog(
				this,
				"Tem certeza que deseja cancelar o plano deste aluno?\nA matrícula será marcada como CANCELADA.",
				"Cancelar Plano",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.WARNING_MESSAGE);

		if (opcao == JOptionPane.YES_OPTION) {
			aluno.setMatricula(StatusMatricula.CANCELADA);
			lblVencimento.setText("Status: Cancelado");
			lblVencimento.setBackground(new Color(180, 50, 50));

			btnEditar.setEnabled(false);
			btnRenovar.setEnabled(false);
			btnCancelar.setEnabled(false);

			JOptionPane.showMessageDialog(this, "Plano cancelado com sucesso.");
		}
	}

	private boolean podeRenovar() {
		if (aluno.getMatricula() == StatusMatricula.CANCELADA || dataVencimento == null) {
			return false;
		}
		long diasRestantes = ChronoUnit.DAYS.between(LocalDate.now(), dataVencimento);
		return diasRestantes <= 30;
	}

	private void atualizarEtiquetasPlano(TipoPlano plano) {
		lblValorAtual.setText(String.format("Valor atual: R$ %.2f", getValorPlano(plano)));
		lblVencimento.setBackground(new Color(149, 117, 255));
		lblVencimento.setText("Vencimento: " + dataVencimento.format(DateTimeFormatter.ofPattern("MM/yyyy")));
	}

	private TipoPlano getPlanoSelecionado() {
		if (rdbtnMensal.isSelected()) return TipoPlano.MENSAL;
		if (rdbtnTrimestral.isSelected()) return TipoPlano.TRIMESTRAL;
		if (rdbtnSemestral.isSelected()) return TipoPlano.SEMESTRAL;
		return TipoPlano.ANUAL;
	}

	private int getMesesPlano(TipoPlano plano) {
		switch (plano) {
		case MENSAL: return 1;
		case TRIMESTRAL: return 3;
		case SEMESTRAL: return 6;
		default: return 12;
		}
	}

	private double getValorPlano(TipoPlano plano) {
		switch (plano) {
		case MENSAL: return 60.00;
		case TRIMESTRAL: return 180.00;
		case SEMESTRAL: return 360.00;
		default: return 720.00;
		}
	}

	private boolean eGerenteOuRecepcionista() {
		return (menuBase instanceof MenuGerentePanel) || (menuBase instanceof MenuRecepcionistaPanel);
	}

	private String getNomePlano(TipoPlano plano) {
		switch (plano) {
		case MENSAL:
			return "Mensal";
		case TRIMESTRAL:
			return "Trimestral";
		case SEMESTRAL:
			return "Semestral";
		default:
			return "Anual";
		}
	}
}