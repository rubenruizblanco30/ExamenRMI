package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

public interface TareaInterface extends Remote{
	//Auqi tenemos toda la interfaz para luego poder dar de alta, baja , modifcar y lisar las tareas
	boolean altaTarea(String titulo, String descripcion) throws RemoteException;
	
	boolean bajaTarea(String titulo) throws RemoteException;
	
	boolean modificarTarea(String titulo, String descripcion) throws RemoteException;
	
	ArrayList<Tarea> listarTareas() throws RemoteException;

}
