package ni.edu.uam.registro_api;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * Inicializador requerido para desplegar la aplicacion como archivo WAR en un
 * contenedor de servlets externo.
 */
public class ServletInitializer extends SpringBootServletInitializer {

	/**
	 * Configura las fuentes de la aplicacion Spring Boot cuando se despliega en
	 * un contenedor externo.
	 *
	 * @param application constructor de la aplicacion Spring
	 * @return constructor configurado con la clase principal de la aplicacion
	 */
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(BibliotecaApiApplication.class);
	}

}
