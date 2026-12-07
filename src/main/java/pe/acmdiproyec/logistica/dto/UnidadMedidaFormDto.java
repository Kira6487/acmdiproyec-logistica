package pe.acmdiproyec.logistica.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Formulario de alta y edicion de unidades de medida. Las restricciones
 * reflejan las columnas de {@code public.unidades_medida}:
 * {@code codigo varchar(20) not null unique}, {@code nombre varchar(100) not
 * null unique} y {@code abreviatura varchar(20) not null unique}.
 */

@Getter 
@Setter 
public class UnidadMedidaFormDto {

    private Long idUnidadMedida;

    @NotBlank(message = "El codigo es obligatorio.")
    @Size(max = 20, message = "El codigo no puede superar 20 caracteres.")
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres.")
    private String nombre;

    @NotBlank(message = "La abreviatura es obligatoria.")
    @Size(max = 20, message = "La abreviatura no puede superar 20 caracteres.")
    private String abreviatura;

    private boolean activo = true;
}
