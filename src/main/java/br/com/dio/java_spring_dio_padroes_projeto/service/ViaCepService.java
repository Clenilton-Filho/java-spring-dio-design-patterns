package br.com.dio.java_spring_dio_padroes_projeto.service;

import br.com.dio.java_spring_dio_padroes_projeto.model.Endereco;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

// Cliente Feign para consumir a API do ViaCEP para consulta de endereços por CEP
@FeignClient(name = "viacep", url = "https://viacep.com.br/ws/")
public interface ViaCepService {

    // GET para consultar o endereço pelo CEP
    @GetMapping("/{cep}/json/")
    Endereco consultarCep(@PathVariable("cep") String cep);
}
