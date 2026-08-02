package org.example.logmates.repo;

import org.example.logmates.model.CompanyProfile;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CompanyProfileRepository extends JpaRepository<CompanyProfile, Long> {}

