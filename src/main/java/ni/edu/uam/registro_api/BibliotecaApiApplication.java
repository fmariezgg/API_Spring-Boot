package ni.edu.uam.registro_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion Spring Boot para la API de biblioteca.
 */
@SpringBootApplication
public class BibliotecaApiApplication {

	/**
	 * Punto de entrada de la aplicacion.
	 *
	 * @param args argumentos de linea de comandos recibidos por Spring Boot
	 */
	public static void main(String[] args) {
		SpringApplication.run(BibliotecaApiApplication.class, args);
	}
}
