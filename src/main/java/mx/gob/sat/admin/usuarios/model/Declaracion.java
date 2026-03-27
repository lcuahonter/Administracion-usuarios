package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.Date;

@Data
public class Declaracion  {

    private static final long serialVersionUID = 1L;

    private String clave;

    private String descripcion;

    private Date fechaCaptura;

    private String referencia;

    private Vigencia vigencia;


}
