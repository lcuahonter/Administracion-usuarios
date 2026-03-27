package mx.gob.sat.admin.usuarios.model;

import lombok.Data;

import java.util.List;

@Data
public class Calendario  {

    private static final long serialVersionUID = 1L;

    private String clave;

    private String nombre;

    private Vigencia vigencia;

    private List<DiaNoLaborable> diasNoLaborables;


}
