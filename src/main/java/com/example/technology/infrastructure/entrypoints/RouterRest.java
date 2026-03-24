package com.example.technology.infrastructure.entrypoints;

import com.example.technology.infrastructure.entrypoints.dto.TechnologyDTO;
import com.example.technology.infrastructure.entrypoints.handler.TechnologyHandlerImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/v1/technologies",
                    method = org.springframework.web.bind.annotation.RequestMethod.POST,
                    beanClass = TechnologyHandlerImpl.class,
                    beanMethod = "registerTechnology",
                    operation = @Operation(
                            operationId = "registerTechnology",
                            summary = "Register a new technology",
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = TechnologyDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(responseCode = "201", description = "Technology created",
                                            content = @Content(schema = @Schema(implementation = TechnologyDTO.class))),
                                    @ApiResponse(responseCode = "400", description = "Invalid request")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/api/v1/technologies",
                    method = org.springframework.web.bind.annotation.RequestMethod.GET,
                    beanClass = TechnologyHandlerImpl.class,
                    beanMethod = "findTechnologiesByIds",
                    operation = @Operation(
                            operationId = "findTechnologiesByIds",
                            summary = "Find technologies by ids",
                            parameters = {
                                    @Parameter(name = "ids", in = ParameterIn.QUERY,
                                            description = "Comma-separated UUID list",
                                            example = "3fa85f64-5717-4562-b3fc-2c963f66afa6,123e4567-e89b-12d3-a456-426614174000")
                            },
                            responses = {
                                    @ApiResponse(responseCode = "200", description = "Technologies found")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(TechnologyHandlerImpl handler) {
        return route()
                .POST("/api/v1/technologies", handler::registerTechnology)
                .GET("/api/v1/technologies", handler::findTechnologiesByIds)
                .build();
    }
}
