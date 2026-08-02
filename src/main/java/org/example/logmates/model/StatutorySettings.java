package org.example.logmates.model;

import jakarta.persistence.*;

@Entity
@Table(name = "statutory_settings")
public class StatutorySettings {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double pfEmpRate = 12;
    private double pfErRate = 12;
    private double esicEmpRate = 0.75;
    private double esicErRate = 3.25;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getPfEmpRate() { return pfEmpRate; }
    public void setPfEmpRate(double pfEmpRate) { this.pfEmpRate = pfEmpRate; }
    public double getPfErRate() { return pfErRate; }
    public void setPfErRate(double pfErRate) { this.pfErRate = pfErRate; }
    public double getEsicEmpRate() { return esicEmpRate; }
    public void setEsicEmpRate(double esicEmpRate) { this.esicEmpRate = esicEmpRate; }
    public double getEsicErRate() { return esicErRate; }
    public void setEsicErRate(double esicErRate) { this.esicErRate = esicErRate; }
}

