package com.example.technology.domain.api;

import com.example.technology.domain.model.Technology;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

public interface TechnologyServicePort {

    Mono<Technology> registerTechnology(String name, String description);
    Flux<Technology> findTechnologiesByIds(List<UUID> ids);
    Mono<Void> deleteTechnology(UUID technologyId);
}
