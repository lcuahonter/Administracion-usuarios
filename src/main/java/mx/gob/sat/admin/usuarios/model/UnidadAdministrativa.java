package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.List;

@Data
public class UnidadAdministrativa {

    private static final long serialVersionUID = -183572299990992373L;

    private Vigencia vigencia;

    private String clave;

    private String nombre;

    private Dependencia dependencia;

    private EntidadFederativa entidadFederativa;

    private String claveUnidadAdminR;

    private String ideTipoUnidadAdministrativa;

    private Integer nivel;

    private String acronimo;

    private Boolean estatusFrontera;


    private String descripcion;

    private List<UnidadAdministrativaVecina> listaUnidadAdministrativaVecina;

    private Domicilio domicilio;


    private String nombreUnidad;

    private Boolean asignado;



}
