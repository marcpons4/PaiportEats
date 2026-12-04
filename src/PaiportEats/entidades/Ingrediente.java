package PaiportEats.entidades;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

/**
 * Ingrediente
 */
@Entity 
@Table (name = "ingrediente")
public class Ingrediente {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column (name = "nombre", nullable = false, unique = true, length = 50)
    private String nombre;

    @Column (name = "esVegetariano", nullable = false)
    private boolean esVegetariano;

    @ManyToMany (mappedBy = "ingredientes")
    private Set<Plato> platos = new HashSet<>();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEsVegetariano() {
        return esVegetariano;
    }

    public void setEsVegetariano(boolean esVegetariano) {
        this.esVegetariano = esVegetariano;
    }

    public int getId() {
        return id;
    }

    public Ingrediente() {
    }

    public Ingrediente(String nombre, boolean esVegetariano) {
        this.nombre = nombre;
        this.esVegetariano = esVegetariano;
    }
    
}