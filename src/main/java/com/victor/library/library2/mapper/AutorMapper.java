package com.victor.library.library2.mapper;

import com.victor.library.library2.dto.AutorDTO;
import com.victor.library.library2.model.Autor;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AutorMapper {

    AutorMapper INSTANCE = Mappers.getMapper(AutorMapper.class);

    AutorDTO toDTO(Autor autor);
    Autor toEntity(AutorDTO dto);
}
