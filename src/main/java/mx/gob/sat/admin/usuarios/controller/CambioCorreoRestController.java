package mx.gob.sat.admin.usuarios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/cambio-correo")
@Slf4j
@Tag(name = "Cambio de Correo", description = "Cambiar la cuenta de correo electrónico : /admon/usuarios/cambioCorreo.action  | API para consultar y modificar el correo electrónico de usuarios")
public class CambioCorreoRestController {

    @Schema(description = "Respuesta inicial con datos del usuario y configuración del cambio de correo")
    public static class DatosInicialesResponse {

        @Schema(description = "Correo electrónico actual del usuario", example = "usuario@example.com")
        public String correoActual;

        @Schema(description = "Usuario actual", example = "usuario_demo")
        public String usuario;

        @Schema(description = "Nombre completo del usuario", example = "Juan García López")
        public String nombre;

        @Schema(description = "Indica si el cambio requiere firma digital", example = "false")
        public boolean requiereFirma;

        @Schema(description = "Indica si el usuario es externo", example = "false")
        public boolean esExterno;

        public DatosInicialesResponse(String correoActual, String usuario, String nombre,
                                      boolean requiereFirma, boolean esExterno) {
            this.correoActual = correoActual;
            this.usuario = usuario;
            this.nombre = nombre;
            this.requiereFirma = requiereFirma;
            this.esExterno = esExterno;
        }

