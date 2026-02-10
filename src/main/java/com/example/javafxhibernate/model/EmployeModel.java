package com.example.javafxhibernate.model;

import com.example.javafxhibernate.entity.Employe;
import javafx.beans.property.*;


public class EmployeModel {
    
    private final IntegerProperty id;
    private final StringProperty name;
    private final IntegerProperty niveau;
    private final StringProperty niveauLibelle;
    
    public EmployeModel(Employe employe) {
        this.id = new SimpleIntegerProperty(employe.getId());
        this.name = new SimpleStringProperty(employe.getName());
        this.niveau = new SimpleIntegerProperty(employe.getNiveau());
        this.niveauLibelle = new SimpleStringProperty(employe.getNiveauLibelle());
    }
    

    public IntegerProperty idProperty() {
        return id;
    }
    
    public StringProperty nameProperty() {
        return name;
    }
    
    public IntegerProperty niveauProperty() {
        return niveau;
    }
    
    public StringProperty niveauLibelleProperty() {
        return niveauLibelle;
    }
    
    // Getters pour les valeurs
    public int getId() {
        return id.get();
    }
    
    public String getName() {
        return name.get();
    }
    
    public int getNiveau() {
        return niveau.get();
    }
    
    public String getNiveauLibelle() {
        return niveauLibelle.get();
    }
    
    // Setters
    public void setId(int id) {
        this.id.set(id);
    }
    
    public void setName(String name) {
        this.name.set(name);
    }
    
    public void setNiveau(int niveau) {
        this.niveau.set(niveau);

        updateNiveauLibelle(niveau);
    }
    
    private void updateNiveauLibelle(int niveau) {
        if (niveau < 20) {
            this.niveauLibelle.set("Junior");
        } else if (niveau <= 50) {
            this.niveauLibelle.set("Senior");
        } else {
            this.niveauLibelle.set("Expert");
        }
    }
}
