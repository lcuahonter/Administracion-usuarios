
package mx.gob.sat.admin.usuarios.model;


import lombok.Data;

@Data
public class UnidadAdministrativaVecina  {
    
    private static final long serialVersionUID = 3986072031538636872L;

    private UnidadAdministrativaVecinaPK unidadAdministrativaVecinaPK;


    private UnidadAdministrativa unidadAdministrativa;

    private EntidadFederativa entidadFederativa;

    private Vigencia vigencia;


}