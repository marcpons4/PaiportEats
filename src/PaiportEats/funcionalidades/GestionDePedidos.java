package PaiportEats.funcionalidades;

import java.util.Scanner;

import PaiportEats.entidades.Cliente;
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
            System.out.println("Introduce el email del cliente: "); String email = sc.nextLine();
            Cliente c = obtenerClienteporEmail(emf, email);
            if (c == null) {
                System.out.println("El email no existe");
            }else{
                GestionDePlatos.mostrarPlatos(emf);
                System.out.println("Añade los platos al pedido");
                System.out.println("Formato: Introduce (ID, cantidad)" );
                
            }
            

            tx.commit();
        } catch (Exception e) {
            // TODO: handle exception
            if (tx.isActive()) {
                tx.rollback();
            }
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
}