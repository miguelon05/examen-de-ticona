package com.examen.RecuTicona.mappers;

import com.examen.RecuTicona.dto.MateriaDTO;
import com.examen.RecuTicona.entity.Materia;
import com.examen.RecuTicona.mappers.base.BaseMappers;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MateriaMapper extends BaseMappers<Materia, MateriaDTO> {

}
