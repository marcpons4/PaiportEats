package PaiportEats.funcionalidades;

import java.util.List;

import PaiportEats.entidades.Ingrediente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

/**
 * GestionDePlatos
 */
public class GestionDePlatos {

    public static void mostrarIngredientes(EntityManagerFactory emf){
        //este procedimiento coge el id, nombre y esVegetariano de todos los ingredientes y los muestra en pantalla uno por uno.
        //imprime V si es vegetariano
        EntityManager em = emf.createEntityManager();
        String jpql = "SELECT i FROM Ingrediente i;";

        try {
            List<Ingrediente> ingredientes = em.createQuery(jpql, Ingrediente.class).getResultList();
            for (Ingrediente i : ingredientes){
                System.out.println("ID: "+i.getId());
                System.out.println("NOMBRE: "+i.getNombre());
                boolean vegetariano = i.isEsVegetariano();
                if (vegetariano) {
                    System.out.print("V");
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        } finally{
            em.close();
        }
        
    }
}