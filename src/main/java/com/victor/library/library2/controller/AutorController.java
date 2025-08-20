package com.victor.library.library2.controller;

import com.victor.library.library2.dto.AutorDTO;
import com.victor.library.library2.service.AutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {

    private final AutorService autorService;

    @GetMapping
    public String listar(Model model) {
        List<AutorDTO> autores = autorService.getAll();
        model.addAttribute("autores", autores);
        return "autores/lista";
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(autorService.getById(id));
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("autor", new AutorDTO());
        return "autores/form";
    }

    @PostMapping
    public String criar(@Valid AutorDTO dto) {
        autorService.create(dto);
        return "redirect:/autores";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        AutorDTO autor = autorService.getById(id);
        model.addAttribute("autor", autor);
        return "autores/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid AutorDTO dto) {
        autorService.update(id, dto);
        return "redirect:/autores";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        autorService.delete(id);
        return "redirect:/autores";
    }

}
