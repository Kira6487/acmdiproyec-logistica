package pe.acmdiproyec.logistica.model;

import lombok.Getter;
import lombok.Setter;

/**
 * Unidad de medida de los productos. Corresponde con la tabla
 * {@code public.unidades_medida} de la base de datos.
 */

@Setter 
@Getter 
public class UnidadMedida {

    private Long idUnidadMedida;
    private String codigo;
    private String nombre;
    private String abreviatura;
    private boolean activo;

}
