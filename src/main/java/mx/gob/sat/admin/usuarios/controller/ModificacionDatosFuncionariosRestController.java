package mx.gob.sat.admin.usuarios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import mx.gob.sat.admin.usuarios.model.PersonaInterna;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller para Modificación de Datos de Funcionarios
 * URL Base: /api/v1/modificar-datos-funcionarios
 *
 * Este controller maneja la consulta y modificación de datos de funcionarios.
 * Principalmente modifica el puesto, pero puede extenderse para otros datos.
 * Incluye validaciones de permisos basadas en roles del usuario logueado.
 * Actualmente con mocks para happy path.
 */
@RestController
@RequestMapping("/api/v1/modificar-datos-funcionarios")
@Slf4j
@Tag(name = "Modificación de Datos de Funcionarios", description = "Modificación de datos de funcionarios : /admon/usuarios/modificarDatosFuncionarios.action  | API para consultar y modificar datos de funcionarios")
public class ModificacionDatosFuncionariosRestController {

    // ============================================
    // DTOs (Data Transfer Objects)
    // ============================================

    /**
     * Respuesta DTO para página inicial
     */
    @Schema(description = "Respuesta inicial del módulo de modificación de datos de funcionarios")
    public static class DatosInicialesResponse {

        @Schema(description = "Mensaje de respuesta", example = "Sistema de modificación de datos de funcionarios cargado")
        public String mensaje;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        public DatosInicialesResponse(String mensaje, boolean exitoso) {
            this.mensaje = mensaje;
            this.exitoso = exitoso;
        }

        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    /**
     * Request DTO para obtener datos de funcionario
     */
    @Schema(description = "Request para consultar los datos de un funcionario por RFC")
    public static class ObtenerDatosFuncionarioRequest {

        @Schema(description = "RFC del funcionario a consultar", example = "GALO850101ABC")
        public String rfc;

        public String getRfc() { return rfc; }
        public void setRfc(String rfc) { this.rfc = rfc; }
    }

    /**
     * Response DTO para datos de funcionario
     */
    @Schema(description = "Respuesta con los datos del funcionario y permisos de edición")
    public static class DatosFuncionarioResponse {

        @Schema(description = "RFC del funcionario", example = "GALO850101ABC")
        public String rfc;

        @Schema(description = "Nombre del funcionario", example = "Juan")
        public String nombre;

        @Schema(description = "Apellido paterno del funcionario", example = "García")
        public String apellidoPaterno;

        @Schema(description = "Apellido materno del funcionario", example = "López")
        public String apellidoMaterno;

        @Schema(description = "Puesto actual del funcionario", example = "Analista de Sistemas")
        public String puesto;

        @Schema(description = "Correo electrónico del funcionario", example = "juan.garcia@example.com")
        public String correo;

        @Schema(description = "Indica si el usuario logueado puede editar al funcionario", example = "true")
        public boolean puedeEditar;

        @Schema(description = "Razón por la cual no se puede editar, en caso de aplicar", example = "El usuario no tiene permisos para editar este registro")
        public String razonNoEdicion;

        public DatosFuncionarioResponse(String rfc, String nombre, String apellidoPaterno,
                                        String apellidoMaterno, String puesto, String correo,
                                        boolean puedeEditar, String razonNoEdicion) {
            this.rfc = rfc;
            this.nombre = nombre;
            this.apellidoPaterno = apellidoPaterno;
            this.apellidoMaterno = apellidoMaterno;
            this.puesto = puesto;
            this.correo = correo;
            this.puedeEditar = puedeEditar;
            this.razonNoEdicion = razonNoEdicion;
        }

        public String getRfc() { return rfc; }
        public void setRfc(String rfc) { this.rfc = rfc; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public String getApellidoPaterno() { return apellidoPaterno; }
        public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }
        public String getApellidoMaterno() { return apellidoMaterno; }
        public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }
        public String getPuesto() { return puesto; }
        public void setPuesto(String puesto) { this.puesto = puesto; }
        public String getCorreo() { return correo; }
        public void setCorreo(String correo) { this.correo = correo; }
        public boolean isPuedeEditar() { return puedeEditar; }
        public void setPuedeEditar(boolean puedeEditar) { this.puedeEditar = puedeEditar; }
        public String getRazonNoEdicion() { return razonNoEdicion; }
        public void setRazonNoEdicion(String razonNoEdicion) { this.razonNoEdicion = razonNoEdicion; }
    }

    /**
     * Request DTO para guardar datos modificados
     */
    @Schema(description = "Request para guardar los datos modificados de un funcionario")
    public static class GuardarDatosFuncionarioRequest {

        @Schema(description = "RFC del funcionario a modificar", example = "GALO850101ABC")
        public String rfc;

        @Schema(description = "Nuevo puesto del funcionario", example = "Jefe de Departamento")
        public String puesto;

        public String getRfc() { return rfc; }
        public void setRfc(String rfc) { this.rfc = rfc; }
        public String getPuesto() { return puesto; }
        public void setPuesto(String puesto) { this.puesto = puesto; }
    }

    /**
     * Response DTO para mensaje
     */
    @Schema(description = "Respuesta genérica con mensaje de resultado")
    public static class MensajeResponse {

        @Schema(description = "Mensaje de respuesta", example = "Datos del funcionario actualizados exitosamente")
        public String mensaje;

        @Schema(description = "Código de resultado", example = "DATOS_FUNCIONARIO_ACTUALIZADO")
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

