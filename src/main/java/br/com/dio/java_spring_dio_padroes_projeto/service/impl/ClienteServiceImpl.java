package br.com.dio.java_spring_dio_padroes_projeto.service.impl;

import br.com.dio.java_spring_dio_padroes_projeto.model.Cliente;
import br.com.dio.java_spring_dio_padroes_projeto.model.ClienteRepository;
import br.com.dio.java_spring_dio_padroes_projeto.model.EnderecoRepository;
import br.com.dio.java_spring_dio_padroes_projeto.service.ClienteService;
import br.com.dio.java_spring_dio_padroes_projeto.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    ClienteRepository clienteRepository;

    @Autowired
    EnderecoRepository enderecoRepository;

    @Autowired
    ViaCepService viaCepService;

    @Override
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        // retorna o cliente buscando pelo id no repositório ou null caso não ache
        var cliente = clienteRepository.findById(id);
        return cliente.orElse(null);
    }

    @Override
    public void inserir(Cliente cliente) {
        verificarCep(cliente);

        // Salvando o cliente no repositório de clientes
        clienteRepository.save(cliente);
    }

    private void verificarCep(Cliente cliente) {
        var cep = cliente.getEndereco().getCep();

        // verifica se o endereço, que é buscado pelo cep, existe no repositório
        if (!enderecoRepository.existsById(cep)){
            // Caso não, consulta o endereço pelo viaCep e atribui ao cliente
            // Além de adicionar o endereço ao repositório
            var novoEndereco =  viaCepService.consultarCep(cep);
            cliente.setEndereco(novoEndereco);
            enderecoRepository.save(novoEndereco);
        }
    }

    @Override
    public void atualizar(Long id, Cliente cliente) {
        // só tenta atualizar caso exista cliente no repositório com o id fornecido
        if (clienteRepository.existsById(id)){
            verificarCep(cliente);
            clienteRepository.save(cliente);
        }
    }

    @Override
    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }
}
