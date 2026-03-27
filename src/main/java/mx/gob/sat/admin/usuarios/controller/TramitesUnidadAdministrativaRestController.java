package mx.gob.sat.admin.usuarios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import mx.gob.sat.admin.usuarios.model.Dependencia;
import mx.gob.sat.admin.usuarios.model.TipoTramite;
import mx.gob.sat.admin.usuarios.model.UnidadAdministrativa;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tramites-unidad-administrativa")
@Slf4j
@Tag(
        name = "Trámites Unidad Administrativa",
        description = "Configurar los trámites para la Unidad Administrativa : /admon/usuarios/tramitesUnidadAdministrativa.action | API REST para la asignación y configuración de trámites por unidad administrativa"
)
public class TramitesUnidadAdministrativaRestController {

    @Schema(description = "Respuesta con los datos iniciales para la pantalla de trámites por unidad administrativa")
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

    @Schema(description = "Request para asociar trámites a una unidad administrativa")
    public static class AsociarTramitesRequest {

        @Schema(description = "Clave de la unidad administrativa", example = "UA001")
        public String unidadAdministrativa;

        @Schema(description = "Id de la dependencia", example = "1")
        public Integer dependencia;

        @Schema(description = "Ids de trámites separados por coma", example = "1,2,3")
        public String tramitesSeleccionados;

        @Schema(description = "Nombre de la unidad administrativa", example = "Unidad Administrativa 1")
        public String nombreUnidad;

        public AsociarTramitesRequest() {}

        public AsociarTramitesRequest(String unidadAdministrativa, Integer dependencia,
                                      String tramitesSeleccionados, String nombreUnidad) {
            this.unidadAdministrativa = unidadAdministrativa;
            this.dependencia = dependencia;
            this.tramitesSeleccionados = tramitesSeleccionados;
            this.nombreUnidad = nombreUnidad;
        }

        public String getUnidadAdministrativa() {
            return unidadAdministrativa;
        }

        public void setUnidadAdministrativa(String unidadAdministrativa) {
            this.unidadAdministrativa = unidadAdministrativa;
        }

        public Integer getDependencia() {
            return dependencia;
        }

        public void setDependencia(Integer dependencia) {
            this.dependencia = dependencia;
        }

        public String getTramitesSeleccionados() {
            return tramitesSeleccionados;
        }

        public void setTramitesSeleccionados(String tramitesSeleccionados) {
            this.tramitesSeleccionados = tramitesSeleccionados;
        }

        public String getNombreUnidad() {
            return nombreUnidad;
        }

        public void setNombreUnidad(String nombreUnidad) {
            this.nombreUnidad = nombreUnidad;
        }
    }

    @Schema(description = "Respuesta genérica de operación")
    public static class MensajeResponse {

        @Schema(description = "Mensaje de la operación", example = "Trámites actualizados exitosamente")
        public String mensaje;

        @Schema(description = "Código de resultado", example = "ASIGNA_TRAMITE_UNIDAD_ADMINISTRATIVA_ACTUALIZADA")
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

