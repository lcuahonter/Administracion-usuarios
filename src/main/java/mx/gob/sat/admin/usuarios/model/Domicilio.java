package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

@Data
public class Domicilio  {

    private static final long serialVersionUID = 1L;

    private long direccion;

    private String calle;

    private String numeroExterior;

    private String numeroInterior;

    private String codigoPostal;

    private String informacionExtra;

    private Colonia colonia;

    private Localidad localidad;

    private DelegacionMunicipio delegacionMunicipio;

    private Pais pais;

    private String ciudad;

    private String telefono;

    private String fax;

    private String descripcionMunicipio;

    private String descripcionColonia;

    private EntidadFederativa entidadFederativa;

    private String telefonos;


}
