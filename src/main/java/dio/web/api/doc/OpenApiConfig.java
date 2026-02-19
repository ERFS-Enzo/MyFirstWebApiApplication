package dio.web.api.doc;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Title - Rest API",
                description = "API de exemplo de uso de Springboot Rest API",
                version = "1.0",
                termsOfService = "Termo de uso: Open source",
                contact = @Contact(
                        name = "Seu nome",
                        url = "https://www.seusite.com.br",
                        email = "voce@seusite.com.br"
                ),
                license = @License(
                        name = "Licença - Sua Empresa",
                        url = "https://www.seusite.com.br"
                )
        )
)
public class OpenApiConfig {
}
