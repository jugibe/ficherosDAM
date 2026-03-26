package ej5;

public class Alumnos {

	private String nombre;
	private int edad;
	private String grupo;
	
	public Alumnos(String nombre, int edad, String grupo) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.grupo = grupo;
	}

	public String getNombre() {
		return nombre;
	}

	public int getEdad() {
		return edad;
	}

	public String getGrupo() {
		return grupo;
	}

	@Override
	public String toString() {
		return "Alumnos [nombre=" + nombre + ", edad=" + edad + ", grupo=" + grupo + "]";
	}
	
	
}
