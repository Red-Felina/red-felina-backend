package com.redfelina.red_felina_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class RedFelinaBackendApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure()
                       .directory("d:\\Femcoders\\red_felina\\red-felina-backend")
                       .load();
		System.setProperty("DB_URL", dotenv.get("DB_URL"));
        System.setProperty("DB_USER", dotenv.get("DB_USER"));
        System.setProperty("DB_PASS", dotenv.get("DB_PASS"));
		System.setProperty("JWT_SECRET", dotenv.get("JWT_SECRET"));
		System.setProperty("JWT_EXPIRATION_MS", dotenv.get("JWT_EXPIRATION_MS"));
		SpringApplication.run(RedFelinaBackendApplication.class, args);
	}

}
