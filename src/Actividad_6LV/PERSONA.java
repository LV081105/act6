package Actividad_6LV; 

public class PERSONA { 
	private String nombreCompleto;
	private String correoElectronico;
	private int numeroTelefono;
	private String domicilio;

	public PERSONA(String nombreCompleto, String correoElectronico, int numeroTelefono, String domicilio) {
		this.nombreCompleto = nombreCompleto;
		this.correoElectronico = correoElectronico;
		this.numeroTelefono = numeroTelefono;
		this.domicilio = domicilio;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public String getCorreoElectronico() {
		return correoElectronico;
	}

	public int getNumeroTelefono() {
		return numeroTelefono;
	}

	public String getDomicilio() {
		return domicilio;
	}
}