package com.example.technology.domain.usecase;

import com.example.technology.domain.api.TechnologyServicePort;
import com.example.technology.domain.enums.TechnicalMessage;
import com.example.technology.domain.exceptions.BusinessException;
import com.example.technology.domain.model.Technology;
import com.example.technology.domain.spi.TechnologyPersistencePort;
import com.example.technology.domain.validation.TechnologyValidator;
import lombok.AllArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
public class TechnologyUseCase implements TechnologyServicePort {

    private final TechnologyPersistencePort persistencePort;

    @Override
    public Mono<Technology> registerTechnology(String name, String description) {
        Technology technology = buildTechnology(name, description);

        return TechnologyValidator.validate(technology)
                .thenReturn(technology)
                .flatMap(this::validateAndSave);
    }

    @Override
    public Flux<Technology> findTechnologiesByIds(List<UUID> ids) {
        if (ids == null || ids.isEmpty()) {
            return Flux.empty();
        }
        return persistencePort.findByIds(ids);
    }

    @Override
    public Mono<Void> deleteTechnology(UUID technologyId) {
        return persistencePort.existsById(technologyId)
                .flatMap(exists ->
                        Boolean.TRUE.equals(exists)
                                ? persistencePort.deleteById(technologyId)
                                : Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_NOT_FOUND))
                );
    }

    private Mono<Technology> validateAndSave(Technology technology) {
        return persistencePort.existsByName(technology.name())
                .flatMap(exists ->
                        Boolean.TRUE.equals(exists)
                                ? Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_ALREADY_EXISTS))
                                : persistencePort.save(technology)
                );
    }
    private Technology buildTechnology(String name, String description) {
        return new Technology(
                null,
                normalize(name),
                normalize(description)
        );
    }
    private String normalize(String value) {
        return value == null ? null : value.trim();
    }
}