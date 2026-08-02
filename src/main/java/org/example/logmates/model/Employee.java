package org.example.logmates.model;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String idNo;
    private String name;
    private String title;
    private String email;
    private String phone;
    private String mobile;

    /** ISO date string yyyy-MM-dd */
    private String joiningRaw;

    @Column(columnDefinition = "LONGTEXT")
    private String photo;

    private String esicNo;
    private String uan;
    private String wage;
    private boolean inRegister = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getIdNo() { return idNo; }
    public void setIdNo(String idNo) { this.idNo = idNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public String getJoiningRaw() { return joiningRaw; }
    public void setJoiningRaw(String joiningRaw) { this.joiningRaw = joiningRaw; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
    public String getEsicNo() { return esicNo; }
    public void setEsicNo(String esicNo) { this.esicNo = esicNo; }
    public String getUan() { return uan; }
    public void setUan(String uan) { this.uan = uan; }
    public String getWage() { return wage; }
    public void setWage(String wage) { this.wage = wage; }
    public boolean isInRegister() { return inRegister; }
    public void setInRegister(boolean inRegister) { this.inRegister = inRegister; }
}

