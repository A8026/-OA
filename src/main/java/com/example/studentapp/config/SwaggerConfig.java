package com.example.studentapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;

import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.AuthorizationScope;
import springfox.documentation.service.SecurityReference;

import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;

import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.Collections;


@Configuration
@EnableSwagger2   // ✅ 保持不变
public class SwaggerConfig {

    @Bean
    public Docket apiDocket() {

        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                // 扫描 Controller 所在包
                .apis(RequestHandlerSelectors.basePackage("com.example.studentapp.controller"))
                .paths(PathSelectors.any())
                .build()
                // 🔥 新增：Authorization Header 支持
                .securitySchemes(Collections.singletonList(apiKey()))
                .securityContexts(Collections.singletonList(securityContext()));
    }

    private ApiInfo apiInfo() {

        return new ApiInfoBuilder()
                .title("Student App 接口文档")
                .description("Spring Boot + JWT 登录体系接口文档")
                .version("1.0")
                .build();
    }

    /**
     * 声明 Authorization Header
     */
    private ApiKey apiKey() {
        return new ApiKey(
                "Authorization",   // 名称（Swagger UI 里显示）
                "Authorization",   // Header 名
                "header"
        );
    }

    /**
     * 让所有接口都可以使用 Authorization
     */
    private SecurityContext securityContext() {
        return SecurityContext.builder()
                .securityReferences(
                        Collections.singletonList(
                                new SecurityReference(
                                        "Authorization",
                                        new AuthorizationScope[0]
                                )
                        )
                )
                .build();
    }
}
