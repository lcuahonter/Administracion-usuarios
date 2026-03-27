package mx.gob.sat.admin.usuarios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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
@RequestMapping("/api/v1/desasignar-roles")
@Slf4j
@Tag(name = "Desasignar Roles", description = "Desasignar roles asignados a los funcionarios : /admon/usuarios/desasignarRoles.action  | API para consultar y desasignar roles de usuarios")
public class DesasignarRolesRestController {

    @Schema(description = "Respuesta con los datos iniciales para la desasignación de roles")
    public static class DatosInicialesResponse {

        @Schema(description = "Lista de dependencias disponibles")
        public List<Dependencia> dependencias;

        @Schema(description = "Lista de unidades administrativas disponibles")
        public List<UnidadAdministrativa> unidades;

        @Schema(description = "Usuario actual", example = "usuario_demo")
        public String usuario;

        @Schema(description = "Rol predominante del usuario", example = "ROLE_ADMIN")
        public String rolPredominante;

        @Schema(description = "Bandera de control", example = "3")
        public int bandera;

        public DatosInicialesResponse(List<Dependencia> dependencias,
                                      List<UnidadAdministrativa> unidades,
                                      String usuario, String rolPredominante,
                                      int bandera) {
            this.dependencias = dependencias;
            this.unidades = unidades;
            this.usuario = usuario;
            this.rolPredominante = rolPredominante;
            this.bandera = bandera;
        }

        public List<Dependencia> getDependencias() { return dependencias; }
        public void setDependencias(List<Dependencia> dependencias) { this.dependencias = dependencias; }
        public List<UnidadAdministrativa> getUnidades() { return unidades; }
        public void setUnidades(List<UnidadAdministrativa> unidades) { this.unidades = unidades; }
        public String getUsuario() { return usuario; }
        public void setUsuario(String usuario) { this.usuario = usuario; }
        public String getRolPredominante() { return rolPredominante; }
        public void setRolPredominante(String rolPredominante) { this.rolPredominante = rolPredominante; }
        public int getBandera() { return bandera; }
        public void setBandera(int bandera) { this.bandera = bandera; }
    }

    @Schema(description = "Request para obtener dependencias asignadas")
    public static class ObtenerDependenciasRequest {

        @Schema(description = "RFC o identificador del usuario", example = "ABC123456XYZ")
        public String usuario;

        @Schema(description = "Rol del usuario", example = "ROLE_ADMIN")
        public String rol;

        public String getUsuario() { return usuario; }
        public void setUsuario(String usuario) { this.usuario = usuario; }
        public String getRol() { return rol; }
        public void setRol(String rol) { this.rol = rol; }
    }

    @Schema(description = "Request para obtener unidades asignadas")
    public static class ObtenerUnidadesRequest {

        @Schema(description = "RFC o identificador del usuario", example = "ABC123456XYZ")
        public String usuario;

        @Schema(description = "Dependencia seleccionada", example = "1")
        public String dependencia;

        @Schema(description = "Rol del usuario", example = "ROLE_ADMIN")
        public String rol;

        public String getUsuario() { return usuario; }
        public void setUsuario(String usuario) { this.usuario = usuario; }
        public String getDependencia() { return dependencia; }
        public void setDependencia(String dependencia) { this.dependencia = dependencia; }
        public String getRol() { return rol; }
        public void setRol(String rol) { this.rol = rol; }
    }

    @Schema(description = "Request para obtener la configuración del usuario")
    public static class ObtenerConfiguracionRequest {

        @Schema(description = "ID de la dependencia", example = "1")
        public String idDependencia;

        @Schema(description = "ID o clave de la unidad administrativa", example = "UA001")
        public String idUnidad;

        @Schema(description = "RFC del usuario", example = "ABC123456XYZ")
        public String rfcUsuario;

        @Schema(description = "ID o clave del rol", example = "ROLE_ADMIN")
        public String idRole;

        public String getIdDependencia() { return idDependencia; }
        public void setIdDependencia(String idDependencia) { this.idDependencia = idDependencia; }
        public String getIdUnidad() { return idUnidad; }
        public void setIdUnidad(String idUnidad) { this.idUnidad = idUnidad; }
        public String getRfcUsuario() { return rfcUsuario; }
        public void setRfcUsuario(String rfcUsuario) { this.rfcUsuario = rfcUsuario; }
        public String getIdRole() { return idRole; }
        public void setIdRole(String idRole) { this.idRole = idRole; }
    }

    @Schema(description = "Request para desasignar un rol")
    public static class DesasignarRolRequest {

        @Schema(description = "ID de la dependencia", example = "1")
        public String idDependencia;

        @Schema(description = "ID o clave de la unidad administrativa", example = "UA001")
        public String idUnidad;

        @Schema(description = "RFC del usuario", example = "ABC123456XYZ")
        public String rfcUsuario;

        @Schema(description = "ID o clave del rol a desasignar", example = "ROLE_ADMIN")
        public String idRole;

