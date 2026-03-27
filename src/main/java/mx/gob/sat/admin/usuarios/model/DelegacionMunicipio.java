
package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 *
 * @author softtek
 */
@Data
public class DelegacionMunicipio {

    private static final long serialVersionUID = 1L;

    private String clave;

    private String nombre;

    private Date fechaCaptura;


    private Vigencia vigencia ;

    private EntidadFederativa entidadFederativa;

    private List<Colonia> colonias;

}
