package Actividad12;

public class Diputado extends Legislador {

	public Diputado(String provinciaQueRepresenta, String nombre, String apellido) {
		super(provinciaQueRepresenta, nombre, apellido);
		}

	@Override
	public void getCamaraEnQueTrabaja() {
		System.out.println("El diputado: " + getNombre() + " " 
	+  	getApellido() + " trabaja en la camara de diputados");
	}

}
