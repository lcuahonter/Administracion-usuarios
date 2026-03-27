
package mx.gob.sat.admin.usuarios.model;

import java.util.Date;
import java.util.List;


public class EntidadFederativa  {

    private static final long serialVersionUID = 1L;


    private String clave;


    private String nombre;

    private Date fechaCaptura;


    private String claveEnIDC;

    private Pais pais;

    private List<DelegacionMunicipio> delegacionMunicipio;

    private Vigencia vigencia;
    

}
