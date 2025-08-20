package com.victor.library.library2.controller;

import com.victor.library.library2.dto.LivroDTO;
import com.victor.library.library2.service.AutorService;
import com.victor.library.library2.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;
    private final AutorService autorService;

    @GetMapping
    public String getAll(Model model) {
        List<LivroDTO> livros = livroService.getAll();
        model.addAttribute("livros", livros);
        return "livros/lista";
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(livroService.getById(id));
    }


    @GetMapping("/novo")
    /* * Método para exibir o formulário de criação de um novo livro.
     * Ele adiciona um novo LivroDTO ao modelo e também a lista de autores disponíveis.
     */
    public String formNovo(Model model) {
        model.addAttribute("livro", new LivroDTO());
        model.addAttribute("autores", autorService.getAll());
        return "livros/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("livro") LivroDTO dto, BindingResult br, Model model) {
        if (br.hasErrors()) {
            // reenvia a lista de autores para o select no formulário
            model.addAttribute("autores", autorService.getAll());
            return "livros/form";
        }
        livroService.create(dto);
        return "redirect:/livros";
    }

    @GetMapping("/editar/{id}")
    /* * Método para exibir o formulário de edição de um livro existente.
     * Ele busca o livro pelo ID e adiciona ao modelo, além da lista de autores disponíveis.
     */
    public String formEditar(@PathVariable Long id, Model model) {
        model.addAttribute("livro", livroService.getById(id));
        model.addAttribute("autores", autorService.getAll());
        return "livros/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("livro") LivroDTO dto, BindingResult br, Model model) {
        if (br.hasErrors()) {
            // reenvia a lista de autores para o select no formulário
            model.addAttribute("autores", autorService.getAll());
            return "livros/form";
        }
        livroService.update(id, dto);
        return "redirect:/livros";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        livroService.delete(id);
        return "redirect:/livros";
    }
}
