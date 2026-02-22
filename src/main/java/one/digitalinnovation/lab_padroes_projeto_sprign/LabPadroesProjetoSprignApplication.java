package one.digitalinnovation.lab_padroes_projeto_sprign;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class LabPadroesProjetoSprignApplication {

	public static void main(String[] args) {

        SpringApplication.run(LabPadroesProjetoSprignApplication.class, args);
	}

}
