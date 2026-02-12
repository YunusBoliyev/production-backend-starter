package com.production_backend_starter.config;

import com.production_backend_starter.config.properties.ApplicationProperties;
import com.production_backend_starter.filter.OncePerRequestCustomFilter;
import com.production_backend_starter.utill.AppConstants;
import org.springdoc.core.customizers.OpenApiCustomizer;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.media.StringSchema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class SwaggerConfig {

    private final OncePerRequestCustomFilter filter;
    private final ApplicationProperties applicationProperties;

    private static final String PROJECT_NAME = "Role Based CORE project ";

    @Bean
    public OpenAPI buildOpenAPIConfig() {
        log.info("initializing Open Api | SwaggerUI");
        final var securitySchemeName = "bearerAuth";
        final var apiTitle = String.format("%s API", PROJECT_NAME);

        Server server = new Server();
        server.setUrl(applicationProperties.getUrl());

        return new OpenAPI()
                .addServersItem(server)
//                .externalDocs(
//                        new ExternalDocumentation()
//                                .description("Documentation")
//                                .url("https://docs.google.com/document/d/1qT7tQpj-01NjeLWgIlPqexmBzsqCJQbtD51HsBIRVrY")
//                )
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(
                        new Components()
                                .addSecuritySchemes(
                                        securitySchemeName,
                                        new SecurityScheme()
                                                .name(securitySchemeName)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                )
                )
                .info(new Info()
                        .title(apiTitle)
                        .version("1.0.0")
                        .description("This is a sample Spring Boot RESTFul service using OpenAPI 3.")
                        .contact(new Contact()
                                .name("Yunus Boliyev")
                                .email("menejment521@gmail.com"))
                        .license(new License()));
    }

    @Bean
    public FilterRegistrationBean<OncePerRequestCustomFilter> swaggerBasicAuthFilterRegistration() {
        FilterRegistrationBean<OncePerRequestCustomFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(filter);
        registrationBean.addUrlPatterns("/swagger/*", "/v2/api-docs", "/swagger-ui.html");
        registrationBean.setName("SwaggerBasicAuthFilter");
        return registrationBean;
    }

    // 🟩 Har bir endpoint uchun Accept-Language header’ini qo‘shuvchi konfiguratsiya
    @Bean
    public OpenApiCustomizer addGlobalAcceptLanguageHeader() {
        return openApi -> openApi.getPaths().values().forEach(pathItem ->
                pathItem.readOperations().forEach(operation -> {
                    Parameter acceptLanguage = new Parameter()
                            .in("header")
                            .required(false)
                            .name("Accept-Language")
                            .description("Request language (uz, en, ru)")
                            .schema(new StringSchema()._default(AppConstants.DEFAULT_LANGUAGE)); // masalan: "uz"
                    operation.addParametersItem(acceptLanguage);
                })
        );
    }
}
