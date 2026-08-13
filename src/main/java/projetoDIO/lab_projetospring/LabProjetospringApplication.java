package projetoDIO.lab_projetospring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class LabProjetospringApplication {

	public static void main(String[] args) {
		SpringApplication.run(LabProjetospringApplication.class, args);
	}

}
