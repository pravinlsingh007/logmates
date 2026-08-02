package org.example.logmates.repo;

import org.example.logmates.model.StatutorySettings;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatutoryRepository extends JpaRepository<StatutorySettings, Long> {}

