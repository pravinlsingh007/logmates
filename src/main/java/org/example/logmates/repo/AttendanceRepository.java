package org.example.logmates.repo;

import org.example.logmates.model.AttendanceEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<AttendanceEntry, Long> {
    Optional<AttendanceEntry> findByMonthAndEmployeeIdAndDay(String month, Long employeeId, Integer day);
    List<AttendanceEntry> findByEmployeeId(Long employeeId);
}

