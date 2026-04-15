package com.example.technology.domain.spi;

import com.example.technology.domain.model.Technology;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

public interface TechnologyPersistencePort {
    Mono<Boolean> existsByName(String name);
    Mono<Technology> save (Technology technology);
    Flux<Technology> findByIds(List<UUID> ids);

    Mono<Boolean> existsById(UUID technologyId);
    Mono<Void> deleteById(UUID technologyId);
}
