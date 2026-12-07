package pe.acmdiproyec.logistica.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Categoria de productos. Corresponde con la tabla {@code public.categorias}
 * de la base de datos.
 */

@Getter 
@Setter
public class Categoria {

    private Long idCategoria;
    private String codigo;
    private String nombre;
    private String descripcion;
    private boolean activo;
}
