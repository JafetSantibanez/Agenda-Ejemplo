package AgendaCh67;

import java.util.ArrayList;

public class agenda {

//    Almacenará todos los objetos Contacto.
    private ArrayList<contacto> contactos;
//    Representa el número máximo de contactos permitidos.
    private int capacidad;

//    Crea una agenda con capacidad para 10 contactos.
    public agenda() {
        this.capacidad = 10;
        this.contactos = new ArrayList<>();
    }

//    Permite al usuario definir el número máximo de contactos.
    public agenda(int capacidad) {
        this.capacidad = capacidad;
        this.contactos = new ArrayList<>();
    }

//    Permite conocer el límite de contactos de la agenda.
    public int getCapacidad() {
        return capacidad;
    }


//    Permite acceder a la lista de contactos almacenados.
    public ArrayList<contacto> getContactos() {
        return contactos;
    }


//    No es recomendable hacer algo como:
//            agenda.setCapacidad(-100);
//            agenda.setContactos(null);
//    porque podríamos dejar la agenda en un estado inválido.


//    ¿Qué hace contactos.size()?
//    Devuelve la cantidad de contactos almacenados.

//  Detectar si la ageda esta llena
    public boolean agendaLlena() {
        return contactos.size() >= capacidad;
    }
//  Detectar cuanto espacio le queda a la agenda
    public int espaciosLibres() {
        return capacidad - contactos.size();
    }
//    Recorrer la lista de contactos y comparar cada uno con el contacto recibido.
    public boolean existeContacto(contacto contacto) {

//        Recorrer la lista
        for (contacto c : contactos) {
//            Comparar
            if (c.equals(contacto)) {
//                Si encuentra uno:
                return true;
            }
        }
//        Si termina el recorrido
        return false;
    }


//    Agregar un nuevo contacto a la agenda, siempre y cuando:
//
//    La agenda tenga espacio disponible.
//    El contacto no exista previamente.
    public void añadirContacto(contacto contacto) {

        if (agendaLlena()) {
            System.out.println(
                    "No se puede agregar el contacto. La agenda está llena."
            );
            return;
        }

        if (existeContacto(contacto)) {
            System.out.println(
                    "El contacto ya existe."
            );
            return;
        }

        contactos.add(contacto);

        System.out.println(
                "Contacto agregado correctamente."
        );
    }

//    Mostrar todos los contactos almacenados en la agenda.
//    También debemos contemplar el caso en el que la agenda esté vacía.

    public void listarContactos() {

        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.println("\n----- AGENDA -----");

        for (contacto contacto : contactos) {
            System.out.println("Nombre: "
                    + contacto.getNombre());

            System.out.println("Teléfono: "
                    + contacto.getTelefono());

            System.out.println();
        }
    }


//    Buscador de contactos
    public void buscarContacto(String nombre) {

        for (contacto contacto : contactos) {

            if (contacto.getNombre().equalsIgnoreCase(nombre)) {

                System.out.println("Contacto encontrado");
                System.out.println("Nombre: "
                        + contacto.getNombre());

                System.out.println("Teléfono: "
                        + contacto.getTelefono());

                return;
            }
        }

        System.out.println("El contacto no existe.");
    }


//    Delete de contactos
    public void eliminarContacto(contacto contacto) {

        if (!existeContacto(contacto)) {
            System.out.println("El contacto no existe.");
            return;
        }

        contactos.remove(contacto);

        System.out.println("Contacto eliminado correctamente.");
    }
}