    @GetMapping
    @Operation(
            summary = "Obtiene los datos iniciales de trámites por unidad administrativa",
            description = "Retorna dependencias, unidades administrativas, usuario actual y rol predominante."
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
        log.info("GET /api/v1/tramites-unidad-administrativa - Obteniendo datos iniciales");

        try {
            List<Dependencia> dependencias = new ArrayList<>();
            Dependencia dep1 = new Dependencia();
            dep1.setIdDependencia(1);
            dep1.setNombre("Dependencia 1");
            dependencias.add(dep1);

            Dependencia dep2 = new Dependencia();
            dep2.setIdDependencia(2);
            dep2.setNombre("Dependencia 2");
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

    @GetMapping("/tramites-por-unidad")
    @Operation(
            summary = "Obtiene los trámites disponibles por unidad administrativa",
            description = "Retorna la lista de trámites disponibles para la unidad administrativa indicada."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Trámites obtenidos correctamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = TipoTramite.class)))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Parámetro UA inválido",
                    content = @Content
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    public ResponseEntity<List<TipoTramite>> getTramitesPorUnidad(
            @Parameter(description = "Clave de la unidad administrativa", example = "UA001")
            @RequestParam(name = "UA", required = true) String claveUnidad) {

        log.info("GET /tramites-por-unidad - UA: {}", claveUnidad);

        try {
            if (claveUnidad == null || claveUnidad.trim().isEmpty()) {
                log.warn("Parámetro UA vacío");
                return ResponseEntity.badRequest().build();
            }

            List<TipoTramite> tramites = new ArrayList<>();

            TipoTramite tramite1 = new TipoTramite();
            tramite1.setNombre("Trámite 1");
            tramites.add(tramite1);

            TipoTramite tramite2 = new TipoTramite();
            tramite2.setNombre("Trámite 2");
            tramites.add(tramite2);

            TipoTramite tramite3 = new TipoTramite();
            tramite3.setNombre("Trámite 3");
            tramites.add(tramite3);

            return ResponseEntity.ok(tramites);

        } catch (Exception e) {
            log.error("Error al obtener trámites por unidad", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/lista-tramites")
    @Operation(
            summary = "Obtiene la lista de trámites asignados a una unidad administrativa",
            description = "Retorna la lista de trámites asociados a una unidad administrativa y dependencia."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Lista de trámites obtenida correctamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = TipoTramite.class)))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "204",
                    description = "No hay trámites para la unidad y dependencia indicadas",
                    content = @Content
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Parámetros inválidos",
                    content = @Content
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    public ResponseEntity<List<TipoTramite>> getListaTramites(
            @Parameter(description = "Clave de la unidad administrativa", example = "UA001")
            @RequestParam(name = "UA", required = true) String claveUnidad,
            @Parameter(description = "Id de la dependencia", example = "1")
            @RequestParam(name = "dependencia", required = true) Integer dependencia) {

        log.info("GET /lista-tramites - UA: {}, Dependencia: {}", claveUnidad, dependencia);

        try {
            if (claveUnidad == null || claveUnidad.trim().isEmpty()) {
                log.warn("Parámetro UA vacío");
                return ResponseEntity.badRequest().build();
            }

            if (dependencia == null) {
                log.warn("Parámetro dependencia vacío");
                return ResponseEntity.badRequest().build();
            }

            List<TipoTramite> tramites = new ArrayList<>();

            TipoTramite tramite1 = new TipoTramite();
            tramite1.setNombre("Trámite asignado a UA 1");
            tramites.add(tramite1);

            TipoTramite tramite2 = new TipoTramite();
            tramite2.setNombre("Trámite asignado a UA 2");
            tramites.add(tramite2);

            TipoTramite tramite3 = new TipoTramite();
            tramite3.setNombre("Trámite asignado a UA 3");
            tramites.add(tramite3);

            if (tramites.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(tramites);

        } catch (Exception e) {
            log.error("Error al obtener lista de trámites", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/asociar-tramites")
    @Operation(
            summary = "Asocia trámites a una unidad administrativa",
            description = "Recibe la unidad administrativa, dependencia y los ids de trámites seleccionados separados por coma."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Trámites asociados correctamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Datos de entrada inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            )
    })
    public ResponseEntity<MensajeResponse> asociarTramites(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para asociar trámites a una unidad administrativa",
                    required = true,
                    content = @Content(schema = @Schema(implementation = AsociarTramitesRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody AsociarTramitesRequest request) {

        log.info("POST /asociar-tramites - UA: {}, Dependencia: {}, Trámites: {}",
                request.getUnidadAdministrativa(),
                request.getDependencia(),
                request.getTramitesSeleccionados());

        try {
            if (request.getUnidadAdministrativa() == null ||
                    request.getUnidadAdministrativa().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Unidad administrativa requerida", "INVALID_UA", false));
            }

            if (request.getDependencia() == null) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Dependencia requerida", "INVALID_DEPENDENCIA", false));
            }

            if (request.getTramitesSeleccionados() == null ||
                    request.getTramitesSeleccionados().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Al menos un trámite debe ser seleccionado", "INVALID_TRAMITES", false));
            }

            String[] tramitesArray = request.getTramitesSeleccionados().split(",");
            List<Integer> ids = new ArrayList<>();

            for (String tramite : tramitesArray) {
                try {
                    ids.add(Integer.parseInt(tramite.trim()));
                } catch (NumberFormatException e) {
                    return ResponseEntity.badRequest()
                            .body(new MensajeResponse("ID de trámite inválido: " + tramite, "INVALID_ID", false));
                }
            }

            String mensajeExito = String.format(
                    "Trámites de %s actualizados exitosamente",
                    request.getNombreUnidad() != null ? request.getNombreUnidad() : "la unidad"
            );

            MensajeResponse respuesta = new MensajeResponse(
                    mensajeExito,
                    "ASIGNA_TRAMITE_UNIDAD_ADMINISTRATIVA_ACTUALIZADA",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al asociar trámites", e);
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

    private TipoTramite crearTramiteMock(Integer id, String nombre, String descripcion) {
        TipoTramite tramite = new TipoTramite();
        tramite.setNombre(nombre);
        return tramite;
    }
}