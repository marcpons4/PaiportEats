package PaiportEats.funcionalidades;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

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
        String jpql = "SELECT i FROM Ingrediente i";

        try (
            EntityManager em = emf.createEntityManager();
        ){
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
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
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
            //uso esto para que el programa espere un poco de tiempo antes de seguir y así se puedan ver los resultados
            Thread.sleep(1500);
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }finally{
            em.close();
        }
    }
    public static void anadirPlato(EntityManagerFactory emf, Scanner sc){
        //he asumido que a los Platos hay que añadirle los ingredientes como objetos, no solo la lista de ids
        //también he considerado que se pueden repetir ingredientes, por ejemplo:
        //un plato puede tener doble de queso

        //crear variables necesarias
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            //Plato vacío
            Plato p = new Plato(null, null, null, false);
            //le pido los valores al usuario (siempre nextLine() para evitar errores)
            System.out.println("Introduce el nombre del plato: "); String nombre = sc.nextLine();
            p.setNombre(nombre);
            System.out.println("Introduce el precio: "); BigDecimal precio = sc.nextBigDecimal();
            sc.nextLine();
            p.setPrecio(precio);
            System.out.println("Introduce la descripción: "); String descripcion = sc.nextLine();
            //si la descripción no está vacía, la añado, si no, se quedda en null
            if (!descripcion.isEmpty()) {
                p.setDescripcion(descripcion);
            }
            System.out.println("Está disponible para la venta? (S/N)"); String disponible = sc.nextLine();
            //si no escribe ni s ni S, disponible se queda en false
            if (disponible.charAt(0) == 's' || disponible.charAt(0) == 'S') {
                p.setDisponible(true);
            }
            //llamo a mi metodo para mostrar los ingredientes
            mostrarIngredientes(emf);
            System.out.println("INGREDIENTES:");
            System.out.println("Introduce el id de cada ingrediente separados por una coma.");
            System.out.println("Ejemplo de formato: 1, 3, 7, 12");
            String ingredientes = sc.nextLine().trim();
            //creo un array que separa los valores por cada coma que haya
            String[] ingredientesArray = ingredientes.split(",");
            //nuevo array para convertir de String a Integer
            ArrayList<Integer> ids = new ArrayList<>();
            for (int i = 0; i<ingredientesArray.length; i++){
                //quito los espacios que hayan entre valores
                ingredientesArray[i] = ingredientesArray[i].trim();
                try {
                    //parseo cada valor a Integer
                    int numero = Integer.parseInt(ingredientesArray[i]);
                    ids.add(numero);
                } catch (Exception e) {
                    // TODO: handle exception
                    System.out.println("Error de formato. ID mal introducido");
                }
            }
            //versión moderna
            //por qué decidí cambiar de la versión antigua a esta?:
            //porque me di cuenta de que existía la función em.find con la que puedo buscar los ingredientes pasándole la clave primaria
            //en este caso el id. 
            //esta versión moderna es más óptima ya que no tengo que coger todos los ingredientes y compararlos uno por uno para quedarme con los iguales

            Set<Ingrediente> setIngredientesDefinitivo = new HashSet<>();
            for (int i = 0; i<ids.size(); i++){
                //uso el find que devuelve el ingrediente que tenga la misma clave primaria
                Ingrediente ingrediente = em.find(Ingrediente.class, ids.get(i));
                if (ingrediente != null) {
                    setIngredientesDefinitivo.add(ingrediente);
                }
            }
            p.setIngredientes(setIngredientesDefinitivo);
            
            /*ESTA ES LA VERSIÓN ANTIGUA
            //nuevo set que me da todos los ingredientes. llamo a la función que he creado para mayor comodidad.
            //me di cuenta de que no tenía ningún método getIngredienteById, así que tuve que crearlo. esto es algo que SpringBoot automatizaría
            Set<Ingrediente> hashIngredientes = getIngredientes(emf);
            Set<Ingrediente> setIngredientesDefinitivo = new HashSet<>();
            for (Ingrediente i : hashIngredientes){
                int idIngredientes = i.getId();
                for (Integer id : ids){
                    //por cada Ingrediente, si el id es el mismo que cada Integer, se añade el objeto Ingrediente a la lista definitiva.
                    if (idIngredientes == id) {
                        setIngredientesDefinitivo.add(i);
                    }
                }
            }
            //se establece la lista en la entidad plato
            p.setIngredientes(setIngredientesDefinitivo);
            //en resumen: el usuario introduce los ids -> valido -> cojo todos los ingredientes de la base de datos 
            //-> los comparo para solo quedarme con los Ingredientes que tengan los ids que ha introducido el usuario
            //-> establezco la lista de Ingredientes que tiene el plato
            */
            em.persist(p);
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

    //función getIngredientes que devuelve el set con todos los ingredientes
    public static Set<Ingrediente> getIngredientes(EntityManagerFactory emf){
        
        //SELECT de todos los ingredientes
        String jpql = "SELECT i FROM Ingrediente i";
        try (
            EntityManager em = emf.createEntityManager();
        ){
            List<Ingrediente> ingredientes = em.createQuery(jpql, Ingrediente.class).getResultList();
            Set<Ingrediente> hashIngredientes = new HashSet<>();
            //por cada ingrediente, se añade en el set
            for (Ingrediente i : ingredientes){
                hashIngredientes.add(i);
            }
            return hashIngredientes;
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            return null;
        }
    }

    public static void modificarPrecio(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            //pido el id
            System.out.println("Introduce el id del plato a modificar su precio: "); int id = sc.nextInt();
            sc.nextLine();
            //busco el plato con el id
            Plato p = em.find(Plato.class, id);
            //find devuelve null si el id no existe
            if (p == null) {
                System.out.println("El id introducido no existe");
            }else{
                System.out.println("Introduce el precio nuevo: "); BigDecimal precioNuevo = sc.nextBigDecimal();
                sc.nextLine();
                p.setPrecio(precioNuevo);
            }
            tx.commit();
            System.out.println("Operación realizada correctamente");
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

    public static void cambiarDisponibilidadPlato(EntityManagerFactory emf, Scanner sc){
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            System.out.println("Introduce el id del plato: "); int id = sc.nextInt();
            sc.nextLine();
            Plato p = em.find(Plato.class, id);
            if (p == null) {
                System.out.println("El id introducido no existe");
            }else{
                if (p.isDisponible()) {
                    System.out.println("¿Quieres desactivar el plato? (S/N)"); String decision = sc.nextLine();
                    if (decision.charAt(0) == 'S' || decision.charAt(0) == 's') {
                        p.setDisponible(false);
                    }
                }else{
                    System.out.println("¿Quieres activar el plato? (S/N)"); String decision = sc.nextLine();
                    if (decision.charAt(0) == 'S' || decision.charAt(0) == 's') {
                        p.setDisponible(true);
                    }
                }
                System.out.println("Operación realizada correctamente");
            }
            //
            //
            //
            tx.commit();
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