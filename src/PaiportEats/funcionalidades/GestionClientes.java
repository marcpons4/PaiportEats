package PaiportEats.funcionalidades;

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
}