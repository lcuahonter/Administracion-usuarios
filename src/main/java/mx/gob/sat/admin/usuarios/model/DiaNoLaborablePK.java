package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.Date;

@Data
public class DiaNoLaborablePK {

    private static final long serialVersionUID = 1L;


    private Date fechaNoLaborable;


    private String claveCalendario;

}
