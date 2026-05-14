package ni.edu.uam.registro_api.servicios;

import ni.edu.uam.registro_api.modelos.Autor;
import ni.edu.uam.registro_api.modelos.Libro;
import ni.edu.uam.registro_api.repository.AutorRepository;
import ni.edu.uam.registro_api.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio que centraliza la logica de negocio relacionada con libros.
 */
@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    /**
     * Crea una instancia del servicio con los repositorios requeridos.
     *
     * @param libroRepository repositorio utilizado para acceder a los libros
     * @param autorRepository repositorio utilizado para validar autores
     */
    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    /**
     * Obtiene todos los libros almacenados.
     *
     * @return lista de libros registrados
     */
    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }

    /**
     * Busca un libro por su identificador.
     *
     * @param id identificador del libro
     * @return libro encontrado
     * @throws RuntimeException si no existe un libro con el identificador
     *     indicado
     */
    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
    }

    /**
     * Guarda un libro y lo asocia al autor indicado.
     *
     * @param autorId identificador del autor al que pertenece el libro
     * @param libro libro que se desea persistir
     * @return libro persistido
     * @throws RuntimeException si no existe un autor con el identificador
     *     indicado
     */
    public Libro guardar(Long autorId, Libro libro) {
        Autor autor = autorRepository.findById(autorId)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        libro.setAutor(autor);
        return libroRepository.save(libro);
    }

    /**
     * Actualiza los datos principales de un libro existente.
     *
     * @param id identificador del libro que se desea actualizar
     * @param libroActualizado datos nuevos del libro
     * @return libro actualizado
     * @throws RuntimeException si no existe un libro con el identificador
     *     indicado
     */
    public Libro actualizar(Long id, Libro libroActualizado) {
        Libro libro = obtenerPorId(id);

        libro.setTitulo(libroActualizado.getTitulo());
        libro.setAnioPublicacion(libroActualizado.getAnioPublicacion());
        libro.setGenero(libroActualizado.getGenero());

        return libroRepository.save(libro);
    }

    /**
     * Elimina un libro existente.
     *
     * @param id identificador del libro que se desea eliminar
     * @throws RuntimeException si no existe un libro con el identificador
     *     indicado
     */
    public void eliminar(Long id) {
        Libro libro = obtenerPorId(id);
        libroRepository.delete(libro);
    }
}
