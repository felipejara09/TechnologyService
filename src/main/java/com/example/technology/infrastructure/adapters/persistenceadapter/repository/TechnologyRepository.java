package com.example.technology.infrastructure.adapters.persistenceadapter.repository;

import com.example.technology.infrastructure.adapters.persistenceadapter.entity.TechnologyEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

public interface TechnologyRepository extends ReactiveCrudRepository<TechnologyEntity, UUID> {
    Mono<Boolean> existsByName(String name);
    Flux<TechnologyEntity> findAllByIdIn(List<UUID> ids);
}
