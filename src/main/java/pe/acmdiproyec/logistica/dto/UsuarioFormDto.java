package pe.acmdiproyec.logistica.dto;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class UsuarioFormDto {

    private Long idRol;
    private String codigo;
    private String nombres;
    private String apellidos;
    private String correo;
    private String password;
    private boolean activo = true;
}