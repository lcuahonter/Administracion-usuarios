package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

import java.util.Date;

@Data
public abstract class Persona  {

    private static final long serialVersionUID = 1L;

    private static final int NUM_15 = 15;
    private static final int NUM_20 = 20;
    private static final int NUM_25 = 25;
    private static final int NUM_50 = 50;
    private static final int NUM_70 = 70;

    private Long idPersona;

    private String nombre;

    private String apellidoMaterno;

    private String apellidoPaterno;

    private String rfc;

    private String correoElectronico;

    private String curp;

    private String razonSocial;

    private String claveUsuario;

    private String descripcionGiro;

    private Boolean organismoPublico;

    //private DomicilioExterno domicilio;

    private String estatusRegistro;

    private Boolean registroConFiel = false;

    private Date fechaRegistro;

    private Date fechaFinVigencia;

    private String nombrePuesto;

    private Boolean informacionConfidencial = false;

    private String numeroSeguridadSocial;

    private String numeroIdentificacionFiscal;

    // Este atributo corresponde al discriminador y permite
    // que esta columna participe en los queries de jpql, es privada y no tiene
    // set y get
    @SuppressWarnings("unused")

    private String IDE_TIPO_PERSONA;


    
}
