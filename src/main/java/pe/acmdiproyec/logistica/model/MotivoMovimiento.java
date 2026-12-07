package pe.acmdiproyec.logistica.model;

import lombok.Getter;
import lombok.Setter;

/**
 * Motivo de un movimiento de inventario. Corresponde con la tabla
 * {@code public.motivos_movimiento}. El {@code tipo} define si el movimiento es
 * de entrada o de salida y debe coincidir con el del movimiento.
 */

@Getter 
@Setter 
public class MotivoMovimiento {

    /** Valores admitidos por el enum {@code public.tipo_movimiento}. */
    public static final String TIPO_ENTRADA = "ENTRADA";
    public static final String TIPO_SALIDA = "SALIDA";

    private Long idMotivoMovimiento;
    private String codigo;
    private String nombre;
    private String tipo;
    private String descripcion;
    private boolean activo;

}
