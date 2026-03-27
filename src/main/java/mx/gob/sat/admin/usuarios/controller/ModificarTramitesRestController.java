package mx.gob.sat.admin.usuarios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import mx.gob.sat.admin.usuarios.model.NodoTramite;
import mx.gob.sat.admin.usuarios.model.ReferenciasRoles;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/modificar-tramites")
@Slf4j
@Tag(name = "Modificar Trámites", description = " Modificar los trámites asociados a los funcionarios : /admon/usuarios/modificarTramites.action  | API para consultar y asignar trámites a usuarios según su rol")
public class ModificarTramitesRestController {

    @Schema(description = "Respuesta inicial del módulo de modificación de trámites")
    public static class DatosInicialesResponse {

        @Schema(description = "Bandera de estado inicial", example = "3")
        public int bandera;

        @Schema(description = "Mensaje de respuesta", example = "Sistema de modificación de trámites cargado")
        public String mensaje;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        public DatosInicialesResponse(int bandera, String mensaje, boolean exitoso) {
            this.bandera = bandera;
            this.mensaje = mensaje;
            this.exitoso = exitoso;
        }

        public int getBandera() { return bandera; }
        public void setBandera(int bandera) { this.bandera = bandera; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @Schema(description = "Request para obtener la configuración de trámites de un usuario")
    public static class ObtenerConfiguracionRequest {

        @Schema(description = "ID de la dependencia", example = "1")
        public String idDependencia;

        @Schema(description = "ID o clave de la unidad administrativa", example = "UA001")
        public String idUnidad;

        @Schema(description = "ID del trámite", example = "10")
        public String idTramite;

        @Schema(description = "RFC del usuario", example = "ABCD850101XXX")
        public String rfcUsuario;

        @Schema(description = "ID o clave del rol", example = "AUTORIZADOR")
        public String idRole;

        public String getIdDependencia() { return idDependencia; }
        public void setIdDependencia(String idDependencia) { this.idDependencia = idDependencia; }
        public String getIdUnidad() { return idUnidad; }
        public void setIdUnidad(String idUnidad) { this.idUnidad = idUnidad; }
        public String getIdTramite() { return idTramite; }
        public void setIdTramite(String idTramite) { this.idTramite = idTramite; }
        public String getRfcUsuario() { return rfcUsuario; }
        public void setRfcUsuario(String rfcUsuario) { this.rfcUsuario = rfcUsuario; }
        public String getIdRole() { return idRole; }
        public void setIdRole(String idRole) { this.idRole = idRole; }
    }

    @Schema(description = "Respuesta con la configuración de trámites asignados al usuario")
    public static class ConfiguracionTramitesResponse {

        @ArraySchema(schema = @Schema(implementation = ReferenciasRoles.class))
        public List<ReferenciasRoles> tramitesAsignados;

        @Schema(description = "Mensaje de respuesta", example = "Configuración obtenida exitosamente")
        public String mensaje;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        public ConfiguracionTramitesResponse(List<ReferenciasRoles> tramitesAsignados) {
            this.tramitesAsignados = tramitesAsignados;
            this.mensaje = "Configuración obtenida exitosamente";
            this.exitoso = true;
        }

        public List<ReferenciasRoles> getTramitesAsignados() { return tramitesAsignados; }
        public void setTramitesAsignados(List<ReferenciasRoles> tramitesAsignados) { this.tramitesAsignados = tramitesAsignados; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @Schema(description = "Request para asignar trámites a un usuario")
    public static class AsignarTramitesRequest {

        @Schema(description = "ID o clave de la unidad administrativa", example = "UA001")
        public String idUnidad;

        @Schema(description = "RFC del usuario", example = "ABCD850101XXX")
        public String rfcUsuario;

        @Schema(description = "ID o clave del rol", example = "AUTORIZADOR")
        public String idRole;

        @Schema(description = "Lista de trámites seleccionados separados por |", example = "1|2|3")
        public String tramitesSeleccionados;

        public String getIdUnidad() { return idUnidad; }
        public void setIdUnidad(String idUnidad) { this.idUnidad = idUnidad; }
        public String getRfcUsuario() { return rfcUsuario; }
        public void setRfcUsuario(String rfcUsuario) { this.rfcUsuario = rfcUsuario; }
        public String getIdRole() { return idRole; }
        public void setIdRole(String idRole) { this.idRole = idRole; }
        public String getTramitesSeleccionados() { return tramitesSeleccionados; }
        public void setTramitesSeleccionados(String tramitesSeleccionados) { this.tramitesSeleccionados = tramitesSeleccionados; }
    }

    @Schema(description = "Respuesta con la lista de trámites disponibles")
    public static class ListaTramitesResponse {

        @ArraySchema(schema = @Schema(implementation = NodoTramite.class))
        public List<NodoTramite> tramites;

        @Schema(description = "Mensaje de respuesta", example = "Lista de trámites obtenida")
        public String mensaje;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        public ListaTramitesResponse(List<NodoTramite> tramites) {
            this.tramites = tramites;
            this.mensaje = "Lista de trámites obtenida";
            this.exitoso = true;
        }

        public List<NodoTramite> getTramites() { return tramites; }
        public void setTramites(List<NodoTramite> tramites) { this.tramites = tramites; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @Schema(description = "Respuesta genérica con mensaje")
    public static class MensajeResponse {

        @Schema(description = "Mensaje de respuesta", example = "Trámites asignados exitosamente al usuario")
        public String mensaje;

        @Schema(description = "Código de resultado", example = "TRAMITES_ASIGNADOS")
        public String codigo;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        public MensajeResponse(String mensaje, String codigo, boolean exitoso) {
            this.mensaje = mensaje;
            this.codigo = codigo;
            this.exitoso = exitoso;
        }

        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @GetMapping
    @Operation(
            summary = "Obtiene la pantalla inicial del módulo",
            description = "Retorna el estado inicial del sistema de modificación de trámites considerando el rol del usuario logueado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos iniciales obtenidos exitosamente",
                    content = @Content(schema = @Schema(implementation = DatosInicialesResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<DatosInicialesResponse> getDatosIniciales() {
        log.info("GET /api/v1/modificar-tramites - Página inicial");

        try {
            int bandera = 3;

            DatosInicialesResponse respuesta = new DatosInicialesResponse(
                    bandera,
                    "Sistema de modificación de trámites cargado",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al obtener datos iniciales", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/obtener-configuracion")
    @Operation(
            summary = "Obtiene la configuración de trámites asignados",
            description = "Consulta la configuración de trámites asignados a un usuario para una combinación de dependencia, unidad, trámite y rol."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Configuración obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = ConfiguracionTramitesResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ConfiguracionTramitesResponse> obtenerConfiguracion(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para consultar la configuración de trámites del usuario",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ObtenerConfiguracionRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "idDependencia": "1",
                                              "idUnidad": "UA001",
                                              "idTramite": "10",
                                              "rfcUsuario": "ABCD850101XXX",
                                              "idRole": "AUTORIZADOR"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody ObtenerConfiguracionRequest request) {

        log.info("POST /obtener-configuracion - RFC: {}, Rol: {}, Unidad: {}",
                request.getRfcUsuario(), request.getIdRole(), request.getIdUnidad());

        try {
            List<ReferenciasRoles> tramitesAsignados = new ArrayList<>();

            ReferenciasRoles ref1 = new ReferenciasRoles();
            ref1.setIdDependencia(request.getIdDependencia());
            ref1.setClaveUnidadAdministrativa(request.getIdUnidad());
            ref1.setIdTramite("1");
            ref1.setClaveUsuario(request.getRfcUsuario());
            ref1.setClaveRol(request.getIdRole());
            tramitesAsignados.add(ref1);

            ReferenciasRoles ref2 = new ReferenciasRoles();
            ref2.setIdDependencia(request.getIdDependencia());
            ref2.setClaveUnidadAdministrativa(request.getIdUnidad());
            ref2.setIdTramite("2");
            ref2.setClaveUsuario(request.getRfcUsuario());
            ref2.setClaveRol(request.getIdRole());
            tramitesAsignados.add(ref2);

            log.debug("Configuración obtenida: {} trámites", tramitesAsignados.size());

            return ResponseEntity.ok(new ConfiguracionTramitesResponse(tramitesAsignados));

        } catch (Exception e) {
            log.error("Error al obtener configuración", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/obtener-lista-tramites")
    @Operation(
            summary = "Obtiene la lista de trámites disponibles",
            description = "Retorna la lista de trámites disponibles para un usuario, unidad administrativa y rol específico."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de trámites obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = ListaTramitesResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ListaTramitesResponse> obtenerListaTramites(
            @Parameter(description = "RFC del usuario", example = "ABCD850101XXX", required = true)
            @RequestParam(name = "usuario", required = true) String usuario,

            @Parameter(description = "Clave de la unidad administrativa", example = "UA001", required = true)
            @RequestParam(name = "unidad", required = true) String unidad,

            @Parameter(description = "Rol del usuario", example = "AUTORIZADOR", required = true)
            @RequestParam(name = "rol", required = true) String rol) {

        log.info("GET /obtener-lista-tramites - Usuario: {}, Unidad: {}, Rol: {}",
                usuario, unidad, rol);

        try {
            if (usuario == null || usuario.trim().isEmpty() ||
                    unidad == null || unidad.trim().isEmpty() ||
                    rol == null || rol.trim().isEmpty()) {
                log.warn("Parámetros faltantes");
                return ResponseEntity.badRequest().build();
            }

            List<NodoTramite> tramites = new ArrayList<>();

            NodoTramite nodo1 = new NodoTramite();
            nodo1.setIdTipoTramite(1);
            nodo1.setDescripcionModalidad("Trámite 1");
            tramites.add(nodo1);

            NodoTramite nodo2 = new NodoTramite();
            nodo2.setIdTipoTramite(2);
            nodo2.setDescripcionModalidad("Trámite 2");
            tramites.add(nodo2);

            log.debug("Árbol de trámites obtenido: {} nodos", tramites.size());

            return ResponseEntity.ok(new ListaTramitesResponse(tramites));

        } catch (Exception e) {
            log.error("Error al obtener lista de trámites", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/asignar-tramites")
    @Operation(
            summary = "Asigna trámites a un usuario",
            description = "Asigna uno o varios trámites a un usuario para un rol específico. Los trámites deben enviarse separados por el caracter |."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Trámites asignados exitosamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class)))
    })
    public ResponseEntity<MensajeResponse> asignarTramites(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del usuario, rol y trámites a asignar",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = AsignarTramitesRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "idUnidad": "UA001",
                                              "rfcUsuario": "ABCD850101XXX",
                                              "idRole": "AUTORIZADOR",
                                              "tramitesSeleccionados": "1|2|3"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody AsignarTramitesRequest request) {

        log.info("POST /asignar-tramites - Usuario: {}, Unidad: {}, Rol: {}",
                request.getRfcUsuario(), request.getIdUnidad(), request.getIdRole());

        try {
            if (request.getRfcUsuario() == null || request.getRfcUsuario().trim().isEmpty()) {
                log.warn("RFC usuario vacío");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("RFC usuario requerido", "INVALID_USER", false));
            }

            if (request.getIdRole() == null || request.getIdRole().trim().isEmpty()) {
                log.warn("Rol vacío");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Rol requerido", "INVALID_ROLE", false));
            }

            if (request.getTramitesSeleccionados() == null || request.getTramitesSeleccionados().trim().isEmpty()) {
                log.warn("Trámites seleccionados vacío");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Debe seleccionar al menos un trámite", "INVALID_TRAMITES", false));
            }

            String[] tramitesArray = request.getTramitesSeleccionados().split("\\|");

            log.debug("Simulando asignación de {} trámites al usuario {}",
                    tramitesArray.length, request.getRfcUsuario());

            String tipoRol = determinarTipoRol(request.getIdRole());
            log.debug("Tipo de rol identificado: {}", tipoRol);

            MensajeResponse respuesta = new MensajeResponse(
                    "Trámites asignados exitosamente al usuario",
                    "TRAMITES_ASIGNADOS",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al asignar trámites", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MensajeResponse("Error interno del servidor", "INTERNAL_ERROR", false));
        }
    }

    private String determinarTipoRol(String idRole) {
        if (idRole.contains("AUTORIZADOR")) {
            return "AUTORIZADOR";
        } else if (idRole.contains("EMISOR_OPINION")) {
            return "EMISOR";
        } else if (idRole.contains("VERIFICADOR") ||
                idRole.contains("DICTAMINADOR") ||
                idRole.contains("CAPTURISTA_GUBERNAMENTAL")) {
            return "OPERATIVO";
        }
        return "DESCONOCIDO";
    }
}