package ies.pio.baroja.dam2.accesodatos.videojuegos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VideojuegosMvcApplication {

	public static void main(String[] args) {
		System.setProperty("java.awt.headless", "false");
		SpringApplication.run(VideojuegosMvcApplication.class, args);
	}

}
