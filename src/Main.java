import java.util.Scanner;
public class Main {

    static Menu m = new Menu();
    public static void main(String[] args) {
        int opc;
        Scanner sc = new Scanner(System.in);

        //Menu principal
        do {
            System.out.println("------------------------------------");
            System.out.println("1. Contactos\n2. Tareas\n3. Salir\nQue deseas hacer?");
            opc = sc.nextInt();

            switch(opc){
                case 1:
                    m.menuContactos();
                    break;
                case 2:
                    m.menuTareas();
                    break;
                case 3:
                    System.out.println("Gracias por usar");
                    break;
            }
        }while(opc != 3);
        sc.close();
    }
}