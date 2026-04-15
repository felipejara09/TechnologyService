package com.example.technology.infrastructure.adapters.persistenceadapter;

import com.example.technology.domain.model.Technology;
import com.example.technology.domain.spi.TechnologyPersistencePort;
import com.example.technology.infrastructure.adapters.persistenceadapter.mapper.TechnologyEntityMapper;
import com.example.technology.infrastructure.adapters.persistenceadapter.repository.TechnologyRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@Component
@AllArgsConstructor
public class TechnologyPersistenceAdapter implements TechnologyPersistencePort {

    private final TechnologyRepository repository;
    private final TechnologyEntityMapper mapper;

    @Override
    public Mono<Boolean> existsByName(String name){
        return repository.existsByName(name);
    }

    @Override
    public Mono<Technology> save(Technology technology) {
        return repository.save(mapper.toEntity(technology))
                .map(mapper::toDomain);
    }

    @Override
    public Flux<Technology> findByIds(List<UUID> ids){
        return repository.findAllByIdIn(ids)
                .map(mapper::toDomain);
    }


    @Override
    public Mono<Boolean> existsById(UUID technologyId) {
        return repository.existsById(technologyId);
    }

    @Override
    public Mono<Void> deleteById(UUID technologyId) {
        return repository.deleteById(technologyId);
    }

}
