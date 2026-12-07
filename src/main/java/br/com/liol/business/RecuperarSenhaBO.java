package br.com.liol.business;

import java.util.Random;

import br.com.liol.data.FuncionarioDAO;
import br.com.liol.entities.Funcionario;
import br.com.liol.exceptions.NegocioException;
import br.com.liol.exceptions.PersistenciaException;
import br.com.liol.service.EmailService;

public class RecuperarSenhaBO {

	private final FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
	private final EmailService emailService = new EmailService();

	private String emailValidado;
	private String codigoGerado;

	public void solicitarCodigo(String email) throws NegocioException {
		if (email == null || email.trim().isEmpty()) {
			throw new NegocioException("Informe o e-mail cadastrado.");
		}

		String emailLimpo = email.trim();

		try {
			Funcionario funcionario = funcionarioDAO.buscarPorEmail(emailLimpo);

			if (funcionario == null) {
				throw new NegocioException("E-mail não encontrado entre os funcionários cadastrados.");
			}

			String codigo = gerarCodigoVerificacao();
			emailService.enviarCodigoRecuperacao(emailLimpo, codigo);

			this.emailValidado = emailLimpo;
			this.codigoGerado = codigo;
		} catch (NegocioException e) {
			throw e;
		} catch (PersistenciaException e) {
			throw new NegocioException("Erro ao consultar funcionário: " + e.getMessage());
		} catch (Exception e) {
			throw new NegocioException("Erro ao enviar o e-mail: " + e.getMessage());
		}
	}

	public void redefinirSenha(String codigoDigitado, String novaSenha) throws NegocioException {
		if (codigoDigitado == null || codigoDigitado.trim().isEmpty()
				|| novaSenha == null || novaSenha.trim().isEmpty()) {
			throw new NegocioException("Preencha o código de verificação e a nova senha.");
		}

		if (!codigoDigitado.trim().equals(this.codigoGerado)) {
			throw new NegocioException("Código de verificação inválido! Confira o código enviado no seu e-mail.");
		}

		try {
			funcionarioDAO.atualizarSenha(this.emailValidado, novaSenha.trim());
		} catch (PersistenciaException e) {
			throw new NegocioException("Erro ao atualizar a senha: " + e.getMessage());
		}
	}

	private String gerarCodigoVerificacao() {
		Random random = new Random();
		int numero = 100000 + random.nextInt(900000);
		return String.valueOf(numero);
	}
}