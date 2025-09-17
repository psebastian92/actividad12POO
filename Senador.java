package Actividad12;

public class Senador extends Legislador {

	public Senador(String provinciaQueRepresenta, String nombre, String apellido) {
		super(provinciaQueRepresenta, nombre, apellido);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void getCamaraEnQueTrabaja() {
		System.out.println("El senador: " + getNombre() + " " 
				+  	getApellido() + " trabaja en la camara de "
						+ "senadores");
	}

}
