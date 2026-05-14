package ni.edu.uam.registro_api.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad JPA que representa un libro registrado en el catalogo.
 */
@Entity
@Table(name = "libros")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    /**
     * Identificador unico del libro generado por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Titulo del libro.
     */
    private String titulo;

    /**
     * Anio en que fue publicado el libro.
     */
    private Integer anioPublicacion;

    /**
     * Genero literario del libro.
     */
    private String genero;

    /**
     * Autor al que pertenece el libro.
     */
    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false)
    private Autor autor;
}
