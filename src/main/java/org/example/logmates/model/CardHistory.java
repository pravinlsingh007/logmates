package org.example.logmates.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "card_history")
public class CardHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long empRef;
    private String name;
    private String title;
    private String idNo;

    @Column(name = "action_type")
    private String action;

    @Column(name = "at_time")
    @JsonProperty("at")
    private Instant at = Instant.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getEmpRef() { return empRef; }
    public void setEmpRef(Long empRef) { this.empRef = empRef; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getIdNo() { return idNo; }
    public void setIdNo(String idNo) { this.idNo = idNo; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public Instant getAt() { return at; }
    public void setAt(Instant at) { this.at = at; }
}

