package AgendaCh67;

import java.util.Scanner;

public class main
{
    public static void main(String[] args)
    {
//        contacto c1 = new contacto("Jafet", "5512345678");
//        contacto c2 = new contacto("jafet", "5587654321");
//
//        System.out.println(c1.equals(c2));
//
//
//        agenda agenda1 = new agenda();
//        agenda agenda2 = new agenda(20);
//
//        System.out.println("Agenda 1 creada.");
//        System.out.println("Agenda 2 creada.");
//
//        agenda agenda = new agenda();
//
//        System.out.println("Capacidad: " + agenda.getCapacidad());
//        System.out.println("Contactos almacenados: "
//                + agenda.getContactos().size());

//        // Crear una agenda con capacidad por defecto
//        agenda agenda = new agenda();
//
//        // Crear algunos contactos
//        contacto c1 = new contacto("Jafet", "5512345678");
//        contacto c2 = new contacto("Juan", "5587654321");
//
//        // Mostrar información de la agenda
//        System.out.println("Capacidad de la agenda: "
//                + agenda.getCapacidad());
//
//        // Mostrar información de los contactos
//        System.out.println("Contacto 1");
//        System.out.println("Nombre: " + c1.getNombre());
//        System.out.println("Teléfono: " + c1.getTelefono());
//
//        System.out.println();
//
//        System.out.println("Contacto 2");
//        System.out.println("Nombre: " + c2.getNombre());
//        System.out.println("Teléfono: " + c2.getTelefono());





//
//
//        agenda agendas = new agenda(2);
//
//        contacto c1 =
//                new contacto("Jafet", "5512345678");
//
//        contacto c2 =
//                new contacto("Juan", "5587654321");
//
//        contacto c3 =
//                new contacto("Jafet", "0000000000");
//
//        agendas.añadirContacto(c1);
//        agendas.añadirContacto(c2);
//        agendas.añadirContacto(c3);

       /////////////////////////////INICIO DE MAIN//////////////////////////////////

        Scanner scanner = new Scanner(System.in);
        agenda agenda = new agenda();

        int opcion;

        do {

            System.out.println("\n===== AGENDA DE CONTACTOS =====");
            System.out.println("1. Añadir contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Listar contactos");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Mostrar espacios libres");
            System.out.println("6. Verificar si la agenda está llena");
            System.out.println("7. Salir");

            System.out.print("Seleccione una opción: ");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Debe ingresar un número.");
                scanner.nextLine();
                opcion = 0;
            }

            switch (opcion) {

                case 1:

                    String nombre;
                    String telefono;

                    do {
                        System.out.print("Ingrese el nombre: ");
                        nombre = scanner.nextLine().trim();

                        if (nombre.isEmpty()) {
                            System.out.println(
                                    "El nombre no puede estar vacío."
                            );
                        }

                    } while (nombre.isEmpty());

                    do {
                        System.out.print("Ingrese el teléfono: ");
                        telefono = scanner.nextLine().trim();

                        if (telefono.isEmpty()) {
                            System.out.println(
                                    "El teléfono no puede estar vacío."
                            );
                        } else if (!telefono.matches("\\d+")) {
                            System.out.println(
                                    "El teléfono solo debe contener números."
                            );
                            telefono = "";
                        }

                    } while (telefono.isEmpty());

                    contacto contacto =
                            new contacto(nombre, telefono);

                    agenda.añadirContacto(contacto);

                    break;
                case 2:
                    System.out.println("Buscar contacto");
                    System.out.print("Ingrese el nombre del contacto: ");
                    String nombreBuscar = scanner.nextLine();

                    agenda.buscarContacto(nombreBuscar);
                    break;

                case 3:
                    System.out.println("Listar contactos");
                    agenda.listarContactos();
                    break;

                case 4:
                    System.out.println("Eliminar contacto");
                    System.out.print("Ingrese el nombre del contacto a eliminar: ");
                    String nombreEliminar = scanner.nextLine();

                    contacto contactoEliminar =
                            new contacto(nombreEliminar, "");

                    agenda.eliminarContacto(contactoEliminar);

                    break;

                case 5:
                    System.out.println("Espacios libres");
                    System.out.println(
                            "Espacios libres: "
                                    + agenda.espaciosLibres()
                    );
                    break;

                case 6:
                    System.out.println("Agenda llena");
                    if (agenda.agendaLlena()) {
                        System.out.println("La agenda está llena.");
                    } else {
                        System.out.println("La agenda aún tiene espacio.");
                    }
                    break;

                case 7:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 7);

    }
}
