package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class Dependencia {

    private static final long serialVersionUID = 1L;


    private Integer idDependencia;

    private String nombre;

    private String acronimo;

    private Calendario calendario;    

    private Date fechaCaptura;



    private Integer blnTramitesVu;
    

    private boolean asignado;

    private List<Parametro> parametros;

    private Vigencia vigencia;

    

}
