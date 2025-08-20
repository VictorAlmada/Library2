package com.victor.library.library2.service;

import com.victor.library.library2.dto.LivroDTO;
import com.victor.library.library2.exception.ResourceNotFoundException;
import com.victor.library.library2.mapper.LivroMapper;
import com.victor.library.library2.model.Autor;
import com.victor.library.library2.model.Livro;
import com.victor.library.library2.repository.AutorRepository;
import com.victor.library.library2.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final LivroMapper livroMapper;
    private final AutorRepository autorRepository;

    public List<LivroDTO> getAll() {
        return livroRepository.findAll()
                .stream().map(livroMapper::toDTO).toList();
    }

    public LivroDTO getById(Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com o ID: " + id));
        return livroMapper.toDTO(livro);
    }

    public LivroDTO create(LivroDTO dto) {
        // Verifica se o autor existe antes de criar o livro
        Autor autor = autorRepository.findById(dto.getAutorId())
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com o ID: " + dto.getAutorId()));

        Livro livro = livroMapper.toEntity(dto);
        livro.setAutor(autor);
        return livroMapper.toDTO(livroRepository.save(livro));
    }

    public LivroDTO update(Long id, LivroDTO dto) {
        // Verifica se o livro existe antes de atualizar
        Livro existente = livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com o ID: " + id));

        // Verifica se o autor existe antes de atualizar o livro
        Autor autor = autorRepository.findById(dto.getAutorId())
                .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com o ID: " + dto.getAutorId()));

        // Atualiza os campos do livro existente
        existente.setTitulo(dto.getTitulo());
        existente.setAno(dto.getAno());
        existente.setAutor(autor);

        // Salva o livro atualizado e retorna o DTO
        return livroMapper.toDTO(livroRepository.save(existente));
    }

    public void delete(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new ResourceNotFoundException("Livro não encontrado com o ID: " + id);
        }
        livroRepository.deleteById(id);
    }
}
