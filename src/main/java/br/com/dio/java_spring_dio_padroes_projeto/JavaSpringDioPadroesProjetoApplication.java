package br.com.dio.java_spring_dio_padroes_projeto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class JavaSpringDioPadroesProjetoApplication {
    // As operações vão ser executadas a partir da página do swagger do projeto
    // http://localhost:8080/swagger-ui.html

	public static void main(String[] args) {
		SpringApplication.run(JavaSpringDioPadroesProjetoApplication.class, args);
	}
}
