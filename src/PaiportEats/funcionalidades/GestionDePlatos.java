package PaiportEats.funcionalidades;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

/**
 * GestionDePlatos
 */
public class GestionDePlatos {

    public static void mostrarIngredientes(){
        String sql = "SELECT nombre FROM ingredientes;";
    }
}