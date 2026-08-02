package org.example.logmates.model;

import jakarta.persistence.*;

/**
 * An ID category / prefix (e.g. STAFF, VENDOR, INTERN) with its own running counter.
 */
@Entity
@Table(name = "id_categories")
public class IdCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 14)
    private String prefix;

    @Column(nullable = false)
    private int counter = 1;

    public IdCategory() {}
    public IdCategory(String prefix, int counter) { this.prefix = prefix; this.counter = counter; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPrefix() { return prefix; }
    public void setPrefix(String prefix) { this.prefix = prefix; }
    public int getCounter() { return counter; }
    public void setCounter(int counter) { this.counter = counter; }
}

