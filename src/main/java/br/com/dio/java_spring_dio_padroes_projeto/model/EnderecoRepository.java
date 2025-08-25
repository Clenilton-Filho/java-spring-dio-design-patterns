package br.com.dio.java_spring_dio_padroes_projeto.model;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

// Repositório para endereços, com operações CRUD. Gerenciado pelo Spring Data JPA
@Repository
public interface EnderecoRepository extends CrudRepository<Endereco, String> {
}