    // ============================================
    // ENDPOINTS
    // ============================================

    /**
     * ENDPOINT 1: GET /api/v1/modificar-datos-funcionarios
     */
    @GetMapping
    @Operation(
            summary = "Obtiene la pantalla inicial del módulo",
            description = "Retorna el estado inicial del sistema de modificación de datos de funcionarios."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos iniciales obtenidos exitosamente",
                    content = @Content(schema = @Schema(implementation = DatosInicialesResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<DatosInicialesResponse> getDatosIniciales() {
        log.info("GET /api/v1/modificar-datos-funcionarios - Página inicial");

        try {
            DatosInicialesResponse respuesta = new DatosInicialesResponse(
                    "Sistema de modificación de datos de funcionarios cargado",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al obtener datos iniciales", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * ENDPOINT 2: POST /api/v1/modificar-datos-funcionarios/obtener-datos-funcionario
     */
    @PostMapping("/obtener-datos-funcionario")
    @Operation(
            summary = "Obtiene los datos de un funcionario por RFC",
            description = "Consulta la información de un funcionario y valida si el usuario tiene permisos para editarlo."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos del funcionario obtenidos exitosamente",
                    content = @Content(schema = @Schema(implementation = DatosFuncionarioResponse.class))),
            @ApiResponse(responseCode = "400", description = "RFC inválido o faltante",
                    content = @Content(schema = @Schema(implementation = DatosFuncionarioResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para editar"),
            @ApiResponse(responseCode = "404", description = "Funcionario no encontrado"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<DatosFuncionarioResponse> obtenerDatosFuncionario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "RFC del funcionario a consultar",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ObtenerDatosFuncionarioRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "rfc": "GALO850101ABC"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody ObtenerDatosFuncionarioRequest request) {

        log.info("POST /obtener-datos-funcionario - RFC: {}", request.getRfc());

        try {
            if (request.getRfc() == null || request.getRfc().trim().isEmpty()) {
                log.warn("RFC vacío");
                return ResponseEntity.badRequest()
                        .body(new DatosFuncionarioResponse(
                                "", "", "", "", "", "",
                                false, "RFC es requerido"
                        ));
            }

            String rfcUpperCase = request.getRfc().toUpperCase();

            PersonaInterna funcionario = new PersonaInterna();
            funcionario.setRfc(rfcUpperCase);
            funcionario.setApellidoPaterno("García");
            funcionario.setApellidoMaterno("López");
            funcionario.setNombrePuesto("Analista de Sistemas");

            boolean puedeEditar = true;
            String razonNoEdicion = null;

            log.debug("Funcionario encontrado: {} - Puede editar: {}",
                    rfcUpperCase, puedeEditar);

            DatosFuncionarioResponse respuesta = new DatosFuncionarioResponse(
                    funcionario.getRfc(),
                    "nombre persona",
                    funcionario.getApellidoPaterno(),
                    funcionario.getApellidoMaterno(),
                    funcionario.getNombrePuesto(),
                    "correo",
                    puedeEditar,
                    razonNoEdicion
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al obtener datos del funcionario", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * ENDPOINT 3: POST /api/v1/modificar-datos-funcionarios/guardar-datos-funcionario
     */
    @PostMapping("/guardar-datos-funcionario")
    @Operation(
            summary = "Guarda los datos modificados de un funcionario",
            description = "Actualiza la información editable del funcionario, actualmente el puesto."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos guardados exitosamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "403", description = "Sin permisos para editar",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "404", description = "Funcionario no encontrado",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class)))
    })
    public ResponseEntity<MensajeResponse> guardarDatosFuncionario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del funcionario a actualizar",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = GuardarDatosFuncionarioRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "rfc": "GALO850101ABC",
                                              "puesto": "Jefe de Departamento"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody GuardarDatosFuncionarioRequest request) {

        log.info("POST /guardar-datos-funcionario - RFC: {}, Puesto: {}",
                request.getRfc(), request.getPuesto());

        try {
            if (request.getRfc() == null || request.getRfc().trim().isEmpty()) {
                log.warn("RFC vacío");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("RFC es requerido", "INVALID_RFC", false));
            }

            if (request.getPuesto() == null || request.getPuesto().trim().isEmpty()) {
                log.warn("Puesto vacío");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Puesto es requerido", "INVALID_PUESTO", false));
            }

            String rfcUpperCase = request.getRfc().toUpperCase();

            log.debug("Simulando actualización de puesto para usuario: {}", rfcUpperCase);

            PersonaInterna funcionario = new PersonaInterna();
            funcionario.setRfc(rfcUpperCase);
            funcionario.setNombrePuesto(request.getPuesto());

            log.debug("Puesto actualizado a: {}", request.getPuesto());

            MensajeResponse respuesta = new MensajeResponse(
                    "Datos del funcionario actualizados exitosamente",
                    "DATOS_FUNCIONARIO_ACTUALIZADO",
                    true
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al guardar datos del funcionario", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MensajeResponse("Error interno del servidor", "INTERNAL_ERROR", false));
        }
    }

    // ============================================
    // MÉTODOS AUXILIARES
    // ============================================

    private PersonaInterna crearPersonaInternaMock(String rfc, String nombre,
                                                   String apellidoPaterno, String puesto) {
        PersonaInterna persona = new PersonaInterna();
        persona.setRfc(rfc);
        persona.setApellidoPaterno(apellidoPaterno);
        persona.setNombrePuesto(puesto);
        return persona;
    }
}