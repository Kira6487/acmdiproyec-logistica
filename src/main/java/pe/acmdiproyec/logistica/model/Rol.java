package pe.acmdiproyec.logistica.model;

import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class Rol {

    private Long idRol;
    private String codigo;
    private String nombre;
    private String descripcion;
    private boolean activo;

}