package mx.gob.sat.admin.usuarios.controller;

import java.util.ArrayList;
import java.util.List;

import mx.gob.sat.admin.usuarios.model.Dependencia;
import mx.gob.sat.admin.usuarios.model.TipoTramite;
import mx.gob.sat.admin.usuarios.model.UnidadAdministrativa;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/verifica-tramite")
@Tag(name = "Verifica Trámite", description = "Configurar los trámites los cuales requieren de verificación : /admon/usuarios/verificaTramite.action | API REST para la configuración de trámites que requieren verificación")
public class VerificaTramiteRestController {

    private static final Logger logger = LoggerFactory.getLogger(VerificaTramiteRestController.class);

    public static class DatosInicialesResponse {
        public List<Dependencia> dependencias;
        public List<UnidadAdministrativa> unidades;
        public String usuario;
        public String rolPredominante;

        public DatosInicialesResponse(List<Dependencia> dependencias,
                                      List<UnidadAdministrativa> unidades,
                                      String usuario, String rolPredominante) {
            this.dependencias = dependencias;
            this.unidades = unidades;
            this.usuario = usuario;
            this.rolPredominante = rolPredominante;
        }
    }

    public static class AsociarTramitesRequest {
        public String unidadAdministrativa;
        public String tramitesSeleccionados;

        public AsociarTramitesRequest() {}

        public AsociarTramitesRequest(String unidadAdministrativa, String tramitesSeleccionados) {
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

    public static class MensajeResponse {
        public String mensaje;
        public String codigo;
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
            summary = "Obtiene los datos iniciales de verificación de trámites",
            description = "Retorna dependencias, unidades administrativas, usuario actual y rol predominante."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Datos iniciales obtenidos exitosamente",
                    content = @Content(schema = @Schema(implementation = DatosInicialesResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    public ResponseEntity<DatosInicialesResponse> getDatosIniciales() {
        logger.info("GET /api/v1/verifica-tramite - Obteniendo datos iniciales");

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
            logger.error("Error al obtener datos iniciales", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/tramites-por-unidad")
    @Operation(
            summary = "Obtiene los trámites por unidad administrativa",
            description = "Retorna la lista de trámites disponibles para la unidad administrativa indicada."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Trámites obtenidos exitosamente",
                    content = @Content(schema = @Schema(implementation = TipoTramite.class))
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

        logger.info("GET /tramites-por-unidad - UA: {}", claveUnidad);

        try {
            if (claveUnidad == null || claveUnidad.trim().isEmpty()) {
                logger.warn("Parámetro UA vacío");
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
            logger.error("Error al obtener trámites por unidad", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/lista-tramites")
    @Operation(
            summary = "Obtiene la lista de trámites que requieren verificación",
            description = "Retorna la lista de trámites configurados para verificación de la unidad administrativa."
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Lista de trámites obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = TipoTramite.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "204",
                    description = "No hay trámites para la unidad",
                    content = @Content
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
    public ResponseEntity<List<TipoTramite>> getListaTramites(
            @Parameter(description = "Clave de la unidad administrativa", example = "UA001")
            @RequestParam(name = "UA", required = true) String claveUnidad) {

        logger.info("GET /lista-tramites - UA: {}", claveUnidad);

        try {
            if (claveUnidad == null || claveUnidad.trim().isEmpty()) {
                logger.warn("Parámetro UA vacío");
                return ResponseEntity.badRequest().build();
            }

            List<TipoTramite> tramites = new ArrayList<>();

            TipoTramite tramite1 = new TipoTramite();
            tramite1.setNombre("Trámite que requiere verificación 1");
            tramites.add(tramite1);

            TipoTramite tramite2 = new TipoTramite();
            tramite2.setNombre("Trámite que requiere verificación 2");
            tramites.add(tramite2);

            if (tramites.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(tramites);

        } catch (Exception e) {
            logger.error("Error al obtener lista de trámites", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/asociar-tramites")
    @Operation(
            summary = "Asocia trámites con verificación",
            description = "Recibe la unidad administrativa y la lista de IDs de trámites seleccionados separados por coma."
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
            @RequestBody(
                    description = "Datos para asociar trámites con verificación",
                    required = true,
                    content = @Content(schema = @Schema(implementation = AsociarTramitesRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody AsociarTramitesRequest request) {

        logger.info("POST /asociar-tramites - UA: {}, Trámites: {}",
                request.getUnidadAdministrativa(),
                request.getTramitesSeleccionados());

        try {
            if (request.getUnidadAdministrativa() == null ||
                    request.getUnidadAdministrativa().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Unidad administrativa requerida", "INVALID_UA", false));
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

            MensajeResponse respuesta = new MensajeResponse(
                    "Trámites asociados con verificación exitosamente",
                    "VERIFICA_TRAMITE_ACTUALIZADA",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            logger.error("Error al asociar trámites", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MensajeResponse("Error interno del servidor", "INTERNAL_ERROR", false));
        }
    }
}