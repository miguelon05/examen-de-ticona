package com.examen.RecuTicona.mappers;

import com.examen.RecuTicona.dto.NotaDTO;
import com.examen.RecuTicona.entity.Nota;
import com.examen.RecuTicona.mappers.base.BaseMappers;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface NotaMapper extends BaseMappers<Nota, NotaDTO> {
    @Mapping(source = "estudiante.id", target = "estudianteId")
    @Mapping(source = "materia.id", target = "materiaId")
    NotaDTO toDTO(Nota nota);

    @InheritInverseConfiguration
    Nota toEntity(NotaDTO notaDTO);
}
