package ni.edu.uam.registro_api.repository;

import ni.edu.uam.registro_api.modelos.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio Spring Data JPA para acceder y persistir entidades
 * {@link Autor}.
 */
public interface AutorRepository extends JpaRepository<Autor, Long> {
}
