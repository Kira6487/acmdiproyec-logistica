package pe.acmdiproyec.logistica.dto;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class UsuarioResponseDto {

    private Long idUsuario;
    private String codigo;
    private String nombres;
    private String apellidos;
    private String correo;
    private String rolCodigo;
    private String rolNombre;
    private boolean activo;

}