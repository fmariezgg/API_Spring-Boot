package ni.edu.uam.registro_api.controladores;

import ni.edu.uam.registro_api.modelos.Autor;
import ni.edu.uam.registro_api.servicios.AutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST que expone las operaciones CRUD para la entidad
 * {@link Autor}.
 */
@RestController
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService autorService;

    /**
     * Crea una instancia del controlador con el servicio de autores.
     *
     * @param autorService servicio encargado de la logica de autores
     */
    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    /**
     * Obtiene todos los autores registrados.
     *
     * @return lista de autores disponibles
     */
    @GetMapping
    public List<Autor> obtenerTodos() {
        return autorService.obtenerTodos();
    }

    /**
     * Busca un autor por su identificador.
     *
     * @param id identificador del autor
     * @return autor encontrado
     */
    @GetMapping("/{id}")
    public Autor obtenerPorId(@PathVariable Long id) {
        return autorService.obtenerPorId(id);
    }

    /**
     * Registra un nuevo autor.
     *
     * @param autor datos del autor que se desea guardar
     * @return autor guardado con su identificador generado
     */
    @PostMapping
    public Autor guardar(@RequestBody Autor autor) {
        return autorService.guardar(autor);
    }

    /**
     * Actualiza los datos de un autor existente.
     *
     * @param id identificador del autor que se desea actualizar
     * @param autor datos nuevos del autor
     * @return autor actualizado
     */
    @PutMapping("/{id}")
    public Autor actualizar(@PathVariable Long id, @RequestBody Autor autor) {
        return autorService.actualizar(id, autor);
    }

    /**
     * Elimina un autor por su identificador.
     *
     * @param id identificador del autor que se desea eliminar
     * @return mensaje de confirmacion de la eliminacion
     */
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        autorService.eliminar(id);
        return "Autor eliminado correctamente";
    }
}
