package com.examen.RecuTicona.mappers;

import com.examen.RecuTicona.dto.EstudianteDTO;
import com.examen.RecuTicona.entity.Estudiante;
import com.examen.RecuTicona.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {NotaMapper.class})
public interface EstudianteMapper extends BaseMappers<Estudiante, EstudianteDTO> {
    @Mapping(source = "notas", target = "notas")
    EstudianteDTO toDTO(Estudiante estudiante);

    @InheritInverseConfiguration
    Estudiante toEntity(EstudianteDTO estudianteDTODTO);
}
