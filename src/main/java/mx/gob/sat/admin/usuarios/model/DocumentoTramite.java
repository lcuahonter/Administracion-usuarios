package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

@Data
public class DocumentoTramite {

    private static final long serialVersionUID = 1L;

    private DocumentoTramitePK documentoTramitePK;

    private TipoDocumento tipoDoc;

    private TipoTramite tipoTramite;

    private Integer especifico;

    private Integer activo;

    private String clasificacionDocumento;

    private String tipoSolicitanteRFE;


    //@Transient
    private Boolean soloAnexar;

    //@Transient
    private String reglaAnexado;

    private String descripcionClasificacionDocumento;

    private Vigencia vigencia;

    private String descripcionTipoSolicitanteRFE;

}