        public String getCorreoActual() { return correoActual; }
        public void setCorreoActual(String correoActual) { this.correoActual = correoActual; }
        public String getUsuario() { return usuario; }
        public void setUsuario(String usuario) { this.usuario = usuario; }
        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }
        public boolean isRequiereFirma() { return requiereFirma; }
        public void setRequiereFirma(boolean requiereFirma) { this.requiereFirma = requiereFirma; }
        public boolean isEsExterno() { return esExterno; }
        public void setEsExterno(boolean esExterno) { this.esExterno = esExterno; }
    }

    @Schema(description = "Request para validar o cambiar el correo electrónico")
    public static class CambiarCorreoRequest {

        @Schema(description = "Nuevo correo electrónico", example = "nuevo.correo@example.com")
        public String correoNuevo;

        @Schema(description = "Confirmación del nuevo correo electrónico", example = "nuevo.correo@example.com")
        public String confirmarCorreoNuevo;

        public String getCorreoNuevo() { return correoNuevo; }
        public void setCorreoNuevo(String correoNuevo) { this.correoNuevo = correoNuevo; }
        public String getConfirmarCorreoNuevo() { return confirmarCorreoNuevo; }
        public void setConfirmarCorreoNuevo(String confirmarCorreoNuevo) { this.confirmarCorreoNuevo = confirmarCorreoNuevo; }
    }

    @Schema(description = "Request para obtener la cadena original de firma")
    public static class ObtenerCadenaOriginalRequest {

        @Schema(description = "Correo electrónico anterior", example = "usuario@example.com")
        public String correoAnterior;

        @Schema(description = "Nuevo correo electrónico", example = "nuevo.correo@example.com")
        public String correoNuevo;

        public String getCorreoAnterior() { return correoAnterior; }
        public void setCorreoAnterior(String correoAnterior) { this.correoAnterior = correoAnterior; }
        public String getCorreoNuevo() { return correoNuevo; }
        public void setCorreoNuevo(String correoNuevo) { this.correoNuevo = correoNuevo; }
    }

    @Schema(description = "Respuesta con la cadena original para firma digital")
    public static class CadenaOriginalResponse {

        @Schema(description = "Cadena original generada para la firma", example = "RFC123456ABC|usuario@example.com|nuevo.correo@example.com|1711411200000")
        public String cadenaOriginal;

        @Schema(description = "Mensaje de resultado", example = "Cadena original obtenida exitosamente")
        public String mensaje;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        public CadenaOriginalResponse(String cadenaOriginal) {
            this.cadenaOriginal = cadenaOriginal;
            this.mensaje = "Cadena original obtenida exitosamente";
            this.exitoso = true;
        }

        public String getCadenaOriginal() { return cadenaOriginal; }
        public void setCadenaOriginal(String cadenaOriginal) { this.cadenaOriginal = cadenaOriginal; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
    }

    @Schema(description = "Request para enviar firma digital y confirmar el cambio de correo")
    public static class EnviarFirmaRequest {

        @Schema(description = "Correo electrónico anterior", example = "usuario@example.com")
        public String correoAnterior;

        @Schema(description = "Nuevo correo electrónico", example = "nuevo.correo@example.com")
        public String correoNuevo;

        @Schema(description = "Cadena original utilizada para la firma", example = "RFC123456ABC|usuario@example.com|nuevo.correo@example.com|1711411200000")
        public String cadenaOriginal;

        @Schema(description = "Sello digital generado por el usuario", example = "MIIFakeSelloBase64")
        public String sello;

        @Schema(description = "Certificado digital en Base64 o representación equivalente", example = "MIIFakeCertificadoBase64")
        public String certificado;

        public String getCorreoAnterior() { return correoAnterior; }
        public void setCorreoAnterior(String correoAnterior) { this.correoAnterior = correoAnterior; }
        public String getCorreoNuevo() { return correoNuevo; }
        public void setCorreoNuevo(String correoNuevo) { this.correoNuevo = correoNuevo; }
        public String getCadenaOriginal() { return cadenaOriginal; }
        public void setCadenaOriginal(String cadenaOriginal) { this.cadenaOriginal = cadenaOriginal; }
        public String getSello() { return sello; }
        public void setSello(String sello) { this.sello = sello; }
        public String getCertificado() { return certificado; }
        public void setCertificado(String certificado) { this.certificado = certificado; }
    }

    @Schema(description = "Respuesta con el resultado del cambio de correo")
    public static class ResultadoCambioCorreoResponse {

        @Schema(description = "Nuevo correo electrónico registrado", example = "nuevo.correo@example.com")
        public String correoNuevo;

        @Schema(description = "Mensaje de resultado", example = "Correo electrónico modificado exitosamente")
        public String mensaje;

        @Schema(description = "Indica si la operación fue exitosa", example = "true")
        public boolean exitoso;

        @Schema(description = "Indica si hubo cambio de estado de la persona", example = "false")
        public boolean cambioEstadoPersona;

        @Schema(description = "Número máximo de días para confirmar el correo, cuando aplique", example = "30")
        public Long maximoDiasConfirmacion;

        public ResultadoCambioCorreoResponse(String correoNuevo, String mensaje, boolean exitoso,
                                             boolean cambioEstadoPersona, Long maximoDiasConfirmacion) {
            this.correoNuevo = correoNuevo;
            this.mensaje = mensaje;
            this.exitoso = exitoso;
            this.cambioEstadoPersona = cambioEstadoPersona;
            this.maximoDiasConfirmacion = maximoDiasConfirmacion;
        }

        public String getCorreoNuevo() { return correoNuevo; }
        public void setCorreoNuevo(String correoNuevo) { this.correoNuevo = correoNuevo; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
        public boolean isExitoso() { return exitoso; }
        public void setExitoso(boolean exitoso) { this.exitoso = exitoso; }
        public boolean isCambioEstadoPersona() { return cambioEstadoPersona; }
        public void setCambioEstadoPersona(boolean cambioEstadoPersona) { this.cambioEstadoPersona = cambioEstadoPersona; }
        public Long getMaximoDiasConfirmacion() { return maximoDiasConfirmacion; }
        public void setMaximoDiasConfirmacion(Long maximoDiasConfirmacion) { this.maximoDiasConfirmacion = maximoDiasConfirmacion; }
    }

    @Schema(description = "Respuesta genérica con mensaje")
    public static class MensajeResponse {

        @Schema(description = "Mensaje de respuesta", example = "Validación exitosa")
        public String mensaje;

        @Schema(description = "Código de resultado", example = "VALIDACION_OK")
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
            summary = "Obtiene los datos iniciales del módulo de cambio de correo",
            description = "Retorna el correo actual del usuario, su nombre, el identificador de usuario y banderas para saber si requiere firma digital o si es usuario externo."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Datos iniciales obtenidos exitosamente",
                    content = @Content(schema = @Schema(implementation = DatosInicialesResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<DatosInicialesResponse> getDatosIniciales() {
        log.info("GET /api/v1/cambio-correo - Obteniendo datos iniciales");

        try {
            String correoActual = "usuario@example.com";
            String usuario = "usuario_demo";
            String nombre = "Juan García López";
            boolean requiereFirma = false;
            boolean esExterno = false;

            log.debug("Datos iniciales cargados - Usuario: {}, Correo: {}", usuario, correoActual);

            DatosInicialesResponse respuesta = new DatosInicialesResponse(
                    correoActual, usuario, nombre, requiereFirma, esExterno);

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {
            log.error("Error al obtener datos iniciales", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/validar-cambio")
    @Operation(
            summary = "Valida el cambio de correo electrónico",
            description = "Valida que el nuevo correo no esté vacío, que coincida con su confirmación y que tenga un formato válido."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Validación exitosa",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                    content = @Content(schema = @Schema(implementation = MensajeResponse.class)))
    })
    public ResponseEntity<MensajeResponse> validarCambio(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos necesarios para validar el cambio de correo",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CambiarCorreoRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "correoNuevo": "nuevo.correo@example.com",
                                              "confirmarCorreoNuevo": "nuevo.correo@example.com"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody CambiarCorreoRequest request) {

        log.info("POST /validar-cambio - Correo nuevo: {}", request.getCorreoNuevo());

        try {
            if (request.getCorreoNuevo() == null || request.getCorreoNuevo().trim().isEmpty()) {
                log.warn("Correo nuevo vacío");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Correo electrónico requerido", "INVALID_CORREO", false));
            }

            if (request.getConfirmarCorreoNuevo() == null || request.getConfirmarCorreoNuevo().trim().isEmpty()) {
                log.warn("Confirmación de correo vacía");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Confirmación de correo requerida", "INVALID_CONFIRMACION", false));
            }

            if (!request.getCorreoNuevo().equals(request.getConfirmarCorreoNuevo())) {
                log.warn("Correos no coinciden");
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Los correos electrónicos no coinciden", "CORREOS_NO_COINCIDEN", false));
            }

            String patronCorreo = "^[A-Za-z0-9+_.-]+@(.+)$";
            if (!request.getCorreoNuevo().matches(patronCorreo)) {
                log.warn("Formato de correo inválido: {}", request.getCorreoNuevo());
                return ResponseEntity.badRequest()
                        .body(new MensajeResponse("Formato de correo electrónico inválido", "FORMATO_INVALIDO", false));
            }

            log.debug("Validación exitosa para correo: {}", request.getCorreoNuevo());

            return ResponseEntity.ok(
                    new MensajeResponse("Validación exitosa", "VALIDACION_OK", true)
            );

        } catch (Exception e) {
            log.error("Error al validar cambio", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new MensajeResponse("Error interno del servidor", "INTERNAL_ERROR", false));
        }
    }

    @PostMapping("/cambiar-correo-simple")
    @Operation(
            summary = "Cambia el correo electrónico sin firma digital",
            description = "Realiza el cambio de correo para usuarios internos o flujos que no requieren firma digital."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cambio de correo exitoso",
                    content = @Content(schema = @Schema(implementation = ResultadoCambioCorreoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "409", description = "El correo nuevo es igual al anterior",
                    content = @Content(schema = @Schema(implementation = ResultadoCambioCorreoResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ResultadoCambioCorreoResponse> cambiarCorreoSimple(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos necesarios para cambiar el correo sin firma",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = CambiarCorreoRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "correoNuevo": "nuevo.correo@example.com",
                                              "confirmarCorreoNuevo": "nuevo.correo@example.com"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody CambiarCorreoRequest request) {

        log.info("POST /cambiar-correo-simple - Correo nuevo: {}", request.getCorreoNuevo());

        try {
            if (request.getCorreoNuevo() == null || request.getCorreoNuevo().trim().isEmpty()) {
                log.warn("Correo nuevo vacío");
                return ResponseEntity.badRequest().build();
            }

            String correoAnterior = "usuario@example.com";

            if (correoAnterior.equals(request.getCorreoNuevo())) {
                log.warn("Correo igual al anterior");
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(new ResultadoCambioCorreoResponse(
                                request.getCorreoNuevo(),
                                "El correo nuevo es igual al anterior",
                                false, false, null
                        ));
            }

            log.debug("Simulando cambio de correo de {} a {}", correoAnterior, request.getCorreoNuevo());

            boolean cambioEstadoPersona = false;
            Long maximoDiasConfirmacion = null;

            log.debug("Cambio de correo exitoso. Nuevo correo: {}", request.getCorreoNuevo());

            return ResponseEntity.ok(new ResultadoCambioCorreoResponse(
                    request.getCorreoNuevo(),
                    "Correo electrónico modificado exitosamente",
                    true,
                    cambioEstadoPersona,
                    maximoDiasConfirmacion
            ));

        } catch (Exception e) {
            log.error("Error al cambiar correo simple", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/obtener-cadena-original")
    @Operation(
            summary = "Obtiene la cadena original para firma digital",
            description = "Genera la cadena original que debe firmarse en los flujos de cambio de correo con firma digital."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cadena original obtenida exitosamente",
                    content = @Content(schema = @Schema(implementation = CadenaOriginalResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<CadenaOriginalResponse> obtenerCadenaOriginal(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos para generar la cadena original",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = ObtenerCadenaOriginalRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "correoAnterior": "usuario@example.com",
                                              "correoNuevo": "nuevo.correo@example.com"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody ObtenerCadenaOriginalRequest request) {

        log.info("POST /obtener-cadena-original - Correo nuevo: {}", request.getCorreoNuevo());

        try {
            if (request.getCorreoAnterior() == null || request.getCorreoAnterior().trim().isEmpty()) {
                log.warn("Correo anterior vacío");
                return ResponseEntity.badRequest().build();
            }

            if (request.getCorreoNuevo() == null || request.getCorreoNuevo().trim().isEmpty()) {
                log.warn("Correo nuevo vacío");
                return ResponseEntity.badRequest().build();
            }

            log.debug("Simulando generación de cadena original");

            String cadenaOriginal = "RFC123456ABC|correo_anterior@example.com|"
                    + request.getCorreoNuevo() + "|" + System.currentTimeMillis();

            log.debug("Cadena original generada: {}", cadenaOriginal);

            return ResponseEntity.ok(new CadenaOriginalResponse(cadenaOriginal));

        } catch (Exception e) {
            log.error("Error al obtener cadena original", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/enviar-firma")
    @Operation(
            summary = "Confirma el cambio de correo con firma digital",
            description = "Procesa el cambio de correo para usuarios que requieren firma digital, validando la información de firma."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cambio de correo exitoso con firma",
                    content = @Content(schema = @Schema(implementation = ResultadoCambioCorreoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = ResultadoCambioCorreoResponse.class))),
            @ApiResponse(responseCode = "422", description = "Firma digital inválida",
                    content = @Content(schema = @Schema(implementation = ResultadoCambioCorreoResponse.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    public ResponseEntity<ResultadoCambioCorreoResponse> enviarFirma(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos necesarios para enviar la firma digital del cambio de correo",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = EnviarFirmaRequest.class),
                            examples = @ExampleObject(
                                    name = "Ejemplo request",
                                    value = """
                                            {
                                              "correoAnterior": "usuario@example.com",
                                              "correoNuevo": "nuevo.correo@example.com",
                                              "cadenaOriginal": "RFC123456ABC|usuario@example.com|nuevo.correo@example.com|1711411200000",
                                              "sello": "MIIFakeSelloBase64",
                                              "certificado": "MIIFakeCertificadoBase64"
                                            }
                                            """
                            )
                    )
            )
            @RequestBody EnviarFirmaRequest request) {

        log.info("POST /enviar-firma - Correo nuevo: {}", request.getCorreoNuevo());

        try {
            if (request.getCorreoNuevo() == null || request.getCorreoNuevo().trim().isEmpty()) {
                log.warn("Correo nuevo vacío");
                return ResponseEntity.badRequest().build();
            }

            if (request.getSello() == null || request.getSello().trim().isEmpty()) {
                log.warn("Sello vacío");
                return ResponseEntity.badRequest()
                        .body(new ResultadoCambioCorreoResponse(
                                request.getCorreoNuevo(),
                                "Firma digital requerida",
                                false, false, null
                        ));
            }

            log.debug("Simulando validación de firma digital");

            boolean firmaValida = true;

            if (!firmaValida) {
                log.warn("Firma digital inválida");
                return ResponseEntity.status(422)
                        .body(new ResultadoCambioCorreoResponse(
                                request.getCorreoNuevo(),
                                "Firma digital inválida",
                                false, false, null
                        ));
            }

            log.debug("Firma digital válida. Procesando cambio de correo");

            boolean cambioEstadoPersona = true;
            Long maximoDiasConfirmacion = 30L;

            log.debug("Cambio de correo exitoso con firma. Nuevo correo: {}", request.getCorreoNuevo());

            return ResponseEntity.ok(new ResultadoCambioCorreoResponse(
                    request.getCorreoNuevo(),
                    "Correo electrónico modificado exitosamente con firma digital",
                    true,
                    cambioEstadoPersona,
                    maximoDiasConfirmacion
            ));

        } catch (Exception e) {
            log.error("Error al enviar firma", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private boolean validarFormatoCorreo(String correo) {
        String patron = "^[A-Za-z0-9+_.-]+@(.+)$";
        return correo.matches(patron);
    }
}