package br.com.liol.business;

import java.util.List;

import br.com.liol.entities.Funcionario;
import br.com.liol.entities.enums.StatusFuncionario;
import br.com.liol.exceptions.NegocioException;
import br.com.liol.mock.MockupFuncionarios;

public class LoginBO {
	
	public static void logar(String email, String senha) throws NegocioException {
		// TODO: Substituir os métodos do Mockup pelos métodos da camada de dados
		List<Funcionario> funcionarios = MockupFuncionarios.listar();
		Funcionario funcionarioLogado = null;
		
		for (Funcionario funcionario : funcionarios) {
				
			if (email == funcionario.getEmail() & senha == funcionario.getSenhaHash()) {		// Checa se a senha e e-mail são do funcionário do loop atual
				
				if (funcionario.getStatusFuncionario() != StatusFuncionario.ATIVO) {			// Checa se o funcionário está ativo
					throw new NegocioException("Usuário não disponível.");
				}
				
				funcionarioLogado = funcionario;
				break;
				
			}
		}
		
		if (funcionarioLogado == null) {
			throw new NegocioException("Usuário não encontrado.");
		}
		
		SessaoUsuario.iniciarSessao(funcionarioLogado);		// Armazena o funcionário logado na sessão
		
	}
	
	public static void deslogar() {
		SessaoUsuario.encerrarSessao();
	}
}
