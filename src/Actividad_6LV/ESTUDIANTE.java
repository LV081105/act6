package Actividad_6LV; 

public class ESTUDIANTE extends PERSONA { 
	private int legajo;
	private int anioIngreso;
	private String carrera;
	private int materiasAprobadas;
	
	public ESTUDIANTE(String nombreCompleto, String correoElectronico, int numeroTelefono, String domicilio,
	                  int legajo, int anioIngreso, String carrera, int materiasAprobadas) {
		super(nombreCompleto, correoElectronico, numeroTelefono, domicilio);
		this.legajo = legajo;
		this.anioIngreso = anioIngreso;
		this.carrera = carrera;
		this.materiasAprobadas = materiasAprobadas;
	}

	public int getLegajo() {
		return legajo;
	}

	public int getAnioIngreso() {
		return anioIngreso;
	}

	public String getCarrera() {
		return carrera;
	}

	public int getMateriasAprobadas() {
		return materiasAprobadas;
	}
	
	public void mostrarDatos () {
		System.out.println("nombre: " + getNombreCompleto());
		System.out.println("email: " + getCorreoElectronico());
		System.out.println("telefono: " + getNumeroTelefono());
		System.out.println("direccion: " + getDomicilio());
		System.out.println("legajo: " + getLegajo());
		System.out.println("fecha de ingreso: " + getAnioIngreso());
		System.out.println("carrera: " + getCarrera());
		System.out.println("materias aprobadas: " + getMateriasAprobadas());
	}
}