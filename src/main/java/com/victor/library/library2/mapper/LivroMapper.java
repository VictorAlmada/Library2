package com.victor.library.library2.mapper;

import com.victor.library.library2.dto.LivroDTO;
import com.victor.library.library2.model.Autor;
import com.victor.library.library2.model.Livro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import javax.crypto.spec.PSource;

@Mapper(componentModel = "spring")
public interface LivroMapper {

    @Mapping(source = "autor.id", target = "autorId")
    @Mapping(source = "autor.nome", target = "autorNome")
    LivroDTO toDTO(Livro livro);

    @Mapping(source = "autorId", target = "autor")
    Livro toEntity(LivroDTO dto);

    /*
     * Este método é usado para converter um ID de autor em um objeto Autor.
     * O MapStruct irá chamar este método quando encontrar um campo do tipo Autor
     * que precisa ser preenchido a partir de um ID.
     */
    default Autor map(Long autorId) {
        if (autorId == null) return null;
        Autor a = new Autor();
        a.setId(autorId);
        return a;
    }
}
