package br.com.liol.business;

import br.com.liol.entities.Funcionario;
import br.com.liol.entities.Gerente;
import br.com.liol.entities.Instrutor;
import br.com.liol.exceptions.NegocioException;
import br.com.liol.utils.ValidadorDocumento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FuncionarioBO {

    private final List<Funcionario> funcionariosCadastrados = new ArrayList<>();

    public void cadastrar(Funcionario funcionario) throws NegocioException {
        validarFuncionario(funcionario);
        funcionariosCadastrados.add(funcionario);
    }

    public void validarFuncionario(Funcionario funcionario) throws NegocioException {
        if (funcionario == null) {
            throw new NegocioException("Os dados do funcionário não podem ser nulos.");
        }

        validarCpf(funcionario.getCpf());
        validarCpfUnico(funcionario.getCpf());
        validarRegistroProfissional(funcionario);
    }

    public List<Funcionario> listarTodos() {
        return Collections.unmodifiableList(funcionariosCadastrados);
    }

    private void validarCpf(String cpf) throws NegocioException {
        if (cpf == null || cpf.isBlank()) {
            throw new NegocioException("O CPF do funcionário é obrigatório.");
        }

        if (!ValidadorDocumento.isCpfValido(cpf)) {
            throw new NegocioException("O CPF informado é inválido.");
        }
    }

    private void validarCpfUnico(String cpf) throws NegocioException {
        String cpfLimpo = ValidadorDocumento.limparNumeros(cpf);

        for (Funcionario existente : funcionariosCadastrados) {
            String cpfExistenteLimpo = ValidadorDocumento.limparNumeros(existente.getCpf());
            if (cpfLimpo != null && cpfLimpo.equals(cpfExistenteLimpo)) {
                throw new NegocioException("Já existe um funcionário cadastrado com este CPF.");
            }
        }
    }

    private void validarRegistroProfissional(Funcionario funcionario) throws NegocioException {
        if (funcionario instanceof Instrutor) {
            Instrutor instrutor = (Instrutor) funcionario;
            if (!ValidadorDocumento.isRegistroConselhoValido(instrutor.getCref())) {
                throw new NegocioException("O CREF é obrigatório e deve ser válido para o cargo de Instrutor.");
            }
        } else if (funcionario instanceof Gerente) {
            Gerente gerente = (Gerente) funcionario;
            if (!ValidadorDocumento.isRegistroConselhoValido(gerente.getCra())) {
                throw new NegocioException("O CRA é obrigatório e deve ser válido para o cargo de Gerente.");
            }
        }
    }
}