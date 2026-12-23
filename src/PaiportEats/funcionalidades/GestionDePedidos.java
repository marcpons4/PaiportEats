package PaiportEats.funcionalidades;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import PaiportEats.entidades.Cliente;
import PaiportEats.entidades.Linea_pedido;
import PaiportEats.entidades.Pedido;
import PaiportEats.entidades.Plato;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

/**
 * GestionDePedidos
 */
public class GestionDePedidos {

    //en esta función necesito buscar al cliente por su email
    //no puedo utilizar em.find porque solo busca claves primarias y el email no es la clave primaria
    //voy a crear una función con una consulta JPQL que devuelva el cliente por su email
    public static void crearPedido(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Pedido pedido = new Pedido();
            System.out.println("Introduce el email del cliente: "); String email = sc.nextLine();
            Cliente c = obtenerClienteporEmail(emf, email);
            if (c == null) {
                System.out.println("El email no existe");
            }else{
                pedido.setCliente(c);
                //aunque el enunciado no lo pida, he considerado importante que el usuario tenga que introducir una dirección de entrega
                //como así tiene la entidad el atributo direcciondeEntrega, que además no es nullable, por lo que es obligatorio
                System.out.println("Introduce la dirección de entrega"); String direcciondeEntrega = sc.nextLine();
                pedido.setDirecciondeEntrega(direcciondeEntrega);
                GestionDePlatos.mostrarPlatos(emf);
                System.out.println("Añade los platos al pedido");
                System.out.println("Formato: Introduce (ID-cantidad, ID-cantidad, ...)" ); String platosPedido = sc.nextLine().trim();
                String[] arrayPlatos = platosPedido.split(",");
                try {
                    List<Linea_pedido> listaLinea_pedidos = new ArrayList<>();
                    //por cada plato valor introducido, separo el id de la cantidad, los parseo a Integer, busco cada plato
                    //y creo un Linea_pedido con la cantidad y los valores del plato
                    for (int i=0; i<arrayPlatos.length; i++){
                        //cojo el id, desde 0 al -
                        String idString = arrayPlatos[i].substring(0, arrayPlatos[i].indexOf("-"));
                        //parseo
                        int idPlato = Integer.parseInt(idString);
                        //cojo la cantidad, desde el - hasta el final
                        String cantidadString = arrayPlatos[i].substring(arrayPlatos[i].indexOf("-"));
                        //parseo
                        int cantidadDePlato = Integer.parseInt(cantidadString);
                        //busco cada plato por su id
                        Plato p = em.find(Plato.class, idPlato);
                        if (p == null) {
                            System.out.println("Formato Erróneo");
                        }else{
                            //creo la Linea_pedido, pasándole la cantidad y el precio
                            Linea_pedido lPedido = new Linea_pedido(cantidadDePlato, p.getPrecio());
                            //aquí hago set de su plato y su pedido
                            lPedido.setPlato(p);
                            lPedido.setPedido(pedido);
                            listaLinea_pedidos.add(lPedido);
                        }
                    }
                    //hago set de la lista de líneas de pedido al pedido
                    pedido.setLinea_pedidos(listaLinea_pedidos);


                } catch (Exception e) {
                    // TODO: handle exception
                    System.out.println("Formato erróneo");
                }

            }
            //persisto el pedido
            em.persist(pedido);
            tx.commit();
            System.out.println("Operación realizada correctamente");
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error inesperado");
            e.printStackTrace();
        }finally{
            em.close();
        }
    }

    public static Cliente obtenerClienteporEmail(EntityManagerFactory emf, String email){
        String jpql = "SELECT c FROM Cliente c WHERE c.email = :email";
        try (
            EntityManager em = emf.createEntityManager();
        )
        {
            Cliente c = em.createQuery(jpql, Cliente.class).setParameter("email", email).getSingleResult();
            return c;
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            return null;
        }
    }

    public static void listarPedidos(EntityManagerFactory emf){
        try (
            EntityManager em = emf.createEntityManager()
        ) {
            List<Pedido> pedidos = getTodosPedidos(emf);
            //devuelve null si no encuentra ningún Pedido
            if (pedidos == null) {
                System.out.println("No hay pedidos");
            }else{
                for (Pedido p : pedidos){
                    System.out.println("ID PEDIDO: "+p.getId());
                    System.out.println("ESTADO: "+p.getEstado());
                    System.out.println("NOMBRE DEL CLIENTE: "+p.getCliente().getNombre());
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

    public static void marcarComoEntregado(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            List<Pedido> pedidos = getTodosPedidos(emf);
            if (pedidos == null) {
                System.out.println("No hay pedidos");
            }else{
                //para que si no hay pedidos por entregar, que lo muestre por pantalla y que
                //si hay pedidos por entregar, entonces pregunte por el id del pedido que quiere marcar como entregado
                boolean hayPedidosinEntregar = false;
                for (Pedido p : pedidos){
                    //si el pedido no está entregado
                    if (p.getEstado().equals("NO ENTREGADO")) {
                        System.out.println("ID: "+p.getId());
                        System.out.println("ESTADO DEL PEDIDO: "+p.getEstado());
                        hayPedidosinEntregar = true;
                    }
                }
                //validación
                if (hayPedidosinEntregar) {
                    System.out.println("Introduce el id del pedido a marcar como entregado: "); int id = sc.nextInt();
                    sc.nextLine();
                    Pedido p = em.find(Pedido.class, id);
                    if (p == null) {
                        System.out.println("ID incorrecto");
                    }else{
                        p.setEstado("ENTREGADO");
                        tx.commit();
                        System.out.println("Operación realizada correctamente");
                    }
                }else{
                    System.out.println("No hay pedidos sin entregar");
                }
            }

            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            if (tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error inesperado");
            e.printStackTrace();
        } finally{
            em.close();
        }
    }

    public static void verContenidoPedido(EntityManagerFactory emf, Scanner sc){
        try (
            EntityManager em = emf.createEntityManager();
        ){
            List<Pedido> pedidos = getTodosPedidos(emf);
            if (pedidos == null) {
                System.out.println("No hay pedidos");
            }else{
                for (Pedido p : pedidos){
                    System.out.println("ID: "+p.getId());
                    System.out.println("NOMBRE DEL CLIENTE: "+p.getCliente().getNombre());
                    System.out.println("FECHA: "+p.getFecha());
                }
                System.out.println("Introduce el ID de un pedido: "); int id = sc.nextInt();
                sc.nextLine();
                Pedido p = em.find(Pedido.class, id);
                if (p == null) {
                    System.out.println("ID incorrecto");
                }else{
                    List<Linea_pedido> linea_pedidos = p.getLinea_pedidos();
                    for (Linea_pedido lp : linea_pedidos){
                        System.out.println("NOMBRE DEL PLATO: "+lp.getPlato().getNombre());
                        System.out.println("CANTIDAD: "+lp.getCantidad());
                        System.out.println("PRECIO: "+lp.getPrecioUnitario());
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

    public static void cancelarPedido(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            List<Pedido> pedidos = getTodosPedidos(emf);
            if (pedidos == null) {
                System.out.println("No hay pedidos");
            }else{
                //para que si no hay pedidos por entregar, que lo muestre por pantalla y que
                //si hay pedidos por entregar, entonces pregunte por el id del pedido que quiere cancelar
                boolean hayPedidosinEntregar = false;
                for (Pedido p : pedidos){
                    //si el pedido no está entregado
                    if (p.getEstado().equals("NO ENTREGADO")) {
                        System.out.println("ID: "+p.getId());
                        System.out.println("ESTADO DEL PEDIDO: "+p.getEstado());
                        hayPedidosinEntregar = true;
                    }
                }
                //validación
                if (hayPedidosinEntregar) {
                    System.out.println("Introduce el id del pedido a cancelar: "); int id = sc.nextInt();
                    sc.nextLine();
                    Pedido p = em.find(Pedido.class, id);
                    if (p == null) {
                        System.out.println("ID incorrecto");
                    }else{
                        em.remove(p);
                        tx.commit();
                        System.out.println("Operación realizada correctamente");
                    }
                }else{
                    System.out.println("No hay pedidos sin entregar");
                }
            }

            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally{
            em.close();
        }
    }


    //función que devuelve todos los pedidos o null si no hay ninguno
    public static List<Pedido> getTodosPedidos(EntityManagerFactory emf){
        String jpql = "SELECT p FROM Pedido p";
        try (
            EntityManager em = emf.createEntityManager()
        ) {
            List<Pedido> pedidos = em.createQuery(jpql, Pedido.class).getResultList();
            //devuelve null si no encuentra ningún Pedido
            return pedidos;
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}