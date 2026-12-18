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

    public static void crearPedido(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            System.out.println("Introduce el email del cliente: "); String email = sc.nextLine();
            Cliente c = em.find(Cliente.class, email);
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
}