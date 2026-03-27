package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

@Data
public class NodoTramite{

    private static final long serialVersionUID = 1L;
    
    private Integer idTipoTramite;
    private String descripcionModalidad;
    private Integer claveSuplencia;
    private Boolean seleccion;
    private Integer nivelRol;

    private Integer nivel;
    private Integer parentId;
    private boolean isLeaf;
    private boolean expanded = false;

    
    
}
