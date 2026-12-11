package PaiportEats.funcionalidades;

import java.util.List;

import PaiportEats.entidades.Ingrediente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

/**
 * GestionDePlatos
 */
public class GestionDePlatos {

    public static void mostrarIngredientes(EntityManagerFactory emf){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        String jpql = "SELECT i.nombre FROM Ingrediente i;";

        try {
            tx.begin();
            List<Ingrediente> ingredientes = em.createQuery(jpql, Ingrediente.class).getResultList();
            for (Ingrediente i : ingredientes){
                System.out.println(i);
            }
            tx.commit();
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
}