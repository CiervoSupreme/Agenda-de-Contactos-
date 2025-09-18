import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
            Agenda agenda = new Agenda();
            Scanner scanner = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\nAgenda de Contactos");
                System.out.println("1. Añadir un contacto");
                System.out.println("2. Mostrar todos los contactos");
                System.out.println("3. Buscar un contacto");
                System.out.println("4. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine();

                if(opcion == 1) {
                    System.out.print("Introduzca el nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Introduzca el teléfono: ");
                    String telefono = scanner.nextLine();
                    agenda.agregarContacto(nombre, telefono);
                } else if(opcion == 2) {
                    agenda.mostrarContactos();
                } else if(opcion == 3) {
                    System.out.print("Introduzca el nombre a buscar: ");
                    String nombreBusqueda = scanner.nextLine();
                    agenda.buscarContacto(nombreBusqueda);
                } else if(opcion == 4) {
                    System.out.println("Saliendo de la aplicacion...");
                } else {
                    System.out.println("Opción no válida.");
                }
            } while(opcion != 4);

            scanner.close();
        }
    }