        public String getIdDependencia() { return idDependencia; }
        public void setIdDependencia(String idDependencia) { this.idDependencia = idDependencia; }
        public String getIdUnidad() { return idUnidad; }
        public void setIdUnidad(String idUnidad) { this.idUnidad = idUnidad; }
        public String getRfcUsuario() { return rfcUsuario; }
        public void setRfcUsuario(String rfcUsuario) { this.rfcUsuario = rfcUsuario; }
        public String getIdRole() { return idRole; }
        public void setIdRole(String idRole) { this.idRole = idRole; }
    }

    @Schema(description = "Respuesta con la configuración de roles asignados al usuario")
    public static class ConfiguracionUsuarioResponse {

        @ArraySchema(schema = @Schema(implementation = ReferenciasRoles.class))
        public List<ReferenciasRoles> rolesAsignados;

        @Schema(description = "Mensaje de resultado", example = "Configuración obtenida exitosamente")
        public String mensaje;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        public ConfiguracionUsuarioResponse(List<ReferenciasRoles> rolesAsignados) {
            this.rolesAsignados = rolesAsignados;
            this.mensaje = "Configuración obtenida exitosamente";
            this.exitoso = true;
        }

        public List<ReferenciasRoles> getRolesAsignados() { return rolesAsignados; }
        public void setRolesAsignados(List<ReferenciasRoles> rolesAsignados) { this.rolesAsignados = rolesAsignados; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @Schema(description = "Respuesta genérica con mensaje")
    public static class MensajeResponse {

        @Schema(description = "Mensaje de respuesta", example = "Rol desasignado exitosamente del usuario")
        public String mensaje;

        @Schema(description = "Código de resultado", example = "ROLE_DESASIGNADO")
        public String codigo;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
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

        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @GetMapping
    @Operation(
            summary = "Obtiene datos iniciales para desasignación de roles",
            description = "Carga dependencias, unidades administrativas, usuario actual y rol predominante."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos iniciales obtenidos exitosamente",
                    content = @Content(schema = @Schema(implementation = DatosInicialesResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<DatosInicialesResponse> getDatosIniciales() {
        log.info("GET /api/v1/desasignar-roles - Obteniendo datos iniciales");

        try {
            List<Dependencia> dependencias = new ArrayList<>();
            Dependencia dep1 = new Dependencia();
            dep1.setIdDependencia(1);
            dep1.setNombre("Dependencia 1");
            dependencias.add(dep1);

            List<UnidadAdministrativa> unidades = new ArrayList<>();
            UnidadAdministrativa ua1 = new UnidadAdministrativa();
            ua1.setClave("UA001");
            ua1.setNombre("Unidad Administrativa 1");
            unidades.add(ua1);

            String usuarioActual = "usuario_demo";
            String rolPredominante = "ROLE_ADMIN";
            int bandera = 3;

            DatosInicialesResponse respuesta = new DatosInicialesResponse(
                    dependencias, unidades, usuarioActual, rolPredominante, bandera);

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al obtener datos iniciales", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/obtener-dependencias-asignadas")
    @Operation(
            summary = "Obtiene dependencias asignadas a un usuario",
            description = "Retorna las dependencias donde el usuario tiene roles asignados."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Dependencias obtenidas exitosamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = Dependencia.class)))),
            @ApiResponse(responseCode = "204", description = "El usuario no tiene dependencias asignadas"),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<List<Dependencia>> obtenerDependenciasAsignadas(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del usuario y rol para consultar dependencias asignadas",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ObtenerDependenciasRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "usuario": "ABC123456XYZ",
                                              "rol": "ROLE_ADMIN"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody ObtenerDependenciasRequest request) {

        log.info("POST /obtener-dependencias-asignadas - Usuario: {}, Rol: {}",
                request.getUsuario(), request.getRol());

        try {
            if (request.getUsuario() == null || request.getUsuario().trim().isEmpty()) {
                log.warn("Usuario vacío");
                return ResponseEntity.badRequest().build();
            }

            List<Dependencia> dependencias = new ArrayList<>();

            Dependencia dep1 = new Dependencia();
            dep1.setIdDependencia(1);
            dep1.setNombre("Dependencia Asignada 1");
            dependencias.add(dep1);

            Dependencia dep2 = new Dependencia();
            dep2.setIdDependencia(2);
            dep2.setNombre("Dependencia Asignada 2");
            dependencias.add(dep2);

            if (dependencias.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(dependencias);

        } catch (Exception e) {
            log.error("Error al obtener dependencias asignadas", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/obtener-unidades-asignadas")
    @Operation(
            summary = "Obtiene unidades administrativas asignadas a un usuario",
            description = "Retorna las unidades administrativas donde el usuario tiene roles asignados para una dependencia específica."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Unidades obtenidas exitosamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = UnidadAdministrativa.class)))),
            @ApiResponse(responseCode = "204", description = "El usuario no tiene unidades asignadas"),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<List<UnidadAdministrativa>> obtenerUnidadesAsignadas(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del usuario, dependencia y rol para consultar unidades asignadas",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ObtenerUnidadesRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "usuario": "ABC123456XYZ",
                                              "dependencia": "1",
                                              "rol": "ROLE_ADMIN"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody ObtenerUnidadesRequest request) {

        log.info("POST /obtener-unidades-asignadas - Usuario: {}, Dependencia: {}, Rol: {}",
                request.getUsuario(), request.getDependencia(), request.getRol());

        try {
            if (request.getUsuario() == null || request.getUsuario().trim().isEmpty()) {
                log.warn("Usuario vacío");
                return ResponseEntity.badRequest().build();
            }

            List<UnidadAdministrativa> unidades = new ArrayList<>();

            UnidadAdministrativa ua1 = new UnidadAdministrativa();
            ua1.setClave("UA001");
            ua1.setNombre("Unidad Administrativa Asignada 1");
            unidades.add(ua1);

            UnidadAdministrativa ua2 = new UnidadAdministrativa();
            ua2.setClave("UA002");
            ua2.setNombre("Unidad Administrativa Asignada 2");
            unidades.add(ua2);

            if (unidades.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(unidades);

        } catch (Exception e) {
            log.error("Error al obtener unidades asignadas", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/obtener-configuracion-usuario")
    @Operation(
            summary = "Obtiene la configuración de roles de un usuario",
            description = "Consulta los roles asignados a un usuario para una combinación de dependencia, unidad y rol."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Configuración obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = ConfiguracionUsuarioResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ConfiguracionUsuarioResponse> obtenerConfiguracionUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para consultar la configuración del usuario",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ObtenerConfiguracionRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "idDependencia": "1",
                                              "idUnidad": "UA001",
                                              "rfcUsuario": "ABC123456XYZ",
                                              "idRole": "ROLE_ADMIN"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody ObtenerConfiguracionRequest request) {

        log.info("POST /obtener-configuracion-usuario - Usuario: {}, Dependencia: {}, Unidad: {}, Rol: {}",
                request.getRfcUsuario(), request.getIdDependencia(),
                request.getIdUnidad(), request.getIdRole());

        try {
            if (request.getRfcUsuario() == null || request.getRfcUsuario().trim().isEmpty()) {
                log.warn("RFC usuario vacío");
                return ResponseEntity.badRequest().build();
            }

            List<ReferenciasRoles> rolesAsignados = new ArrayList<>();

            ReferenciasRoles ref1 = new ReferenciasRoles();
            ref1.setClaveUsuario(request.getRfcUsuario());
            ref1.setIdDependencia(request.getIdDependencia());
            ref1.setClaveUnidadAdministrativa(request.getIdUnidad());
            ref1.setClaveRol(request.getIdRole());
            rolesAsignados.add(ref1);

            ReferenciasRoles ref2 = new ReferenciasRoles();
            ref2.setClaveUsuario(request.getRfcUsuario());
            ref2.setIdDependencia(request.getIdDependencia());
            ref2.setClaveUnidadAdministrativa(request.getIdUnidad());
            ref2.setClaveRol("ROLE_REVISOR");
            rolesAsignados.add(ref2);

            return ResponseEntity.ok(new ConfiguracionUsuarioResponse(rolesAsignados));

        } catch (Exception e) {
            log.error("Error al obtener configuración del usuario", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/desactivar-rol")
    @Operation(
            summary = "Desasigna un rol de un usuario",
            description = "Elimina un rol asignado a un usuario, validando previamente si tiene tareas pendientes."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Rol desasignado exitosamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parámetros inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "409", description = "El usuario tiene tareas pendientes",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class)))
    })
    public ResponseEntity<MensajeResponse> desactivarRol(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del rol a desasignar",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = DesasignarRolRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "idDependencia": "1",
                                              "idUnidad": "UA001",
                                              "rfcUsuario": "ABC123456XYZ",
                                              "idRole": "ROLE_ADMIN"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody DesasignarRolRequest request) {

        log.info("POST /desactivar-rol - Usuario: {}, Dependencia: {}, Unidad: {}, Rol: {}",
                request.getRfcUsuario(), request.getIdDependencia(),
                request.getIdUnidad(), request.getIdRole());

        try {
            if (request.getRfcUsuario() == null || request.getRfcUsuario().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("RFC usuario requerido", "INVALID_USER", false));
            }

            if (request.getIdRole() == null || request.getIdRole().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Rol requerido", "INVALID_ROLE", false));
            }

            boolean tieneTareas = false;

            if (tieneTareas) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(new MensajeResponse(
                                "Usuario tiene tareas pendientes. No se puede desasignar rol",
                                "TAREAS_PENDIENTES",
                                false
                        ));
            }

            MensajeResponse respuesta = new MensajeResponse(
                    "Rol desasignado exitosamente del usuario",
                    "ROLE_DESASIGNADO",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al desasignar rol", e);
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

    private ReferenciasRoles crearReferenciaRolMock(String usuario, String dependencia,
                                                    String unidad, String rol) {
        ReferenciasRoles ref = new ReferenciasRoles();
        ref.setClaveUsuario(usuario);
        ref.setIdDependencia(dependencia);
        ref.setClaveUnidadAdministrativa(unidad);
        ref.setClaveRol(rol);
        return ref;
    }
}