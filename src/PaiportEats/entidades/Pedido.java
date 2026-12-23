package PaiportEats.entidades;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Pedido
 */
@Entity 
@Table (name = "pedido")
public class Pedido {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column (name = "fecha", nullable = false)
    private LocalDate fecha = LocalDate.now();

    @Column (name = "estado", nullable = false, length = 30)
    private String estado;
    
    @Column (name = "direcciondeentrega", nullable = false, length = 100)
    private String direcciondeEntrega;

    @ManyToOne
    @JoinColumn (
        name = "cliente",
        nullable = false
    )
    private Cliente cliente;

    //cuando se persista un pedido, se persistirán automáticamente todas sus líneas de pedido
    //cuando se borre un pedido, se eliminarán todas sus lineas de pedido asociadas
    @OneToMany (mappedBy = "pedido", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<Linea_pedido> linea_pedidos;

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDirecciondeEntrega() {
        return direcciondeEntrega;
    }

    public void setDirecciondeEntrega(String direcciondeEntrega) {
        this.direcciondeEntrega = direcciondeEntrega;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public List<Linea_pedido> getLinea_pedidos() {
        return linea_pedidos;
    }

    public void setLinea_pedidos(List<Linea_pedido> linea_pedidos) {
        this.linea_pedidos = linea_pedidos;
    }

    public Pedido() {
    }

    public Pedido(LocalDate fecha, String estado, String direcciondeEntrega, Cliente cliente) {
        this.fecha = fecha;
        this.estado = estado;
        this.direcciondeEntrega = direcciondeEntrega;
        this.cliente = cliente;
    }

    
}