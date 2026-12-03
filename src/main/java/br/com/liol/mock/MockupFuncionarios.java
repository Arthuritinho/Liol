package br.com.liol.mock;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.com.liol.entities.Funcionario;
import br.com.liol.entities.Gerente;
import br.com.liol.entities.Instrutor;
import br.com.liol.entities.Recepcionista;
import br.com.liol.entities.enums.StatusFuncionario;

public class MockupFuncionarios {
	
	public static List<Funcionario> listar() {
		
		List<Funcionario> funcionarios = new ArrayList<Funcionario>();
		
		funcionarios.add(criarRecepcionista("Roberto Reis", "111.111.111-11"
				, LocalDate.of(1990, 4, 5), 
				"(81) 91111-1111", "roberto.reis18@example.com", "1234",
				StatusFuncionario.ATIVO));
		
		funcionarios.add(criarInstrutor("Carlos Ribeiro", "222.222.222-22", 
				LocalDate.of(1991, 7, 20), 
				"(81) 92222-2222", "carlos.ribeiro69@example.com", "5678",
				StatusFuncionario.ATIVO, 222222));
		
		funcionarios.add(criarGerente("Marcia Araujo", "333.333.333-33", 
				LocalDate.of(1992, 9, 15), 
				"(81) 93333-3333", "marcia.araujo4@example.com", "9988",
				StatusFuncionario.ATIVO, 333333));
		
		funcionarios.add(criarInstrutor("Pedro Gomes", "444.444.444-44",
				LocalDate.of(1993, 5, 7),
				"(81) 94444-4444", "pedro.gomes73@example.com", "7766",
				StatusFuncionario.FERIAS, 444444));
		
		return funcionarios;
	}
	
	
	private static Recepcionista criarRecepcionista(
			String nome,
            String cpf,
            LocalDate dataNascimento,
            String telefone,
            String email,
            String senha,
            StatusFuncionario status) {
		
		Recepcionista recepcionista = new Recepcionista();
		
		recepcionista.setNomeCompleto(nome);
		recepcionista.setCpf(cpf);
		recepcionista.setDataNasc(dataNascimento);
		recepcionista.setTelefone(telefone);
		recepcionista.setEmail(email);
		recepcionista.setSenhaHash(senha);
		recepcionista.setStatusFuncionario(status);
		
		return recepcionista;
	}
	
	private static Instrutor criarInstrutor(
			String nome,
            String cpf,
            LocalDate dataNascimento,
            String telefone,
            String email,
            String senha,
            StatusFuncionario status,
            int cref) {
		
		Instrutor instrutor = new Instrutor();
		
		instrutor.setNomeCompleto(nome);
		instrutor.setCpf(cpf);
		instrutor.setDataNasc(dataNascimento);
		instrutor.setTelefone(telefone);
		instrutor.setEmail(email);
		instrutor.setSenhaHash(senha);
		instrutor.setStatusFuncionario(status);
		instrutor.setCref(cref);
		
		return instrutor;
	}
	
	private static Gerente criarGerente(
			String nome,
            String cpf,
            LocalDate dataNascimento,
            String telefone,
            String email,
            String senha,
            StatusFuncionario status,
            int cra) {
		
		Gerente gerente = new Gerente();
		
		gerente.setNomeCompleto(nome);
		gerente.setCpf(cpf);
		gerente.setDataNasc(dataNascimento);
		gerente.setTelefone(telefone);
		gerente.setEmail(email);
		gerente.setSenhaHash(senha);
		gerente.setStatusFuncionario(status);
		gerente.setCra(cra);
		
		return gerente;
	}
}
