package mx.gob.sat.admin.usuarios.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI tramitesOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Administracion de Usuarios")
                        .description("Servicio para la administración de usuarios en el sistema.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Equipo Backend")
                                .email("backend@empresa.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Documentación interna")
                        .url("https://empresa.local/docs"));
    }
}
