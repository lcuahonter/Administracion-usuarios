package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.Date;

@Data
public class Parametro {

    private static final long serialVersionUID = 1L;

    private String clave;

    private String descripcion;

    private String valor;

    private Boolean booleanoActivo;

    private Dependencia dependencia;

    private Date fechaInicioVigencia;

    private Date fechaFinVigencia;

    
}
