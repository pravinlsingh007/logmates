package org.example.logmates.repo;

import org.example.logmates.model.CardHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CardHistoryRepository extends JpaRepository<CardHistory, Long> {
    List<CardHistory> findAllByOrderByAtDesc();
}

