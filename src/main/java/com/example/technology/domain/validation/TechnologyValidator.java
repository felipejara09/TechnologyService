package com.example.technology.domain.validation;

import com.example.technology.domain.constants.DomainConstants;
import com.example.technology.domain.enums.TechnicalMessage;
import com.example.technology.domain.exceptions.BusinessException;
import com.example.technology.domain.model.Technology;
import reactor.core.publisher.Mono;


public final class TechnologyValidator {

    private TechnologyValidator() {
        throw new IllegalStateException("Utility class");
    }

    public static Mono<Void> validate(Technology technology) {

        if (technology.name() == null || technology.name().isBlank()) {
            return Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_NAME_REQUIRED));
        }

        if (technology.description() == null || technology.description().isBlank()) {
            return Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_DESCRIPTION_REQUIRED));
        }

        if (technology.name().length() > DomainConstants.MAX_NAME_LENGTH) {
            return Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_NAME_TOO_LONG));
        }

        if (technology.description().length() > DomainConstants.MAX_DESCRIPTION_LENGTH) {
            return Mono.error(new BusinessException(TechnicalMessage.TECHNOLOGY_DESCRIPTION_TOO_LONG));
        }

        return Mono.empty();
    }
}
