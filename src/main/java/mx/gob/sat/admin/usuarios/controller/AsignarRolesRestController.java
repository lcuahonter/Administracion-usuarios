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
@RequestMapping("/api/v1/asignar-roles")
@Slf4j
@Tag(
        name = "Asignar Roles",
        description = "Creación de funcionarios y asignación de roles : /admon/usuarios/asignarRoles.action | API REST para la creación de usuarios y asignación de roles, dependencias, unidades administrativas y trámites"
)
public class AsignarRolesRestController {

    @Schema(description = "Respuesta con los datos iniciales para la pantalla de asignación de roles")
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

        public List<Dependencia> getDependencias() { return dependencias; }
        public void setDependencias(List<Dependencia> dependencias) { this.dependencias = dependencias; }
        public List<UnidadAdministrativa> getUnidades() { return unidades; }
        public void setUnidades(List<UnidadAdministrativa> unidades) { this.unidades = unidades; }
        public String getUsuario() { return usuario; }
        public void setUsuario(String usuario) { this.usuario = usuario; }
        public String getRolPredominante() { return rolPredominante; }
        public void setRolPredominante(String rolPredominante) { this.rolPredominante = rolPredominante; }
    }

    @Schema(description = "Request para crear un usuario")
    public static class CrearUsuarioRequest {

        @Schema(description = "RFC del usuario", example = "ABCD850101XXX")
        public String rfc;

        @Schema(description = "Nombre del usuario", example = "Juan")
        public String nombre;

        @Schema(description = "Apellido paterno", example = "Pérez")
        public String apellidoPaterno;

        @Schema(description = "Apellido materno", example = "López")
        public String apellidoMaterno;

        @Schema(description = "Correo electrónico", example = "juan.perez@sat.gob.mx")
        public String correo;

        @Schema(description = "Puesto del usuario", example = "Analista")
        public String puesto;

        @Schema(description = "Número de empleado", example = "12345")
        public String numeroEmpleado;

        public String getRfc() { return rfc; }
        public void setRfc(String rfc) { this.rfc = rfc; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getApellidoPaterno() { return apellidoPaterno; }
        public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }
        public String getApellidoMaterno() { return apellidoMaterno; }
        public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }
        public String getCorreo() { return correo; }
        public void setCorreo(String correo) { this.correo = correo; }
        public String getPuesto() { return puesto; }
        public void setPuesto(String puesto) { this.puesto = puesto; }
        public String getNumeroEmpleado() { return numeroEmpleado; }
        public void setNumeroEmpleado(String numeroEmpleado) { this.numeroEmpleado = numeroEmpleado; }
    }

    @Schema(description = "Request para asignar un rol a un usuario")
    public static class AsignarRolRequest {

        @Schema(description = "Usuario al que se asignará el rol", example = "RFC123456ABC")
        public String usuarioAsignar;

        @Schema(description = "Rol a asignar", example = "ROLE_ADMIN")
        public String rolAsignar;

        @Schema(description = "Id o clave de la dependencia", example = "1")
        public String dependencia;

        @Schema(description = "Clave de la unidad administrativa", example = "UA001")
        public String unidadAdministrativa;

        public String getUsuarioAsignar() { return usuarioAsignar; }
        public void setUsuarioAsignar(String usuarioAsignar) { this.usuarioAsignar = usuarioAsignar; }
        public String getRolAsignar() { return rolAsignar; }
        public void setRolAsignar(String rolAsignar) { this.rolAsignar = rolAsignar; }
        public String getDependencia() { return dependencia; }
        public void setDependencia(String dependencia) { this.dependencia = dependencia; }
        public String getUnidadAdministrativa() { return unidadAdministrativa; }
        public void setUnidadAdministrativa(String unidadAdministrativa) { this.unidadAdministrativa = unidadAdministrativa; }
    }

    @Schema(description = "Request para obtener dependencias asignadas")
    public static class ObtenerDependenciasRequest {

        @Schema(description = "Rol a consultar", example = "ROLE_ADMIN")
        public String rol;

        @Schema(description = "Usuario a consultar", example = "RFC123456ABC")
        public String usuario;

        public String getRol() { return rol; }
        public void setRol(String rol) { this.rol = rol; }
        public String getUsuario() { return usuario; }
        public void setUsuario(String usuario) { this.usuario = usuario; }
    }

    @Schema(description = "Respuesta genérica de operación")
    public static class MensajeResponse {

        @Schema(description = "Mensaje del resultado", example = "Rol asignado exitosamente al usuario")
        public String mensaje;

        @Schema(description = "Código de resultado", example = "ROLE_ASIGNADO")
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

        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @Schema(description = "Respuesta de usuario creado")
    public static class UsuarioCreatedResponse {

        @Schema(description = "RFC del usuario creado", example = "ABCD850101XXX")
        public String rfc;

        @Schema(description = "Nombre completo del usuario", example = "Juan Pérez")
        public String nombre;

        @Schema(description = "Correo del usuario", example = "juan.perez@sat.gob.mx")
        public String correo;

        @Schema(description = "Mensaje de resultado", example = "Usuario creado exitosamente")
        public String mensaje;

        @Schema(description = "Indicador de éxito", example = "true")
        public boolean exitoso;

        public UsuarioCreatedResponse(String rfc, String nombre, String correo) {
            this.rfc = rfc;
            this.nombre = nombre;
            this.correo = correo;
            this.mensaje = "Usuario creado exitosamente";
            this.exitoso = true;
        }

        public String getRfc() { return rfc; }
        public void setRfc(String rfc) { this.rfc = rfc; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getCorreo() { return correo; }
        public void setCorreo(String correo) { this.correo = correo; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @GetMapping
    @Operation(
            summary = "Obtiene los datos iniciales",
            description = "Retorna dependencias, unidades administrativas, usuario actual y rol predominante para la pantalla de asignación de roles"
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
        log.info("GET /api/v1/asignar-roles - Obteniendo datos iniciales");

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

            DatosInicialesResponse respuesta = new DatosInicialesResponse(
                    dependencias, unidades, usuarioActual, rolPredominante);

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al obtener datos iniciales", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/crear-usuario")
    @Operation(
            summary = "Crea un nuevo usuario",
            description = "Crea un nuevo usuario en el sistema con RFC, nombre, correo y datos laborales"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Usuario creado correctamente",
                    content = @Content(schema = @Schema(implementation = UsuarioCreatedResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos",
                    content = @Content
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "Usuario ya existe",
                    content = @Content
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = UsuarioCreatedResponse.class))
            )
    })
    public ResponseEntity<UsuarioCreatedResponse> crearUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para crear un nuevo usuario",
                    required = true,
                    content = @Content(schema = @Schema(implementation = CrearUsuarioRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody CrearUsuarioRequest request) {

        log.info("POST /crear-usuario - RFC: {}, Nombre: {}", request.getRfc(), request.getNombre());

        try {
            if (request.getRfc() == null || request.getRfc().trim().isEmpty()) {
                log.warn("RFC vacío");
                return ResponseEntity.badRequest().build();
            }

            if (request.getCorreo() == null || request.getCorreo().trim().isEmpty()) {
                log.warn("Correo vacío");
                return ResponseEntity.badRequest().build();
            }

            UsuarioCreatedResponse respuesta = new UsuarioCreatedResponse(
                    request.getRfc(),
                    request.getNombre() + " " + request.getApellidoPaterno(),
                    request.getCorreo()
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al crear usuario", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new UsuarioCreatedResponse("ERROR", "ERROR", ""));
        }
    }

    @PostMapping("/asignar-rol")
    @Operation(
            summary = "Asigna un rol a un usuario",
            description = "Asigna un rol a un usuario junto con su dependencia y unidad administrativa"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Rol asignado correctamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Parámetros inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "409",
                    description = "Rol ya asignado",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))
            )
    })
    public ResponseEntity<MensajeResponse> asignarRol(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para asignar un rol",
                    required = true,
                    content = @Content(schema = @Schema(implementation = AsignarRolRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody AsignarRolRequest request) {

        log.info("POST /asignar-rol - Usuario: {}, Rol: {}, Dep: {}, UA: {}",
                request.getUsuarioAsignar(),
                request.getRolAsignar(),
                request.getDependencia(),
                request.getUnidadAdministrativa());

        try {
            if (request.getUsuarioAsignar() == null || request.getUsuarioAsignar().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Usuario requerido", "INVALID_USER", false));
            }

            if (request.getRolAsignar() == null || request.getRolAsignar().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Rol requerido", "INVALID_ROLE", false));
            }

            MensajeResponse respuesta = new MensajeResponse(
                    "Rol asignado exitosamente al usuario",
                    "ROLE_ASIGNADO",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al asignar rol", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MensajeResponse("Error interno del servidor", "INTERNAL_ERROR", false));
        }
    }

    @PostMapping("/obtener-dependencias-asignadas")
    @Operation(
            summary = "Obtiene dependencias asignadas",
            description = "Retorna las dependencias asignadas para un rol y usuario"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Dependencias obtenidas correctamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = Dependencia.class)))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "204",
                    description = "Sin dependencias asignadas",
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
    public ResponseEntity<List<Dependencia>> obtenerDependenciasAsignadas(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para consultar dependencias asignadas",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ObtenerDependenciasRequest.class))
            )
            @org.springframework.web.bind.annotation.RequestBody ObtenerDependenciasRequest request) {

        log.info("POST /obtener-dependencias-asignadas - Rol: {}, Usuario: {}",
                request.getRol(), request.getUsuario());

        try {
            if (request.getRol() == null || request.getRol().trim().isEmpty()) {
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

    @GetMapping("/obtener-unidades-asignadas")
    @Operation(
            summary = "Obtiene unidades asignadas",
            description = "Retorna las unidades administrativas asignadas para un rol y dependencia"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Unidades obtenidas correctamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = UnidadAdministrativa.class)))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "204",
                    description = "Sin unidades asignadas",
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
    public ResponseEntity<List<UnidadAdministrativa>> obtenerUnidadesAsignadas(
            @Parameter(description = "Id o clave del rol", example = "ROLE_ADMIN")
            @RequestParam(name = "rol", required = true) String rolId,
            @Parameter(description = "Id de la dependencia", example = "1")
            @RequestParam(name = "dependencia", required = true) String dependenciaId) {

        log.info("GET /obtener-unidades-asignadas - Rol: {}, Dependencia: {}", rolId, dependenciaId);

        try {
            if (rolId == null || rolId.trim().isEmpty() ||
                    dependenciaId == null || dependenciaId.trim().isEmpty()) {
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

    @GetMapping("/obtener-tramites-rol")
    @Operation(
            summary = "Obtiene los trámites de un rol",
            description = "Retorna la lista de trámites asignados a un rol específico"
    )
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Trámites obtenidos correctamente",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = TipoTramite.class)))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "204",
                    description = "Sin trámites asignados",
                    content = @Content
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Rol inválido",
                    content = @Content
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "500",
                    description = "Error interno del servidor",
                    content = @Content
            )
    })
    public ResponseEntity<List<TipoTramite>> obtenerTramitesRol(
            @Parameter(description = "Nombre o clave del rol", example = "ROLE_ADMIN")
            @RequestParam(name = "rol", required = true) String rol) {

        log.info("GET /obtener-tramites-rol - Rol: {}", rol);

        try {
            if (rol == null || rol.trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }

            List<TipoTramite> tramites = new ArrayList<>();

            TipoTramite t1 = new TipoTramite();
            t1.setNombre("Trámite del rol 1");
            tramites.add(t1);

            TipoTramite t2 = new TipoTramite();
            t2.setNombre("Trámite del rol 2");
            tramites.add(t2);

            if (tramites.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(tramites);

        } catch (Exception e) {
            log.error("Error al obtener trámites del rol", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}