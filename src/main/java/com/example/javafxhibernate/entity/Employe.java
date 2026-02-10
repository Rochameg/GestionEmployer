package com.example.javafxhibernate.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employe")
public class Employe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "niveau", nullable = false)
    private Integer niveau;
    

    public Employe() {
    }
    
    public Employe(String name, Integer niveau) {
        this.name = name;
        this.niveau = niveau;
    }
    

    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Integer getNiveau() {
        return niveau;
    }
    
    public void setNiveau(Integer niveau) {
        this.niveau = niveau;
    }
    

    @Transient
    public String getNiveauLibelle() {
        if (niveau == null) {
            return "";
        }
        if (niveau < 20) {
            return "Junior";
        } else if (niveau <= 50) {
            return "Senior";
        } else {
            return "Expert";
        }
    }
    
    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", niveau=" + niveau +
                ", libelle='" + getNiveauLibelle() + '\'' +
                '}';
    }
}
