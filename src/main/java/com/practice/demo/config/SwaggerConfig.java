package com.practice.demo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "MoviesPlay API",
                description = "This is a REST API which provides info about the most iconic movies from the big screen",
                version = "1.0.0"
        )
)
public class SwaggerConfig {
}
