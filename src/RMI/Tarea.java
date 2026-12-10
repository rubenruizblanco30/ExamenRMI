package RMI;

import java.io.Serializable;

public class Tarea implements Serializable {
	//He creado una clase bean para poder obtener datos como la descripcion
	private String titulo;
	private String descripcion;
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Tarea(String titulo, String descripcion) {
		super();
		this.titulo = titulo;
		this.descripcion = descripcion;
	}
	public Tarea() {
		super();
	}
	@Override
	public String toString() {
		return "Titulo:" + titulo + "| Descripcion:" + descripcion;
	}

}
