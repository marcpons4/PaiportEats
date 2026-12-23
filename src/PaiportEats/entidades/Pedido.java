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

    //la verdad es que según el enunciado, al crear un pedido no se declara en ningún momento su estado lo cuál está mal planteado
    //porque en otros puntos se consulta el estado del pedido y específicamente en el apartado c de Gestión de pedidos
    //se compara entre pedidos entregados y no entregados
    //escribiendo esto me he dado cuenta de que aún sin declarar ningún valor en estado, podría funcionar porque
    //el valor sería null y entonces puedo considerar que si el valor es null el pedido no está entregado 
    //y si tiene otro valor es que sí que está entregado
    //podría haber sido un boolean en vez de String
    @Column (name = "estado", nullable = false, length = 30)
    private String estado;
    
    //la verdad es que la dirección de entrega no se utiliza en ningún momento según el enunciado. cuando debería de ser uno de los atributos
    //más importantes para el funcionamiento de la app.
    //he hecho que por lo menos en el apartado de crearPedido le pida al usuario la dirección de entrega y se guarde.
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