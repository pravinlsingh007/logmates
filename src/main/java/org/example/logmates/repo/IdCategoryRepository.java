package org.example.logmates.repo;

import org.example.logmates.model.IdCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IdCategoryRepository extends JpaRepository<IdCategory, Long> {
    Optional<IdCategory> findByPrefix(String prefix);
}

