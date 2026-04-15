package com.example.technology.infrastructure.entrypoints.handler;

import com.example.technology.domain.api.TechnologyServicePort;
import com.example.technology.infrastructure.entrypoints.dto.TechnologyDTO;
import com.example.technology.infrastructure.entrypoints.mapper.TechnologyMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static com.example.technology.infrastructure.entrypoints.util.InfrastructureConstants.IDS_PARAM;
import static com.example.technology.infrastructure.entrypoints.util.InfrastructureConstants.IDS_SEPARATOR;


@Component
@AllArgsConstructor
public class TechnologyHandlerImpl {

    private final TechnologyServicePort technologyServicePort;
    private final TechnologyMapper technologyMapper;


    public Mono<ServerResponse> registerTechnology(ServerRequest request) {
        return request.bodyToMono(TechnologyDTO.class)
                .flatMap(dto ->
                        technologyServicePort.registerTechnology(
                                dto.getName(),
                                dto.getDescription()
                        )
                )
                .map(technologyMapper::toDto)
                .flatMap(response ->
                        ServerResponse.status(HttpStatus.CREATED).bodyValue(response)
                );
    }

    public Mono<ServerResponse> findTechnologiesByIds(ServerRequest request) {
        String idsParam = request.queryParam(IDS_PARAM).orElse("");

        if (idsParam.isBlank()) {
            return ServerResponse.ok().bodyValue(List.of());
        }

        List<UUID> ids = Arrays.stream(idsParam.split(IDS_SEPARATOR))
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .map(UUID::fromString)
                .toList();

        return ServerResponse.ok()
                .body(
                        technologyServicePort.findTechnologiesByIds(ids)
                                .map(technologyMapper::toDto),
                        TechnologyDTO.class
                );
    }

    public Mono<ServerResponse> deleteTechnology(ServerRequest request) {
        UUID technologyId = UUID.fromString(request.pathVariable("id"));

        return technologyServicePort.deleteTechnology(technologyId)
                .then(ServerResponse.noContent().build());
    }
}
