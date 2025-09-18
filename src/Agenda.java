import java.util.ArrayList;

public class Agenda {
    ArrayList<Contacto> contactos = new ArrayList<>();

    public void agregarContacto(String nombre, String telefono) {
        contactos.add(new Contacto(nombre, telefono));
        System.out.println("Contacto agregado exitosamente.");
    }

    public void buscarContacto(String Nombre) {
        boolean encontrado = false;
        for (Contacto c : contactos) {
            if (c.getNombre().equalsIgnoreCase(Nombre)) {
                System.out.println("Contacto encontrado: " + c);
                encontrado = true;
            } else {
                System.out.println("Contacto no encontrado: " + c);
            }
        }
    }

    public void mostrarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos guardados.");
        } else {
            System.out.println("Lista de contactos:");
            for (Contacto c : contactos) {
                System.out.println("- " + c);
            }
        }
    }
}

