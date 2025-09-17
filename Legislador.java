package Actividad12;

public abstract class Legislador extends Persona{

	private String provinciaQueRepresenta;
	private String nombre;
	private String apellido;
	
	
	public Legislador(String provinciaQueRepresenta, String nombre, String apellido) {
		this.provinciaQueRepresenta = provinciaQueRepresenta;
		this.nombre = nombre;
		this.apellido = apellido;
	}

	

	public String getProvinciaQueRepresenta() {
		return provinciaQueRepresenta;
	}



	public void setProvinciaQueRepresenta(String provinciaQueRepresenta) {
		this.provinciaQueRepresenta = provinciaQueRepresenta;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public String getApellido() {
		return apellido;
	}



	public void setApellido(String apellido) {
		this.apellido = apellido;
	}



	public abstract void getCamaraEnQueTrabaja();
	
}
