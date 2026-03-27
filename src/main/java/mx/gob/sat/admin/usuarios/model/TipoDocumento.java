package mx.gob.sat.admin.usuarios.model;


import java.util.Date;
import java.util.List;

public class TipoDocumento {

    private static final long serialVersionUID = 1L;

    private static final String TIPO_DOC = "tipoDoc";

    private Vigencia vigencia;

    private Integer idTipoDocumento;

    private String nombre;

    private Date fechaCaptura;

	private String rangoResolucionImagen;

	private Integer tamanioMaximo;

    private String nombreCompleto;

    private Long cvePersona;

    private String cvePersonaStr;

    private List<DocumentoTramite> tramites;

    /*private List<TipoDocumentoPrograma> tipoDoctosProgramas;

    private List<TipoDocumentoFraccion> tipoDoctosFracciones;

    private List<TipoDocumentoFraccionEsquema> tipoDoctosFraccionesEsquema;

    private List<TipoDocumentoMecanismo> tipoDoctosMecanismos;

    private List<TipoDocumentoCertificacion> tipoDoctosCertificados;*/

    private Long idDocumentoSolicitud;
    private Long idDocumento;
    private Integer idDocumentoOpinion;
    private String numeroAnexoDocumento;


}
