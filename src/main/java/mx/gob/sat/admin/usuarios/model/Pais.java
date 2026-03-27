
package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

import java.util.Date;

@Data
public class Pais  {

    private static final long serialVersionUID = 1L;

    private Vigencia vigencia;

    private String clave;

    private String nombre;

    private Date fechaCaptura;

    private Moneda moneda;

    private String cvePaisWco;

    private String nombreAlterno;
    


}
