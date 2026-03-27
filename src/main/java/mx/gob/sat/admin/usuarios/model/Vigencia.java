package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.Date;

@Data
public class Vigencia {
    
    
    private static final long serialVersionUID = 1L;
    

    private Date fechaInicioVigencia;

    private Date fechaFinVigencia;
    

    private Integer blnActivo;


}
