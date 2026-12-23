//100% BY Marc Pons Lacruz 0% IA
//MI GITHUB:
//github.com/marcpons4
//GITHUB DEL PROYECTO:
//github.com/marcpons4/PaiportEats
import java.util.*;

import PaiportEats.funcionalidades.ConsultasyEstadisticas;
import PaiportEats.funcionalidades.GestionClientes;
import PaiportEats.funcionalidades.GestionDePedidos;
import PaiportEats.funcionalidades.GestionDePlatos;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;


public class Main {
    //SIEMPRE PASAR EL SCANNER A LOS MÉTODOS PORQUE O SI NO ME DA ERROR SI CREO NUEVOS Y LOS CIERRO
    //NO CERRAR SCANNER, SOLOR CUANDO ACABE EL PROGRAMA
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        System.out.println("************************************************");
        System.out.println("************ Welcome to PaiportEats ************");
        System.out.println("************************************************");
        System.out.println("************************************************");
        System.out.println(" TU APLICACIÓN DE GESTIÓN DE COMIDA A DOMICILIO");
        System.out.println("************************************************");
        int opcion;
        
        do{
            try(
                EntityManagerFactory emf = Persistence.createEntityManagerFactory("PAIPORTEATS_PU");
            ){
                opcion = mainMenu();
                switch(opcion){
                    case 1:
                        menuPlatos(emf);
                        break;
                    case 2:
                        menuClientes(emf);
                        break;
                    case 3:
                        menuPedidos(emf);
                        break;
                    case 4:
                        menuEstadisticas(emf);
                        break;
                    case 0:
                        System.out.println("¡HASTA PRONTO!");
                        break;
                    default:
                        System.out.println("Lo siento, no te he entendido, introduce una opción válida");
                        break;
                }
            } catch (InputMismatchException e){
                System.out.println("Lo siento, no te he entendido, introduce una opción válida");
                sc.nextLine();
                opcion = -1;
            } catch (PersistenceException px){
                System.out.println("Error de conexión con la base de datos");
                sc.nextLine();
                opcion = -1;
            }
        } while(opcion != 0);;
        sc.close();
    }

    public static int mainMenu(){
        System.out.println("    ************************");
        System.out.println("    **** MENU PRINCIPAL ****");
        System.out.println("    ************************");
        System.out.println("    1. Gestión de platos");
        System.out.println("    2. Gestión de clientes");
        System.out.println("    3. Gestión de pedidos");
        System.out.println("    4. Consultas y estadísticas");
        System.out.println("    0. Salir");
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    /////
    //OPCIÓN 1: MENU PLATOS
    /////
    public static void menuPlatos(EntityManagerFactory emf){
        char accion;
        do{
            System.out.println("\t************************");
            System.out.println("\t**** MENU DE PLATOS ****");
            System.out.println("\t************************");
            System.out.println("\ta. Mostrar ingredientes");
            System.out.println("\tb. Añadir nuevo ingrediente");
            System.out.println("\tc. Mostrar platos");
            System.out.println("\td. Registrar nuevo plato");
            System.out.println("\te. Modificar precio de plato");
            System.out.println("\tf. Cambiar disponibilidad de un plato");
            System.out.println("\tg. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch(accion){
                case 'a':
                    GestionDePlatos.mostrarIngredientes(emf);
                    break;
                case 'b':
                    GestionDePlatos.anadirIngrediente(emf, sc);
                    break;
                case 'c':
                    GestionDePlatos.mostrarPlatos(emf);
                    break;
                case 'd':
                    GestionDePlatos.anadirPlato(emf, sc);
                    break;
                case 'e':
                    GestionDePlatos.modificarPrecio(emf, sc);
                    break;
                case 'f':
                    GestionDePlatos.cambiarDisponibilidadPlato(emf, sc);
                    break;
                case 'g':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'g');
    }

    /////
    //OPCIÓN 2: MENU CLIENTES
    /////
    public static void menuClientes(EntityManagerFactory emf){
        char accion;
        do{
            System.out.println("\t**************************");
            System.out.println("\t**** MENU DE CLIENTES ****");
            System.out.println("\t**************************");
            System.out.println("\ta. Registrar un cliente");
            System.out.println("\tb. Listar todos los clientes");
            System.out.println("\tc. Eliminar cliente");
            System.out.println("\td. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);

            switch(accion){
                case 'a':
                    GestionClientes.registrarCliente(emf, sc);
                    break;
                case 'b':
                    GestionClientes.listarClientes(emf);
                    break;
                case 'c':
                    GestionClientes.eliminarCliente(emf, sc);
                    break;
                case 'd':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'd');
    }

    /////
    //OPCIÓN 3: MENU PEDIDOS
    /////
    public static void menuPedidos(EntityManagerFactory emf){
        char accion;
        do{
            System.out.println("\t*************************");
            System.out.println("\t**** MENU DE PEDIDOS ****");
            System.out.println("\t*************************");
            System.out.println("\ta. Crear un pedido para un cliente");
            System.out.println("\tb. Listar pedidos");
            System.out.println("\tc. Marcar pedido como entregado");
            System.out.println("\td. Ver el contenido de un pedido");
            System.out.println("\te. Cancelar un pedido");
            System.out.println("\tf. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch(accion){
                case 'a':
                    GestionDePedidos.crearPedido(emf, sc);
                    break;
                case 'b':
                    GestionDePedidos.listarPedidos(emf);
                    break;
                case 'c':
                    GestionDePedidos.marcarComoEntregado(emf, sc);
                    break;
                case 'd':
                    GestionDePedidos.verContenidoPedido(emf, sc);
                    break;
                case 'e':
                    GestionDePedidos.cancelarPedido(emf, sc);
                    break;
                case 'f':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'f');
    }

    /////
    //OPCIÓN 4: MENU ESTADISTICAS
    /////
    public static void menuEstadisticas(EntityManagerFactory emf){
        char accion;
        do{
            System.out.println("\t******************************");
            System.out.println("\t**** MENU DE ESTADISTICAS ****");
            System.out.println("\t******************************");
            System.out.println("\ta. Consultar pedidos realizados por un cliente");
            System.out.println("\tb. Mostrar el plato más vendido");
            System.out.println("\tc. Volver");
            String entry = sc.nextLine();
            accion = entry.equals("") ? 'z' : entry.charAt(0);
            switch(accion){
                case 'a':
                    ConsultasyEstadisticas.consultaPedidosCliente(emf, sc);
                    break;
                case 'b':
                    ConsultasyEstadisticas.mostrarPlatoMasVendido(emf);
                    break;
                case 'c':
                    break;
                case 'd':
                    break;
                default:
                    System.out.println("Por favor, selecciona una opción válida");
                    break;
            }
        }while(accion != 'c');
    }
}
