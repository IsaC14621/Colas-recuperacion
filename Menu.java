
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();
        int opcion;

        do {
            System.out.println("\n--- MENÚ COLAS ---");
            System.out.println("1. Llegar cliente");
            System.out.println("2. Atender cliente");
            System.out.println("3. Ver siguiente cliente");
            System.out.println("4. Ver cola");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Tipo de servicio: ");
                    String servicio = sc.nextLine();

                    System.out.print("Hora llegada: ");
                    String hora = sc.nextLine();

                    banco.llegarCliente(new Cliente(id, nombre, servicio, hora));
                    break;

                case 2:
                    banco.atenderCliente();
                    break;

                case 3:
                    banco.verSiguiente();
                    break;

                case 4:
                    banco.mostrarCola();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        sc.close();
    }
}
