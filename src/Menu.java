import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Tareas t = new Tareas();
    Contactos c = new Contactos();

    public void menuContactos(){
        int opc;

        System.out.println("1. Ver Contactos\n2. Ver Contacto por ID\n3.Crear contacto\n4.Eliminar Contacto\n5.Modificar Contacto");
        System.out.println("Ingresa tu opcion:");

        opc = sc.nextInt();
        switch (opc){
            case 1:
                System.out.println("----------VER CONTACTOS------------");
                c.mostrar();
                break;
            case 2:
                int id;
                System.out.println("----------VER CONTACTO------------");
                System.out.println("ID contacto a buscar: ");
                id = sc.nextInt();

                c.mostrarPorID(id);
                break;
            case 3:
                String nombre, apellido, tel, dir;

                sc.nextLine();
                System.out.println("--------INSERTAR CONTACTO------------");
                System.out.println("Ingrese el nombre del contacto: ");
                nombre = sc.nextLine();

                System.out.println("Ingrese el apellido del contacto: ");
                apellido = sc.nextLine();

                System.out.println("Ingrese el telefono del contacto (con codigo de pais): ");
                tel = sc.nextLine();

                System.out.println("Ingrese la direcion del contacto: ");
                dir = sc.nextLine();

                c.insertar(nombre, apellido, tel, dir);
                break;
            case 4:
                int id2;
                System.out.println("--------ELIMINAR CONTACTO------------");
                System.out.println("ID contacto a buscar: ");
                id2 = sc.nextInt();
                c.eliminar(id2);
                break;
            case 5:
                sc.nextLine();
                System.out.println("--------MODIFICAR CONTACTO------------");

                System.out.println("Ingrese el ID a modificar: ");
                id = sc.nextInt();
                sc.nextLine();

                System.out.println("Ingrese el nombre del contacto: ");
                nombre = sc.nextLine();

                System.out.println("Ingrese el apellido del contacto: ");
                apellido = sc.nextLine();

                System.out.println("Ingrese el telefono del contacto (con codigo de pais): ");
                tel = sc.nextLine();

                System.out.println("Ingrese la direcion del contacto: ");
                dir = sc.nextLine();

                c.modificar(id, nombre, apellido, tel, dir);
                break;
        }
    }

    public void menuTareas(){
        int opc;

        System.out.println("1. Ver Tareas\n2. Ver Tarea por ID\n3. Crear Tarea\n4. Eliminar Tarea\n5. Modificar Tarea");
        System.out.print("Ingresa tu opcion: ");
        opc = sc.nextInt();
        sc.nextLine();

        switch (opc){
            case 1:
                System.out.println("----------VER TAREAS------------");
                t.mostrar();
                break;
            case 2:
                System.out.println("----------VER TAREA POR ID------------");
                System.out.print("ID de la tarea a buscar: ");
                int id = sc.nextInt();
                sc.nextLine();
                t.mostrarPorID(id);
                break;
            case 3:
                System.out.println("--------INSERTAR TAREA------------");

                System.out.print("Ingrese el nombre de la tarea: ");
                String nombre = sc.nextLine();

                System.out.print("Ingrese la fecha de entrega (YYYY-MM-DD): ");
                String fecha = sc.nextLine();

                System.out.print("Ingrese el estado de entrega (ej. pendiente, entregado): ");
                String entrega = sc.nextLine();

                System.out.print("Ingrese el ID del contacto asociado: ");
                int idContacto = sc.nextInt();
                sc.nextLine();

                t.insertar(nombre, fecha, entrega, idContacto);
                break;
            case 4:
                System.out.println("--------ELIMINAR TAREA------------");
                System.out.print("ID de la tarea a eliminar: ");
                int idEliminar = sc.nextInt();
                sc.nextLine();
                t.eliminar(idEliminar);
                break;
            case 5:
                System.out.println("--------MODIFICAR TAREA------------");

                System.out.print("Ingrese el ID a modificar: ");
                int id2 = sc.nextInt();
                sc.nextLine();

                System.out.print("Ingrese el nombre de la tarea: ");
                String nombre2 = sc.nextLine();

                System.out.print("Ingrese la fecha de entrega (YYYY-MM-DD): ");
                String fecha2 = sc.nextLine();

                System.out.print("Ingrese el estado de entrega (ej. pendiente, entregado): ");
                String entrega2 = sc.nextLine();

                System.out.print("Ingrese el ID del contacto asociado: ");
                int idContacto2 = sc.nextInt();
                sc.nextLine();

                t.modificar(id2,nombre2, fecha2, entrega2, idContacto2);
                break;
            default:
                System.out.println("Opción inválida");
        }
    }

}
