import java.util.List;

public class Defensa {

	private String nombre;
	private List <String> defensas;
	
	public Defensa (String nombre, List <String> defensas) {
		this.nombre = nombre;
		this.defensas = defensas;;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<String> getDefensas() {
		return defensas;
	}

	public void setDefensas(List<String> defensas) {
		this.defensas = defensas;
	}
	
	
}
