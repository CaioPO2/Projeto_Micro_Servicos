package com.exercicio.vendas.online;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServiceAlunosApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigServiceAlunosApplication.class, args);
	}

}
