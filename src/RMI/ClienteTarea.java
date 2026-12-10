package RMI;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClienteTarea {
	public static void main(String[] args) {
		// Datos para la conexion al servidor
		String host = "localhost";
		int puerto = 4444;
		String nombreServicio = "Tareas";
		try {
			// Localizamos el registro de objectos remoto
			Registry registry = LocateRegistry.getRegistry(host, puerto);
			// Obtenemos el objecto remoto para poder usar sus metodos
			TareaInterface Tarea = (TareaInterface) registry.lookup(nombreServicio);
			// Añadimos tareas mediante metodos como alta de tareas
			System.out.println("---1. Alta de tareas---");

			System.out.println("Nueva Tarea1:" + Tarea.altaTarea("Tarea1", "Hacer una calculadora") );
			System.out.println("Nueva Tarea2:" + Tarea.altaTarea("Tarea2","Ejercicio sobre sockets"));
			// Comprobamos que no se pueden añadir cotacto duplicados
			System.out.println("TareaDuplicada1:" + Tarea.altaTarea("Tarea1", "Hacer una calculadora"));
			// Buscamos un contacto existente(Ana) y otro que no existe(Marta) para ver que
			// sucede
			System.out.println("\n ---2. Listado de tareas---");
			System.out.println("Listado de tareas"+ Tarea.listarTareas());
			
			// Modificamos Tarea2
			System.out.println("\n ---3. Modificacion de Tareas---");
			System.out.println("Modificar Tarea1:" + Tarea.modificarTarea("Tarea1", "Hacer un virtualbox"));
			// Comprobamos que el telefono de luis se ha modificado
			System.out.println("Listado de tareas" + Tarea.listarTareas());
			System.out.println("\n Baja de tareas---");
			// Eliminamos la tarea2
			System.out.println("Baja tarea2:" + Tarea.bajaTarea("Tarea2"));
			// Comprobamos que ese numero ya no existe
			System.out.println("Comprobacion de tarea" + Tarea.listarTareas());

		} catch (Exception e) {
			// TODO: handle exception
			System.err.println("Error en el cliente de RMI");
			e.printStackTrace();
		}
	}
}


