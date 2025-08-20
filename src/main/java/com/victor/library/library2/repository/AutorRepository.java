package com.victor.library.library2.repository;

import com.victor.library.library2.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    // Additional query methods can be defined here if needed
}
