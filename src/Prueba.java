import java.util.ArrayList;
import java.util.List;

public class Prueba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List <Pokemon> pokemonsE1 = new ArrayList <Pokemon> ();
		List <Pokemon> pokemonsE2 = new ArrayList <Pokemon> ();
		
		List <Ataque> ataquesP1 = new ArrayList <Ataque> ();
		List <Ataque> ataquesP2 = new ArrayList <Ataque> ();
		List <Ataque> ataquesP3 = new ArrayList <Ataque> ();
		List <Ataque> ataquesP4 = new ArrayList <Ataque> ();
		
		Ataque a1 = new Ataque ("Puño Trueno", 75, "Eléctrico");
		Ataque a2 = new Ataque ("Demolición", 70, "Lucha");
		Ataque a3 = new Ataque ("Patada Baja", 50, "Lucha");
		Ataque a4 = new Ataque ("Giga Impacto", 100, "Normal");
		
		ataquesP1.add(a1);
		ataquesP1.add(a2);
		ataquesP1.add(a3);
		ataquesP1.add(a4);
		
		Ataque a5 = new Ataque ("Lanzallamas", 90, "Fuego");
		Ataque a6 = new Ataque ("Humareda", 80, "Fuego");
		Ataque a7 = new Ataque ("Doble Filo", 100, "Normal");
		Ataque a8 = new Ataque ("Rodar", 50, "Roca");
		
		ataquesP2.add(a5);
		ataquesP2.add(a6);
		ataquesP2.add(a7);
		ataquesP2.add(a8);
		
		Ataque a9 = new Ataque ("Vendaval", 100, "Volador");
		Ataque a10 = new Ataque ("Pulso Umbrío", 80, "Siniestro");
		Ataque a11 = new Ataque ("Tajo Aéreo", 75, "Volador");
		Ataque a12 = new Ataque ("Paranormal", 50, "Psíquico");
		
		ataquesP3.add(a9);
		ataquesP3.add(a10);
		ataquesP3.add(a11);
		ataquesP3.add(a12);
		
		Ataque a13 = new Ataque ("Hoja Aguda", 90, "Planta");
		Ataque a14 = new Ataque ("Tijera X", 80, "Bicho");
		Ataque a15 = new Ataque ("Golpe Bis", 90, "Dragón");
		Ataque a16 = new Ataque ("Lluevehojas", 120, "Planta");
		
		ataquesP4.add(a13);
		ataquesP4.add(a14);
		ataquesP4.add(a15);
		ataquesP4.add(a16);
		
		
		
		List <Defensa> defensasP1 = new ArrayList <Defensa> ();
		List <Defensa> defensasP2 = new ArrayList <Defensa> ();
		List <Defensa> defensasP3 = new ArrayList <Defensa> ();
		List <Defensa> defensasP4 = new ArrayList <Defensa> ();
		
		List <String> defensasP1Tipos = new ArrayList <String> ();
		defensasP1Tipos.add("Volador");
		defensasP1Tipos.add("Acero");
		defensasP1Tipos.add("Eléctrico");
		
		List <String> defensasP2Tipos = new ArrayList <String> ();
		defensasP2Tipos.add("Acero");
		defensasP2Tipos.add("Bicho");
		defensasP2Tipos.add("Fuego");
		defensasP2Tipos.add("Hada");
		defensasP2Tipos.add("Hielo");
		defensasP2Tipos.add("Planta");
		
		List <String> defensasP3Tipos = new ArrayList <String> ();
		defensasP3Tipos.add("Bicho");
		defensasP3Tipos.add("Lucha");
		defensasP3Tipos.add("Planta");
		
		List <String> defensasP4Tipos = new ArrayList <String> ();
		defensasP4Tipos.add("Agua");
		defensasP4Tipos.add("Eléctrico");
		defensasP4Tipos.add("Planta");
		defensasP4Tipos.add("Tierra");
		
		Defensa primeraDefensaP1 = new Defensa ("Proteger", defensasP1Tipos);
		
		defensasP1.add(primeraDefensaP1);
		
		Defensa primeraDefensaP2 = new Defensa ("Proteger", defensasP2Tipos);
		
		defensasP2.add(primeraDefensaP2);
		
		Defensa primeraDefensaP3 = new Defensa ("Proteger", defensasP3Tipos);
		
		defensasP3.add(primeraDefensaP3);
		
		Defensa primeraDefensaP4 = new Defensa ("Proteger", defensasP4Tipos);
		
		defensasP4.add(primeraDefensaP4);
		
		Pokemon p1 = new Pokemon ("Electivire", "Eléctrico", 50, 300, ataquesP1, defensasP1);
		
		Pokemon p2 = new Pokemon ("Thyplosion", "Fuego", 50, 300, ataquesP2, defensasP2);
		
		Pokemon p3 = new Pokemon ("Tornadus", "Volador", 50, 300, ataquesP3, defensasP3);
		
		Pokemon p4 = new Pokemon ("Sceptile", "Planta", 50, 300, ataquesP4, defensasP4);
		
		pokemonsE1.add(p1);
		pokemonsE1.add(p3);
		
		pokemonsE2.add(p2);
		pokemonsE2.add(p4);
		
		Entrenador e1 = new Entrenador ("Ash", pokemonsE1, 35);
		
		Entrenador e2 = new Entrenador ("Polo", pokemonsE2, 35);
		
		Batalla combate1 = new Batalla (e1, e2);
		
		combate1.Combate();
	}

}
