package PaiportEats.funcionalidades;

import java.util.List;
import java.util.Scanner;

import PaiportEats.entidades.Ingrediente;
import PaiportEats.entidades.Plato;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

/**
 * GestionDePlatos
 */
public class GestionDePlatos {

    public static void mostrarIngredientes(EntityManagerFactory emf){
        //este procedimiento coge el id, nombre y esVegetariano de todos los ingredientes y los muestra en pantalla uno por uno.
        //imprime V si es vegetariano
        EntityManager em = emf.createEntityManager();
        String jpql = "SELECT i FROM Ingrediente i";

        try {
            List<Ingrediente> ingredientes = em.createQuery(jpql, Ingrediente.class).getResultList();
            if (ingredientes.isEmpty()) {
                System.out.println("NO HAY INGREDIENTES");
            }else{
                for (Ingrediente i : ingredientes){
                    System.out.println("ID: "+i.getId());
                    System.out.print("NOMBRE: "+i.getNombre());
                    boolean vegetariano = i.isEsVegetariano();
                    if (vegetariano) {
                        System.out.println(" V");
                    }
                    System.out.println();
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        } finally{
            em.close();
        }
        
    }

    public static void anadirIngrediente(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ingrediente i = new Ingrediente("", false);
            System.out.println("Introduce el nombre del nuevo ingrediente: "); String nombre = sc.nextLine();
            i.setNombre(nombre);
            System.out.println("Es vegetariano? (S/N)"); String esVegetariano = sc.nextLine();
            if (esVegetariano.charAt(0) == 'S' || esVegetariano.charAt(0) == 's') {
                i.setEsVegetariano(true);
            }
            em.persist(i);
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

    public static void mostrarPlatos(EntityManagerFactory emf){
        EntityManager em = emf.createEntityManager();
        String jpql = "SELECT p FROM Plato p";
        try {
            List<Plato> platos = em.createQuery(jpql, Plato.class).getResultList();
            if (platos.isEmpty()) {
                System.out.println("NO HAY PLATOS");
            }else{
                for (Plato p : platos){
                    System.out.println("ID: "+p.getId());
                    System.out.println("NOMBRE: "+p.getNombre());
                    System.out.println("PRECIO: "+p.getPrecio());
                    if (!p.isDisponible()) {
                        System.out.println("NO DISPONIBLE");
                    }
                }
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }finally{
            em.close();
        }
    }
}