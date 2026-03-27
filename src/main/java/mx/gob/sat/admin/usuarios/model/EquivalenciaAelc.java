
package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class EquivalenciaAelc  {

    private static final long serialVersionUID = 1L;

    protected EquivalenciaAelcPK equivalenciaAelcPK;

    private BigDecimal valor;
    private Date fechaCaptura;

    private Moneda moneda;

    private Vigencia vigencia;

}
