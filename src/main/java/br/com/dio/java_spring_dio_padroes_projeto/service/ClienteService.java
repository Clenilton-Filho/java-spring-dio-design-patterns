package br.com.dio.java_spring_dio_padroes_projeto.service;

import br.com.dio.java_spring_dio_padroes_projeto.model.Cliente;

// Interface para operações relacionadas aos clientes
public interface ClienteService {
    Iterable<Cliente> buscarTodos();

    Cliente buscarPorId(Long id);

    void inserir(Cliente cliente);

    void atualizar(Long id, Cliente cliente);

    void deletar(Long id);
}
