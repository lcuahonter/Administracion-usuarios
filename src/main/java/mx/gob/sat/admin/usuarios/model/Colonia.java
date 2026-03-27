
package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.Date;

@Data
public class Colonia {

    private static final long serialVersionUID = 1L;

    private String clave;

    private String nombre;

    private Date fechaCaptura;

    private DelegacionMunicipio delegacionMunicipio;
    

    private Localidad localidad;

    private String cp;

    private Vigencia vigencia ;

	private Pais pais;

	private EntidadFederativa estado;

}
