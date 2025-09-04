package com.mx.Herencia;

public class Principal {

	public static void main(String[] args) {
		// intanciar el objeto hijo
		
		Hijo h1 = new Hijo("MArtin","moreles",12,"Moreno", "Mexicana","delgado",1.20,"negro","negro");
		System.out.println("h1");
		
		h1.setEdad(21);
		h1.setAltura(1.92);
		h1.setNombre("julian");
		
		System.out.println("el nuevo registro"+h1);
		h1.trabajar();

	}

}
