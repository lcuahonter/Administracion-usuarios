package mx.gob.sat.admin.usuarios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import mx.gob.sat.admin.usuarios.model.Dependencia;
import mx.gob.sat.admin.usuarios.model.ReferenciasRoles;
import mx.gob.sat.admin.usuarios.model.UnidadAdministrativa;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tramites-emisor-unidad-administrativa")
@Slf4j
@Tag(
        name = "Trámites Emisor a Unidad Administrativa",
        description = "Configurar los trámites que requieren emisión de opinión : /admon/usuarios/tramitesEmisorAUnidadAdministrativa.action  | API REST para la asignación de trámites de unidades emisoras como opinantes a unidades administrativas"
)
public class TramitesEmisorAUnidadAdministrativaRestController {

    @Schema(description = "Respuesta con los datos iniciales para la pantalla de trámites emisor a unidad administrativa")
    public static class DatosInicialesResponse {

        @Schema(description = "Lista de dependencias disponibles")
        public List<Dependencia> dependencias;

        @Schema(description = "Lista de unidades administrativas disponibles")
        public List<UnidadAdministrativa> unidades;

        @Schema(description = "Usuario actual", example = "usuario_demo")
        public String usuario;

        @Schema(description = "Rol predominante del usuario", example = "ROLE_ADMIN")
        public String rolPredominante;

        public DatosInicialesResponse(List<Dependencia> dependencias,
                                      List<UnidadAdministrativa> unidades,
                                      String usuario, String rolPredominante) {
            this.dependencias = dependencias;
            this.unidades = unidades;
            this.usuario = usuario;
            this.rolPredominante = rolPredominante;
        }

        public List<Dependencia> getDependencias() {
            return dependencias;
        }

        public void setDependencias(List<Dependencia> dependencias) {
            this.dependencias = dependencias;
        }

        public List<UnidadAdministrativa> getUnidades() {
            return unidades;
        }

        public void setUnidades(List<UnidadAdministrativa> unidades) {
            this.unidades = unidades;
        }

        public String getUsuario() {
            return usuario;
        }

        public void setUsuario(String usuario) {
            this.usuario = usuario;
        }

        public String getRolPredominante() {
            return rolPredominante;
        }

        public void setRolPredominante(String rolPredominante) {
            this.rolPredominante = rolPredominante;
        }
    }

    @Schema(description = "Request para obtener unidades asignadas a un trámite")
    public static class ObtenerUnidadesRequest {

        @Schema(description = "Clave de la unidad administrativa emisora", example = "UA001")
        public String unidadAdministrativa;

        @Schema(description = "Id del trámite seleccionado", example = "101")
        public String tramitesSeleccionados;

        public ObtenerUnidadesRequest() {}

        public ObtenerUnidadesRequest(String unidadAdministrativa, String tramitesSeleccionados) {
            this.unidadAdministrativa = unidadAdministrativa;
            this.tramitesSeleccionados = tramitesSeleccionados;
        }

        public String getUnidadAdministrativa() {
            return unidadAdministrativa;
        }

        public void setUnidadAdministrativa(String unidadAdministrativa) {
            this.unidadAdministrativa = unidadAdministrativa;
        }

        public String getTramitesSeleccionados() {
            return tramitesSeleccionados;
        }

        public void setTramitesSeleccionados(String tramitesSeleccionados) {
            this.tramitesSeleccionados = tramitesSeleccionados;
        }
    }

    @Schema(description = "Request para guardar la asignación de un trámite a una unidad opinante")
    public static class GuardarTramiteUnidadRequest {

        @Schema(description = "Id del trámite seleccionado", example = "101")
        public String tramitesSeleccionados;

        @Schema(description = "Clave de la unidad administrativa opinante", example = "UA002")
        public String unidadAdministrativaOpinante;

        public GuardarTramiteUnidadRequest() {}

        public GuardarTramiteUnidadRequest(String tramitesSeleccionados, String unidadAdministrativaOpinante) {
            this.tramitesSeleccionados = tramitesSeleccionados;
            this.unidadAdministrativaOpinante = unidadAdministrativaOpinante;
        }

        public String getTramitesSeleccionados() {
            return tramitesSeleccionados;
        }

        public void setTramitesSeleccionados(String tramitesSeleccionados) {
            this.tramitesSeleccionados = tramitesSeleccionados;
        }

        public String getUnidadAdministrativaOpinante() {
            return unidadAdministrativaOpinante;
        }

        public void setUnidadAdministrativaOpinante(String unidadAdministrativaOpinante) {
            this.unidadAdministrativaOpinante = unidadAdministrativaOpinante;
        }
    }

    @Schema(description = "Request para eliminar la asignación de un trámite a una unidad")
    public static class EliminarTramiteUnidadRequest {

        @Schema(description = "Id del trámite a eliminar", example = "101")
        public String tramiteEliminar;

        @Schema(description = "Clave de la unidad administrativa", example = "UA002")
        public String unidadEliminar;

        public EliminarTramiteUnidadRequest() {}

