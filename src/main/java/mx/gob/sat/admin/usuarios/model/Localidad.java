
package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

import java.util.Date;

@Data
public class Localidad {

    private static final long serialVersionUID = 1L;

    private String clave;

    private String nombre;

    private Date fechaCaptura;

    private Date fechaFinVigencia;

    private DelegacionMunicipio delegacionMunicipio;

	private Pais pais;

	private EntidadFederativa estado;


}
