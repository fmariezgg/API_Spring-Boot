package ni.edu.uam.registro_api.modelos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA que representa a un autor dentro del catalogo de biblioteca.
 */
@Entity
@Table(name = "autores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Autor {

    /**
     * Identificador unico del autor generado por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre completo del autor.
     */
    private String nombre;

    /**
     * Nacionalidad del autor.
     */
    private String nacionalidad;

    /**
     * Libros asociados al autor.
     *
     * <p>Se ignora en la serializacion JSON para evitar referencias circulares
     * al exponer autores desde la API.</p>
     */
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Libro> libros = new ArrayList<>();
}
