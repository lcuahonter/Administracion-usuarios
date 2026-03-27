package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Data
public class TipoTramite  {

    private static final long serialVersionUID = 433758234975213902L;


    private Vigencia vigencia;

    private Integer idTipoTramite;

    private String servicio;

    private String descripcionServicio;

    private String subservicio;

    private String descripcionSubservicio;

    private String modalidad;

    private String descripcionModalidad;

    private String flujo;

    private String descripcionFlujo;

    private Integer nivelServicio;

    private String nombreServicioAxway;

    private String nombreMensajeAxway;

    private String urlAxway;

    private UnidadAdministrativa cveUnidadAdmResponsable;

    private Date fechaCaptura;

    private Dependencia dependencia;

    private Set<Declaracion> declaraciones;

    private List<DocumentoTramite> documentos;
    private String nombre;

    private String blnReplicaInfo;

    private String blnAutomatico;

    private int claveModulo;

    private Boolean requiereVerificacion;

    private Boolean asignado;

    //private Suplencia suplencia;

    private Integer nivelRol;

    private List<TipoTramite> listTipoTramite = new ArrayList<TipoTramite>();
    
    /**
	 * Campo usado para ser visualizado por los grids en el administrador de
	 * catalogos
	 */
	private String descripcionCorta;

    private String context;

    private String actionSSO;


}
