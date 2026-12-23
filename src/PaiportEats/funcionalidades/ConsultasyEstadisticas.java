package PaiportEats.funcionalidades;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import PaiportEats.entidades.Cliente;
import PaiportEats.entidades.Linea_pedido;
import PaiportEats.entidades.Pedido;
import PaiportEats.entidades.Plato;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class ConsultasyEstadisticas {

    public static void consultaPedidosCliente(EntityManagerFactory emf, Scanner sc){
        String jpql = "SELECT c FROM Cliente c";
        try(
            EntityManager em = emf.createEntityManager();
        ) {
            List<Cliente> clientes = em.createQuery(jpql, Cliente.class).getResultList();
            if (clientes.isEmpty()) {
                System.out.println("NO HAY CLIENTES");
            }else{
                for (Cliente c : clientes){
                    System.out.println("ID: "+c.getId());
                    System.out.println("NOMBRE: "+c.getNombre());
                }
                System.out.println("Introduce el id del cliente: "); int id = sc.nextInt();
                sc.nextLine();
                Cliente c = em.find(Cliente.class, id);
                if (c == null) {
                    System.out.println("ID incorrecto");
                }else{
                    List<Pedido> pedidosCliente = c.getPedidos();
                    for (Pedido pCliente : pedidosCliente){
                        System.out.println("ID del pedido: "+pCliente.getId());
                        System.out.println("FECHA del pedido: "+pCliente.getFecha());
                    }
                }
            }
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error inesperado");
            e.printStackTrace();
        }
    }

    public static void mostrarPlatoMasVendido(EntityManagerFactory emf){
        String jpql = "SELECT l FROM Linea_pedido l";
        try (
            EntityManager em = emf.createEntityManager();
        ) {
            List<Linea_pedido> lsPs = em.createQuery(jpql, Linea_pedido.class).getResultList();
            HashMap<Plato, Integer> platos = new HashMap<>();
            for (Linea_pedido lPedido : lsPs){
                Plato p = lPedido.getPlato();
                int cantidad = lPedido.getCantidad();
                platos.put(p, platos.getOrDefault(p, 0) + cantidad);
            }
            int maxVentas = 0;
            for (Integer cantidad : platos.values()){
                if (cantidad > maxVentas) {
                    maxVentas = cantidad;
                }
            }
            //mostrar todos los platos que tengan la cantidad máxima
            System.out.println("PLATO/S MÁS VENDIDO/S:");
            for (Map.Entry<Plato, Integer> entrada : platos.entrySet()){
                if (entrada.getValue() == maxVentas){
                    Plato p = entrada.getKey();
                    System.out.println(p.getNombre()+ " - " + entrada.getValue() + " ventas");
                }
            }
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error inesperado");
            e.printStackTrace();
        }
    }
}
