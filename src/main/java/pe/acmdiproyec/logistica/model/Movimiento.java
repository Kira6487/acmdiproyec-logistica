package pe.acmdiproyec.logistica.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * Movimiento de inventario, cabecera del conjunto de {@link MovimientoDetalle}.
 * Corresponde con la tabla {@code public.movimientos}.
 *
 * Solo existen dos estados: {@code VIGENTE} y {@code ANULADO}; el esquema no
 * contempla borradores. La anulacion exige usuario, fecha y motivo.
 */

@Getter 
@Setter 
public class Movimiento {

    private Long idMovimiento;
    private String codigo;
    private MotivoMovimiento motivoMovimiento;
    private Usuario usuario;
    private OffsetDateTime fechaMovimiento;
    private String tipo;
    private String estado;
    private String observacion;
    private Usuario usuarioAnulacion;
    private OffsetDateTime fechaAnulacion;
    private String motivoAnulacion;
    private List<MovimientoDetalle> detalles = new ArrayList<>();


    /** Cantidad total de unidades involucradas en el movimiento. */
    public BigDecimal getTotalCantidad() {
        return detalles.stream()
                .map(MovimientoDetalle::getCantidad)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
