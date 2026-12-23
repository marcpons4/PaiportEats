package PaiportEats.entidades;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Cliente
 */
@Entity 
@Table (name = "cliente")
public class Cliente {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column (name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column (name = "email", nullable = false, unique = true, length = 70)
    private String email;

    @Column (name = "telefono", nullable = false)
    private String telefono;

    @Column (name = "direccion", nullable = false, length = 100)
    private String direccion;

    //cuando elimine un cliente se eliminarán todos sus pedidos asociados
    @OneToMany (mappedBy = "cliente", cascade = CascadeType.REMOVE)
    private List<Pedido> pedidos;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getId() {
        return id;
    }
    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public Cliente() {
    }

    public Cliente(String nombre, String email, String telefono, String direccion) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    
}