        public EliminarTramiteUnidadRequest(String tramiteEliminar, String unidadEliminar) {
            this.tramiteEliminar = tramiteEliminar;
            this.unidadEliminar = unidadEliminar;
        }

        public String getTramiteEliminar() {
            return tramiteEliminar;
        }

        public void setTramiteEliminar(String tramiteEliminar) {
            this.tramiteEliminar = tramiteEliminar;
        }

        public String getUnidadEliminar() {
            return unidadEliminar;
        }

        public void setUnidadEliminar(String unidadEliminar) {
            this.unidadEliminar = unidadEliminar;
        }
    }

    @Schema(description = "Respuesta genérica de la operación")
    public static class MensajeResponse {

        @Schema(description = "Mensaje del resultado", example = "Trámite asignado a unidad opinante exitosamente")
        public String mensaje;

        @Schema(description = "Código de resultado", example = "TRAMITE_OPINANTE_ASIGNADO")
        public String codigo;

        @Schema(description = "Indicador de éxito", example = "true")
        public boolean exitoso;

        public MensajeResponse(String mensaje, String codigo, boolean exitoso) {
            this.mensaje = mensaje;
            this.codigo = codigo;
            this.exitoso = exitoso;
        }

        public MensajeResponse(String mensaje) {
            this.mensaje = mensaje;
            this.codigo = "SUCCESS";
            this.exitoso = true;
        }

        public String getMensaje() {
            return mensaje;
        }

        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }

        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        public boolean isExitoso() {
            return exitoso;
        }

