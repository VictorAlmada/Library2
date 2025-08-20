package com.victor.library.library2.service;

import com.victor.library.library2.dto.AutorDTO;
import com.victor.library.library2.exception.ResourceNotFoundException;
import com.victor.library.library2.mapper.AutorMapper;
import com.victor.library.library2.model.Autor;
import com.victor.library.library2.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    public List<AutorDTO> getAll() {
        return autorRepository.findAll().stream()
                .map(autorMapper::toDTO).toList();
    }

    public AutorDTO getById(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com ID: " + id));
        return autorMapper.toDTO(autor);
    }

    public AutorDTO create(AutorDTO dto) {
        Autor autor = autorMapper.toEntity(dto);
        return autorMapper.toDTO(autorRepository.save(autor));
    }

    public AutorDTO update(Long id, AutorDTO dto) {
        Autor existente = autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com ID: " + id));
        existente.setNome(dto.getNome());
        existente.setNacionalidade(dto.getNacionalidade());
        return autorMapper.toDTO(autorRepository.save(existente));
    }

    public void delete(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Autor não encontrado com ID: " + id);
        }
        autorRepository.deleteById(id);
    }
}
