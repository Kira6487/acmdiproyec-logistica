package pe.acmdiproyec.logistica.model;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

/**
 * Linea de detalle de un movimiento de inventario. Corresponde con la tabla
 * {@code public.movimiento_detalle}. Sus filas son inmutables: la base de datos
 * impide actualizarlas o borrarlas.
 */

@Getter 
@Setter 
public class MovimientoDetalle {

    private Long idMovimientoDetalle;
    private Long idMovimiento;
    private Producto producto;
    private BigDecimal cantidad;

    /**
     * Stock actual del producto tras el movimiento. No se persiste: se lee de
     * {@code inventario} unicamente para mostrar el efecto de la operacion.
     */
    private BigDecimal stockActual;


}
