package PokeTrainer.PokeTrainer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class PokeTrainerApplication {

	public static void main(String[] args) {
		SpringApplication.run(PokeTrainerApplication.class, args);
	}

}
