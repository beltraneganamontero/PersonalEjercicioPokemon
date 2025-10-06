import java.util.List;
import java.util.Random;

public class Pokemon {

	private String nombre;
	private String tipo;
	private int nivel;
	private int salud;
	private List <Ataque> ataques;
	private List <Defensa> defensas;
	
	public Pokemon (String nombre, String tipo, int nivel, int salud, List <Ataque> ataques, List <Defensa> defensas) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.nivel = nivel;
		this.salud = salud;
		this.ataques = ataques;
		this.defensas = defensas;
	}
	
	
	
	public int getNivel() {
		return nivel;
	}



	public void setNivel(int nivel) {
		this.nivel = nivel;
	}



	public int getSalud() {
		return salud;
	}



	public void setSalud(int salud) {
		this.salud = salud;
	}



	public List<Defensa> getDefensas() {
		return defensas;
	}



	public void setDefensas(List<Defensa> defensas) {
		this.defensas = defensas;
	}



	public String getTipo() {
		return tipo;
	}



	public void setTipo(String tipo) {
		this.tipo = tipo;
	}



	public boolean aprenderAtaque (String nombre, String tipo, int potencia) {
		
		Ataque ataque1 = new Ataque (nombre, potencia, tipo);
		
		if (ataques.contains(ataque1)) {
			return false;
		}
		
		ataques.add(ataque1);
		
		return true;		
	}
	
	public Ataque atacar () {
		Random rand = new Random();
		int indice = rand.nextInt(ataques.size());
		
		Ataque ataqueAleatorio = ataques.get(indice);
		
		return ataqueAleatorio;
	}
	
	
	public boolean Defensa (String tipoAtaque) {
	
		for (Defensa d : defensas) {
			if (d.getDefensas().contains(tipoAtaque)) {
				return true;
			}
	
		}
		
		return false;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}
