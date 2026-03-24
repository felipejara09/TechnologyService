package com.example.technology.domain.usecase;

import com.example.technology.domain.exceptions.BusinessException;
import com.example.technology.domain.model.Technology;
import com.example.technology.domain.spi.TechnologyPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;
import java.util.UUID;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TechnologyUseCaseTest {

    @Mock
    private TechnologyPersistencePort persistencePort;

    private TechnologyUseCase useCase;

    @BeforeEach
    void setUp() {
        useCase = new TechnologyUseCase(persistencePort);
    }

    @Test
    void should_register_technology_successfully() {
        Technology saved = new Technology(UUID.randomUUID(), "Java", "Backend language");

        when(persistencePort.existsByName("Java")).thenReturn(Mono.just(false));
        when(persistencePort.save(any(Technology.class))).thenReturn(Mono.just(saved));

        StepVerifier.create(useCase.registerTechnology("  Java  ", "  Backend language  "))
                .expectNext(saved)
                .verifyComplete();

        ArgumentCaptor<Technology> captor = ArgumentCaptor.forClass(Technology.class);
        verify(persistencePort).save(captor.capture());

        Technology techToSave = captor.getValue();
        assert techToSave.name().equals("Java");
        assert techToSave.description().equals("Backend language");
    }

    @Test
    void should_fail_when_technology_already_exists() {
        when(persistencePort.existsByName("Java")).thenReturn(Mono.just(true));

        StepVerifier.create(useCase.registerTechnology("Java", "Backend language"))
                .expectError(BusinessException.class)
                .verify();

        verify(persistencePort, never()).save(any());
    }

    @Test
    void should_fail_validation_before_repository_call() {
        StepVerifier.create(useCase.registerTechnology("", "Backend language"))
                .expectError(BusinessException.class)
                .verify();

        verifyNoInteractions(persistencePort);
    }

    @Test
    void should_return_empty_when_ids_are_null() {
        StepVerifier.create(useCase.findTechnologiesByIds(null))
                .verifyComplete();

        verifyNoInteractions(persistencePort);
    }

    @Test
    void should_return_empty_when_ids_are_empty() {
        StepVerifier.create(useCase.findTechnologiesByIds(List.of()))
                .verifyComplete();

        verifyNoInteractions(persistencePort);
    }

    @Test
    void should_find_technologies_by_ids() {
        List<UUID> ids = List.of(UUID.randomUUID(), UUID.randomUUID());
        Technology tech1 = new Technology(ids.get(0), "Java", "Backend");
        Technology tech2 = new Technology(ids.get(1), "Python", "Scripting");

        when(persistencePort.findByIds(ids)).thenReturn(Flux.just(tech1, tech2));

        StepVerifier.create(useCase.findTechnologiesByIds(ids))
                .expectNext(tech1)
                .expectNext(tech2)
                .verifyComplete();

        verify(persistencePort).findByIds(ids);
    }
}
