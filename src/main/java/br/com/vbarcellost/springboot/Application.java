package br.com.vbarcellost.springboot;

import br.com.vbarcellost.springboot.domain.Cliente;
import br.com.vbarcellost.springboot.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	CommandLineRunner carregarDados(ClienteRepository clienteRepository) {
		return args -> {
			Cliente cliente = new Cliente();
			cliente.setNome("Vitoria");
			cliente.setCpf("12345678900");
			cliente.setEmail("vitoria@email.com");

			clienteRepository.save(cliente);
			clienteRepository.findAll().forEach(System.out::println);
		};
	}
}
