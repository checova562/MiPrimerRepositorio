package com.mx.Principal;

import com.mx.entidades.Documental;
import com.mx.entidades.Pelicula;

public class Principal  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Pelicula peli1 = new Pelicula("titiani","romance","dicaprio",90);
		Pelicula peli2 = new Pelicula("mulan", "niños", "diney", 120);
		
		Documental doc1 = new Documental();
		Documental doc2 = new Documental("drogas", "discovery");
		
		peli1.ocupar();
		peli2.liberar();
		doc1.ocupar();
		doc2.liberar();
		
		System.out.println(peli1.toString());
		System.out.println(peli2.toString());
		System.out.println(doc1.toString());
		System.out.println(doc2.toString());

	}

}