        public void setExitoso(boolean exitoso) {
            this.exitoso = exitoso;
        }
    }

    @Schema(description = "Respuesta con las unidades asignadas a un trámite")
    public static class UnidadesAsignadasResponse {

        @Schema(description = "Lista de unidades asignadas")
        public List<ReferenciasRoles> unidades;

        @Schema(description = "Mensaje del resultado", example = "Unidades obtenidas exitosamente")
        public String mensaje;

        @Schema(description = "Indicador de éxito", example = "true")
        public boolean exitoso;

        public UnidadesAsignadasResponse(List<ReferenciasRoles> unidades) {
            this.unidades = unidades;
            this.mensaje = "Unidades obtenidas exitosamente";
            this.exitoso = true;
        }

        public UnidadesAsignadasResponse(String mensaje, boolean exitoso) {
            this.unidades = new ArrayList<>();
            this.mensaje = mensaje;
            this.exitoso = exitoso;
        }

        public List<ReferenciasRoles> getUnidades() {
            return unidades;
        }

        public void setUnidades(List<ReferenciasRoles> unidades) {
            this.unidades = unidades;
        }

        public String getMensaje() {
            return mensaje;
        }

        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }

        public boolean isExitoso() {
            return exitoso;
        }

        public void setExitoso(boolean exitoso) {
            this.exitoso = exitoso;
        }
    }

    @GetMapping
    @Operation(
            summary = "Obtiene los datos iniciales",
            description = "Retorna dependencias, unidades administrativas, usuario actual y rol predominante para la pantalla de trámites emisor a unidad administrativa"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Datos iniciales obtenidos correctamente",
                    content = @Content(schema = @Schema(implementation = DatosInicialesResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    public ResponseEntity<DatosInicialesResponse> getDatosIniciales() {
        log.info("GET /api/v1/tramites-emisor-unidad-administrativa - Obteniendo datos iniciales");

        try {
            List<Dependencia> dependencias = new ArrayList<>();
            Dependencia dep1 = new Dependencia();
            dep1.setIdDependencia(1);
            dep1.setNombre("Dependencia Emisora 1");
            dependencias.add(dep1);

            Dependencia dep2 = new Dependencia();
            dep2.setIdDependencia(2);
            dep2.setNombre("Dependencia Emisora 2");
            dependencias.add(dep2);

            List<UnidadAdministrativa> unidades = new ArrayList<>();
            UnidadAdministrativa ua1 = new UnidadAdministrativa();
            ua1.setClave("UA001");
            ua1.setNombre("Unidad Administrativa 1");
            unidades.add(ua1);

            UnidadAdministrativa ua2 = new UnidadAdministrativa();
            ua2.setClave("UA002");
            ua2.setNombre("Unidad Administrativa 2");
            unidades.add(ua2);

            String usuarioActual = "usuario_demo";
            String rolPredominante = "ROLE_ADMIN";

            DatosInicialesResponse respuesta = new DatosInicialesResponse(
                    dependencias, unidades, usuarioActual, rolPredominante);

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al obtener datos iniciales", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/obtener-unidades-asignadas")
    @Operation(
            summary = "Obtiene las unidades asignadas",
            description = "Retorna las unidades administrativas asignadas a un trámite específico de una unidad emisora"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Unidades asignadas obtenidas correctamente",
                    content = @Content(schema = @Schema(implementation = UnidadesAsignadasResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Parámetros inválidos",
                    content = @Content(schema = @Schema(implementation = UnidadesAsignadasResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = UnidadesAsignadasResponse.class))
            )
    })
    public ResponseEntity<UnidadesAsignadasResponse> obtenerUnidadesAsignadas(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para consultar unidades asignadas",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ObtenerUnidadesRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody ObtenerUnidadesRequest request) {

        log.info("POST /obtener-unidades-asignadas - UA: {}, Trámite: {}",
                request.getUnidadAdministrativa(),
                request.getTramitesSeleccionados());

        try {
            if (request.getUnidadAdministrativa() == null ||
                    request.getUnidadAdministrativa().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new UnidadesAsignadasResponse("Unidad administrativa requerida", false));
            }

            if (request.getTramitesSeleccionados() == null ||
                    request.getTramitesSeleccionados().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new UnidadesAsignadasResponse("Trámite requerido", false));
            }

            List<ReferenciasRoles> unidadesAsignadas = new ArrayList<>();

            ReferenciasRoles rol1 = new ReferenciasRoles();
            rol1.setClaveUnidadAdministrativa("UA001");
            rol1.setIdTramite(request.getTramitesSeleccionados());
            unidadesAsignadas.add(rol1);

            ReferenciasRoles rol2 = new ReferenciasRoles();
            rol2.setClaveUnidadAdministrativa("UA002");
            rol2.setIdTramite(request.getTramitesSeleccionados());
            unidadesAsignadas.add(rol2);

            return ResponseEntity.ok(new UnidadesAsignadasResponse(unidadesAsignadas));

        } catch (Exception e) {
            log.error("Error al obtener unidades asignadas", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new UnidadesAsignadasResponse("Error interno del servidor", false));
        }
    }

    @PostMapping("/guardar-tramite-unidad")
    @Operation(
            summary = "Guarda la asignación de un trámite",
            description = "Asocia un trámite a una unidad administrativa opinante"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Trámite guardado correctamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            )
    })
    public ResponseEntity<MensajeResponse> guardarTramiteUnidad(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para guardar trámite de unidad opinante",
                    required = true,
                    content = @Content(schema = @Schema(implementation = GuardarTramiteUnidadRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody GuardarTramiteUnidadRequest request) {

        log.info("POST /guardar-tramite-unidad - Trámite: {}, Unidad opinante: {}",
                request.getTramitesSeleccionados(),
                request.getUnidadAdministrativaOpinante());

        try {
            if (request.getTramitesSeleccionados() == null ||
                    request.getTramitesSeleccionados().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Trámite requerido", "INVALID_TRAMITE", false));
            }

            if (request.getUnidadAdministrativaOpinante() == null ||
                    request.getUnidadAdministrativaOpinante().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Unidad opinante requerida", "INVALID_UNIDAD", false));
            }

            try {
                Integer.parseInt(request.getTramitesSeleccionados());
            } catch (NumberFormatException e) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("ID de trámite inválido", "INVALID_ID", false));
            }

            MensajeResponse respuesta = new MensajeResponse(
                    "Trámite asignado a unidad opinante exitosamente",
                    "TRAMITE_OPINANTE_ASIGNADO",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al guardar trámite de unidad", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MensajeResponse("Error interno del servidor", "INTERNAL_ERROR", false));
        }
    }

    @PostMapping("/eliminar-tramite-unidad")
    @Operation(
            summary = "Elimina la asignación de un trámite",
            description = "Elimina la relación entre un trámite y una unidad administrativa opinante"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Trámite eliminado correctamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            )
    })
    public ResponseEntity<MensajeResponse> eliminarTramiteUnidad(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para eliminar trámite de unidad",
                    required = true,
                    content = @Content(schema = @Schema(implementation = EliminarTramiteUnidadRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody EliminarTramiteUnidadRequest request) {

        log.info("POST /eliminar-tramite-unidad - Trámite: {}, Unidad: {}",
                request.getTramiteEliminar(),
                request.getUnidadEliminar());

        try {
            if (request.getTramiteEliminar() == null ||
                    request.getTramiteEliminar().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Trámite requerido", "INVALID_TRAMITE", false));
            }

            if (request.getUnidadEliminar() == null ||
                    request.getUnidadEliminar().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Unidad requerida", "INVALID_UNIDAD", false));
            }

            MensajeResponse respuesta = new MensajeResponse(
                    "Trámite eliminado exitosamente",
                    "TRAMITE_OPINANTE_ELIMINADO",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al eliminar trámite de unidad", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MensajeResponse("Error interno del servidor", "INTERNAL_ERROR", false));
        }
    }

    private Dependencia crearDependenciaMock(Integer id, String nombre) {
        Dependencia dep = new Dependencia();
        dep.setIdDependencia(id);
        dep.setNombre(nombre);
        return dep;
    }

    private UnidadAdministrativa crearUnidadMock(String clave, String nombre) {
        UnidadAdministrativa ua = new UnidadAdministrativa();
        ua.setClave(clave);
        ua.setNombre(nombre);
        return ua;
    }

    private ReferenciasRoles crearReferenciaRolMock(String clave, String idTramite) {
        ReferenciasRoles rol = new ReferenciasRoles();
        rol.setClaveUnidadAdministrativa(clave);
        rol.setIdTramite(idTramite);
        return rol;
    }
}