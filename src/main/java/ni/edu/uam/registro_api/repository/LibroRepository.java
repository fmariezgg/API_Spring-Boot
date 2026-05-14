package ni.edu.uam.registro_api.repository;


import ni.edu.uam.registro_api.modelos.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio Spring Data JPA para acceder y persistir entidades
 * {@link Libro}.
 */
public interface LibroRepository extends JpaRepository<Libro, Long> {
}
