package ni.edu.uam.registro_api.servicios;

import ni.edu.uam.registro_api.repository.AutorRepository;
import ni.edu.uam.registro_api.modelos.Autor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que centraliza la logica de negocio relacionada con autores.
 */
@Service
public class AutorService {

    private final AutorRepository autorRepository;

    /**
     * Crea una instancia del servicio con el repositorio de autores.
     *
     * @param autorRepository repositorio utilizado para acceder a los autores
     */
    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    /**
     * Obtiene todos los autores almacenados.
     *
     * @return lista de autores registrados
     */
    public List<Autor> obtenerTodos() {
        return autorRepository.findAll();
    }

    /**
     * Busca un autor por su identificador.
     *
     * @param id identificador del autor
     * @return autor encontrado
     * @throws RuntimeException si no existe un autor con el identificador
     *     indicado
     */
    public Autor obtenerPorId(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
    }

    /**
     * Guarda un autor nuevo o actualiza uno existente.
     *
     * @param autor autor que se desea persistir
     * @return autor persistido
     */
    public Autor guardar(Autor autor) {
        return autorRepository.save(autor);
    }

    /**
     * Actualiza los datos principales de un autor existente.
     *
     * @param id identificador del autor que se desea actualizar
     * @param autorActualizado datos nuevos del autor
     * @return autor actualizado
     * @throws RuntimeException si no existe un autor con el identificador
     *     indicado
     */
    public Autor actualizar(Long id, Autor autorActualizado) {
        Autor autor = obtenerPorId(id);

        autor.setNombre(autorActualizado.getNombre());
        autor.setNacionalidad(autorActualizado.getNacionalidad());

        return autorRepository.save(autor);
    }

    /**
     * Elimina un autor existente.
     *
     * @param id identificador del autor que se desea eliminar
     * @throws RuntimeException si no existe un autor con el identificador
     *     indicado
     */
    public void eliminar(Long id) {
        Autor autor = obtenerPorId(id);
        autorRepository.delete(autor);
    }
}
