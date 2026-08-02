package org.example.logmates.model;

import jakarta.persistence.*;

@Entity
@Table(name = "attendance_entries",
       uniqueConstraints = @UniqueConstraint(columnNames = {"att_month", "employee_id", "att_day"}))
public class AttendanceEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** yyyy-MM */
    @Column(name = "att_month", nullable = false, length = 7)
    private String month;

    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    @Column(name = "att_day", nullable = false)
    private Integer day;

    /** P | A | L | H | HD */
    @Column(length = 2)
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public Integer getDay() { return day; }
    public void setDay(Integer day) { this.day = day; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

