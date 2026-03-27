package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

@Data
public class ReferenciasRoles  {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    
    private String nombreUsuario;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCompletoUsuario;
    private String claveRol;
    private String descripcionRol;
    private String claveUsuario;
    private String idDependencia;
    private String nombreDependencia;
    private String claveUnidadAdministrativa;
    private String nombreUnidadAdministrativa;
    private String idTramite;
    private String descripcionServicio;
    private String descripcionSubServicio;
    private String descripcionModalidad;
    private String nombreTramite;
    

}
