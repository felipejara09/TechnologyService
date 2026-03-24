package com.example.technology.infrastructure.entrypoints.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

import static com.example.technology.infrastructure.entrypoints.util.InfrastructureConstants.DESCRIPTION_MAX_LENGTH;
import static com.example.technology.infrastructure.entrypoints.util.InfrastructureConstants.NAME_MAX_LENGTH;

@Getter
@Setter
public class TechnologyDTO {

    private UUID id;

    @NotBlank
    @Size(max = NAME_MAX_LENGTH)
    private String name;

    @NotBlank
    @Size(max = DESCRIPTION_MAX_LENGTH)
    private String description;
}
