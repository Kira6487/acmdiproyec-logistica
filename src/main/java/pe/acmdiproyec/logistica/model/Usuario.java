package pe.acmdiproyec.logistica.model;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class Usuario {

    private Long idUsuario;
    private Rol rol;
    private String codigo;
    private String nombres;
    private String apellidos;
    private String correo;
    private String passwordHash;
    private boolean activo;

}