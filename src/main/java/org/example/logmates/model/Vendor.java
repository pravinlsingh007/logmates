package org.example.logmates.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vendors")
public class Vendor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String idNo;
    private String name;

    @Column(name = "trade_role")
    private String role;

    private String firm;
    private String mobile;

    @Column(columnDefinition = "LONGTEXT")
    private String photo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIdNo() { return idNo; }
    public void setIdNo(String idNo) { this.idNo = idNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getFirm() { return firm; }
    public void setFirm(String firm) { this.firm = firm; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
}

