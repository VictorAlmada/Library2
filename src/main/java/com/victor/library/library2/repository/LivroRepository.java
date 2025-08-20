package com.victor.library.library2.repository;

import com.victor.library.library2.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    // Additional query methods can be defined here if needed
}
