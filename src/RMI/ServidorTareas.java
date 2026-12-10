package RMI;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;

public class ServidorTareas implements TareaInterface {
	private final HashMap<String, Tarea> tareas = new HashMap<>();
	@Override
	//Damos de alta una tarea mdediante tituloiy descripcion
	public boolean altaTarea(String titulo, String descripcion) throws RemoteException {
		if(tareas.containsKey(titulo)) {
			return false;
		}
		tareas.put(titulo, new Tarea(titulo, descripcion));
		return true;
	}

	@Override
	//damos de baja una tarea mediante su titulo
	public boolean bajaTarea(String titulo) throws RemoteException {
		
		return tareas.remove(titulo) != null ;
	}

	@Override
	//Modificamos una tarea y para eso necesitamos el titulo y la descripcion
	public boolean modificarTarea(String titulo, String descripcion) throws RemoteException {
		Tarea tarea = tareas.get(titulo);
		if(tarea == null) {
			return false;
		}
		tarea.setDescripcion(descripcion);
		return true;
	}

	@Override
	//Creamos una lista para poder listar dichas tareas
	public ArrayList<Tarea> listarTareas() throws RemoteException {
		
		return new ArrayList<>(tareas.values());
	}
public static void main(String[] args) {
		Registry reg = null;
		// indicamos el puerto del servidor para conectar con la agenda cliente
		int puerto = 4444;

		try {

			reg = LocateRegistry.createRegistry(puerto);
			System.out.println("Servidor de agenda escuchando en el puerto 4444");

			// instancia del objeto servidor
			ServidorTareas agendaservidor = new ServidorTareas();

			reg.rebind("Tareas", (TareaInterface) UnicastRemoteObject.exportObject(agendaservidor, 0));

		} catch (Exception e) {
			System.out.println("ERROR: No se ha podido inscribir el objeto servidor");
			e.printStackTrace();
		}
	}
}
