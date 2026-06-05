package br.com.fiap.orbitguard.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI orbitGuardOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("OrbitGuard API")
                        .description("API REST da plataforma OrbitGuard para monitoramento de regiões de risco, sensores IoT, leituras ambientais, alertas, abrigos, recursos, ocorrências e histórico de risco.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Enzo Maciel")
                                .email("enzommaciel@gmail.com"))
                        .license(new License()
                                .name("Uso acadêmico - FIAP Global Solution")))
                .externalDocs(new ExternalDocumentation()
                        .description("Repositório do projeto OrbitGuard")
                        .url("https://github.com/"));
    }
}