package org.example.logmates.model;

import jakarta.persistence.*;

@Entity
@Table(name = "company_profile")
public class CompanyProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String tagline;

    @Column(columnDefinition = "LONGTEXT")
    private String logo;

    @Column(columnDefinition = "LONGTEXT")
    private String logo2;

    private String accent;
    private String signatoryName;

    @Column(columnDefinition = "LONGTEXT")
    private String signature;

    private String ownerPassword;
    private String viewerPassword;
    private boolean profileSet;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTagline() { return tagline; }
    public void setTagline(String tagline) { this.tagline = tagline; }
    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }
    public String getLogo2() { return logo2; }
    public void setLogo2(String logo2) { this.logo2 = logo2; }
    public String getAccent() { return accent; }
    public void setAccent(String accent) { this.accent = accent; }
    public String getSignatoryName() { return signatoryName; }
    public void setSignatoryName(String signatoryName) { this.signatoryName = signatoryName; }
    public String getSignature() { return signature; }
    public void setSignature(String signature) { this.signature = signature; }
    public String getOwnerPassword() { return ownerPassword; }
    public void setOwnerPassword(String ownerPassword) { this.ownerPassword = ownerPassword; }
    public String getViewerPassword() { return viewerPassword; }
    public void setViewerPassword(String viewerPassword) { this.viewerPassword = viewerPassword; }
    public boolean isProfileSet() { return profileSet; }
    public void setProfileSet(boolean profileSet) { this.profileSet = profileSet; }
}

