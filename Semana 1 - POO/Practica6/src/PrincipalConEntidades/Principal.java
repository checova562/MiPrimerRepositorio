package PrincipalConEntidades;

import Principal.Gatos;
import Principal.Perro;

public class Principal {

	public static void main(String[] args) {
		
		Perro perro = new Perro("sharpei", "kenji", 2, "dermatitis", "corto", "cola larga", "cortadas",500);
		System.out.println(perro);
		perro.getMalestar();
		perro.coansulta(perro.getMalestar(),perro.getConsulta());
		
		
		
		System.out.println("gato");
		Gatos gato = new Gatos("persa", "felix", 3, "los dientes", "corto", "hembra",500);
		System.out.println(gato);
		gato.getMalestar();
		gato.coansulta(gato.getMalestar(), gato.getConsulta());;
		

	}

}
