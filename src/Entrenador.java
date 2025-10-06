import java.util.List;
import java.util.Random;

public class Entrenador {

	private String nombre;
	private List <Pokemon> pokemons;
	private int nivel;
	
	public Entrenador (String nombre, List <Pokemon> pokemons, int nivel) {
		this.nombre = nombre;
		this.pokemons = pokemons;
		this.nivel = 1;
	}
	
	public Pokemon elegirPokemon (String tipo) {
		for (Pokemon p : pokemons) {
			if (p.getTipo() == tipo) {
				return p;
			}
		}
	Random rand = new Random();
	int indice = rand.nextInt(pokemons.size());
	
	Pokemon pokemonAleatorio = pokemons.get(indice);
	
	return pokemonAleatorio;
	}
	
	public Pokemon elegirPokemonAleatorio () throws Exception {
		if (pokemons == null || pokemons.isEmpty()) {
			throw new Exception ("No hay Pokemons disponibles");
		}
		
		Random rand = new Random();
		int indice = rand.nextInt(pokemons.size());
		
		Pokemon pokemonAleatorio = pokemons.get(indice);
		
		return pokemonAleatorio;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Pokemon> getPokemons() {
		return pokemons;
	}

	public void setPokemons(List<Pokemon> pokemons) {
		this.pokemons = pokemons;
	}
	
	
}
