import java.util.Scanner;

public class Batalla {

	private Entrenador entrenador1;
	private Entrenador entrenador2;
	
	public Batalla(Entrenador entrenador1, Entrenador entrenador2) {
		this.entrenador1 = entrenador1;
		this.entrenador2 = entrenador2;
	}
	
	public void Combate () {
		try {
		
		Scanner sc = new Scanner(System.in);
			
		Pokemon p1 = entrenador1.elegirPokemonAleatorio();
		System.out.println(entrenador1.getNombre() + " ha elegido a: " + p1.getNombre());
		sc.nextLine();
		
		Pokemon p2 = entrenador2.elegirPokemonAleatorio();
		System.out.println(entrenador2.getNombre() + " ha elegido a: " + p2.getNombre());
		sc.nextLine();
		
		System.out.println("El combate va a comenzar. Cuando uno de los 2 Pokemon esté fuera de combate, el combate finalizará");
		sc.nextLine();
		
		int saludP1 = p1.getSalud();
		int saludP2 = p2.getSalud();
	
		
		while (saludP1 > 0 && saludP2 > 0) {
		
			Ataque ataquePokemon1 = p1.atacar();
			System.out.println(p1.getNombre() + " ha usado: " + ataquePokemon1.getNombre());
			sc.nextLine();
			
			
			if (p2.Defensa(ataquePokemon1.getTipo()) == true) {
				int nuevaSaludP2 = saludP2 - (ataquePokemon1.getPotencia()/4) - (p1.getNivel()/5);
				System.out.println(p2.getNombre() + " sí tenía defensas para el ataque de " + p1.getNombre() + " que ha sido poco eficaz; por lo que su salud ha pasado a ser " + nuevaSaludP2);
				saludP2 = nuevaSaludP2;
				if (saludP2 <= 0) {
					System.out.println (p2.getNombre() + " ha sido derrotado!");
					break;
				}
			}
		
			if (p2.Defensa(ataquePokemon1.getTipo()) == false) {
				int nuevaSaludP2 = saludP2 - (ataquePokemon1.getPotencia()/2) - (p1.getNivel()/2);
				System.out.println(p2.getNombre() + " no tenía defensas para el ataque de " + p1.getNombre() + " que ha sido muy eficaz; por lo que su salud ha pasado a ser " + nuevaSaludP2);
				saludP2 = nuevaSaludP2;
				if (saludP2 <= 0) {
					System.out.println (p2.getNombre() + " ha sido derrotado!");
					break;
				}
			}
			
			Ataque ataquePokemon2 = p2.atacar();
			System.out.println(p2.getNombre() + " ha usado: " + ataquePokemon2.getNombre());
			sc.nextLine();
			
			if (p1.Defensa(ataquePokemon2.getTipo()) == true) {
				int nuevaSaludP1 = saludP1 - (ataquePokemon2.getPotencia()/4) - (p2.getNivel()/5);
				System.out.println(p1.getNombre() + " sí tenía defensas para el ataque de " + p2.getNombre() + " que ha sido poco eficaz; por lo que su salud ha pasado a ser " + nuevaSaludP1);
				saludP1 = nuevaSaludP1;
				if (saludP1 <= 0) {
					System.out.println (p2.getNombre() + " ha sido derrotado!");
					break;
				}
			}
		
			if (p1.Defensa(ataquePokemon2.getTipo()) == false) {
				int nuevaSaludP1 = saludP1 - (ataquePokemon2.getPotencia()/2) - (p2.getNivel()/2);
				System.out.println(p1.getNombre() + " no tenía defensas para el ataque de " + p2.getNombre() + " que ha sido poco eficaz; por lo que su salud ha pasado a ser " + nuevaSaludP1);
				saludP1 = nuevaSaludP1;
				if (saludP1 <= 0) {
					System.out.println (p2.getNombre() + " ha sido derrotado!");
					break;
				}
			}
					
		}
		
		if (saludP1 <= 0) {
			System.out.println("El combate ha acabado. El ganador es: " + p2.getNombre());
			sc.nextLine();
		}
		
		if (saludP2 <= 0) {
			System.out.println("El combate ha acabado. El ganador es: " + p1.getNombre());
			sc.nextLine();
		}
		
		sc.close();
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	
}
