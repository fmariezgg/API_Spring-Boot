package ni.edu.uam.registro_api.controladores;

import ni.edu.uam.registro_api.modelos.Libro;
import ni.edu.uam.registro_api.servicios.LibroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST que expone las operaciones CRUD para la entidad
 * {@link Libro}.
 */
@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    /**
     * Crea una instancia del controlador con el servicio de libros.
     *
     * @param libroService servicio encargado de la logica de libros
     */
    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    /**
     * Obtiene todos los libros registrados.
     *
     * @return lista de libros disponibles
     */
    @GetMapping
    public List<Libro> obtenerTodos() {
        return libroService.obtenerTodos();
    }

    /**
     * Busca un libro por su identificador.
     *
     * @param id identificador del libro
     * @return libro encontrado
     */
    @GetMapping("/{id}")
    public Libro obtenerPorId(@PathVariable Long id) {
        return libroService.obtenerPorId(id);
    }

    /**
     * Registra un nuevo libro y lo asocia a un autor existente.
     *
     * @param autorId identificador del autor al que pertenece el libro
     * @param libro datos del libro que se desea guardar
     * @return libro guardado con su identificador generado
     */
    @PostMapping("/autor/{autorId}")
    public Libro guardar(@PathVariable Long autorId, @RequestBody Libro libro) {
        return libroService.guardar(autorId, libro);
    }

    /**
     * Actualiza los datos de un libro existente.
     *
     * @param id identificador del libro que se desea actualizar
     * @param libro datos nuevos del libro
     * @return libro actualizado
     */
    @PutMapping("/{id}")
    public Libro actualizar(@PathVariable Long id, @RequestBody Libro libro) {
        return libroService.actualizar(id, libro);
    }

    /**
     * Elimina un libro por su identificador.
     *
     * @param id identificador del libro que se desea eliminar
     * @return mensaje de confirmacion de la eliminacion
     */
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return "Libro eliminado correctamente";
    }
}
