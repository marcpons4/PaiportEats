package PaiportEats.entidades;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Plato
 */

@Entity
@Table (name = "plato")
public class Plato {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column (name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column (name = "descripcion", nullable = true, length = 200)
    private String descripcion;

    @Column (name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column (name = "disponible", nullable = false)
    private boolean disponible;

    @OneToMany (mappedBy = "plato", cascade = CascadeType.PERSIST)
    private List<Linea_pedido> linea_pedidos;

    @ManyToMany
    @JoinTable (
        name = "plato_ingrediente",
        joinColumns = @JoinColumn (name = "plato_id"),
        inverseJoinColumns = @JoinColumn (name = "ingrediente_id")
    )
    private Set<Ingrediente> ingredientes = new HashSet<>();

    public Set<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(Set<Ingrediente> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getId() {
        return id;
    }

    public Plato() {
    }

    public Plato(String nombre, String descripcion, BigDecimal precio, boolean disponible) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.disponible = disponible;
    }
    

}