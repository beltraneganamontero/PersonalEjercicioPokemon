
public class Ataque {

	private String nombre;
	private int potencia;
	private String tipo;
	
	public Ataque (String nombre, int potencia, String tipo) {
		this.nombre = nombre;
		this.potencia = potencia;
		this.tipo = tipo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getPotencia() {
		return potencia;
	}

	public void setPotencia(int potencia) {
		this.potencia = potencia;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public void calcularDaño (Pokemon atacante, Ataque ataque, Pokemon defensor) {
		
		int saludP2 = defensor.getSalud();
		
		if (defensor.Defensa(ataque.getTipo()) == true) {
			int saludPokemon2Nueva = saludP2 - (ataque.getPotencia()/4) - (atacante.getNivel()/5);
			System.out.println(defensor.getNombre() + " sí tenía defensas para el ataque de " + atacante.getNombre() + " que ha sido poco eficaz; por lo que su salud ha pasado de " + saludP2 + " a " + saludPokemon2Nueva);
			saludP2 = saludPokemon2Nueva;
		}
	
		if (defensor.Defensa(ataque.getTipo()) == false) {
			int saludPokemon2Nueva = saludP2 - (ataque.getPotencia()/2) - (atacante.getNivel()/2);
			System.out.println(defensor.getNombre() + " no tenía defensas para el ataque de " + atacante.getNombre() + " que ha sido muy eficaz; por lo que su salud ha pasado de " + saludP2 + " a " + saludPokemon2Nueva);
			saludP2 = saludPokemon2Nueva;
		}
	}
}
