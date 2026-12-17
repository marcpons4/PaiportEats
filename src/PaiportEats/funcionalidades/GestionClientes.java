package PaiportEats.funcionalidades;

import java.util.List;
import java.util.Scanner;

import PaiportEats.entidades.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

/**
 * GestionClientes
 */
public class GestionClientes {

    public static void registrarCliente(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Cliente c = new Cliente(null, null, null, null);
            System.out.println("Introduce el nombre: "); String nombre = sc.nextLine();
            c.setNombre(nombre);
            System.out.println("Introduce el email: "); String email = sc.nextLine();
            c.setEmail(email);
            System.out.println("Introduce el teléfono: "); String telefono =sc.nextLine();
            c.setTelefono(telefono);
            System.out.println("Introduce la dirección: "); String direccion = sc.nextLine();
            c.setDireccion(direccion);
            em.persist(c);
            tx.commit();
            System.out.println("Operación realizada correctamente");
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            System.out.println("Error inesperado");
        }finally{
            em.close();
        }
    }

    public static void listarClientes(EntityManagerFactory emf){
        String jpql = "SELECT c FROM Cliente c";
        try (
            EntityManager em = emf.createEntityManager();
        ) {
            List<Cliente> clientes = em.createQuery(jpql, Cliente.class).getResultList();
            if (clientes.isEmpty()) {
                System.out.println("NO HAY CLIENTES");
            }else{
                for (Cliente c : clientes){
                    System.out.println("ID: "+c.getId());
                    System.out.println("NOMBRE: "+c.getNombre());
                    System.out.println("TELÉFONO: "+c.getTelefono());
                }
            }
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            System.out.println("Error inesperado");
        }
    }

    public static void eliminarCliente(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            System.out.println("Introduce el id del cliente a eliminar: "); int id = sc.nextInt();
            sc.nextLine();
            Cliente c = em.find(Cliente.class, id);
            if (c == null) {
                System.out.println("El id introducido no existe");
            }else{
                em.remove(c);
                tx.commit();
                System.out.println("Operación realizada correctamente");
            }
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            System.out.println("Error inesperado");
        }finally{
            em.close();
        }
    }
}