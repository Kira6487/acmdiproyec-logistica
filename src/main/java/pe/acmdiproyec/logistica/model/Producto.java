package pe.acmdiproyec.logistica.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

/**
 * Producto del almacen. Corresponde con la tabla {@code public.productos}.
 * La categoria y la unidad de medida son obligatorias y se cargan desde sus
 * propias tablas.
 */
@Getter 
@Setter 
public class Producto {

    private Long idProducto;
    private Categoria categoria;
    private UnidadMedida unidadMedida;
    private String codigo;
    private String nombre;
    private String descripcion;
    private BigDecimal stockMinimo;
    private boolean activo;

}
