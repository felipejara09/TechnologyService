package com.example.technology.infrastructure.entrypoints.mapper;

import com.example.technology.domain.model.Technology;
import com.example.technology.infrastructure.entrypoints.dto.TechnologyDTO;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface TechnologyMapper {
    TechnologyDTO toDto(Technology technology);
}
