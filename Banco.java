
import java.util.LinkedList;
import java.util.Queue;

public class Banco {

    Queue<Cliente> cola = new LinkedList<>();

    public void llegarCliente(Cliente cliente) {
        cola.add(cliente);
        System.out.println("Cliente agregado");
    }

    public void atenderCliente() {
        if (!cola.isEmpty()) {
            Cliente c = cola.poll();
            c.atendido = true;
            System.out.println("Atendiendo a: " + c.nombre);
        } else {
            System.out.println("No hay clientes");
        }
    }

    public void verSiguiente() {
        if (!cola.isEmpty()) {
            Cliente c = cola.peek();
            System.out.println("Siguiente: " + c.nombre);
        } else {
            System.out.println("No hay clientes");
        }
    }

    public void mostrarCola() {
        if (cola.isEmpty()) {
            System.out.println("Cola vacía");
        } else {
            System.out.println("Clientes en espera:");
            for (Cliente c : cola) {
                System.out.println(c.id + " - " + c.nombre + " - " + c.tipoServicio + " - " + c.horaLlegada);
            }
        }
    }
}
