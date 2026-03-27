
package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class Moneda {

    private static final long serialVersionUID = 1L;

    private Vigencia vigencia;

    private String clave;

    private String nombre;

    private Date fechaCaptura;

    private List<EquivalenciaAelc> equivalenciaAelc;

    
}
