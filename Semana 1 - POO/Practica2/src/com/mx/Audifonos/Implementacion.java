package com.mx.Audifonos;

import java.util.ArrayList;
import java.util.List;


public class Implementacion implements IMetodos {

	
	List<Audifonos> lista = new ArrayList<Audifonos>();
	
	
	@Override
	public void editar(int indice, Audifonos audifonos) {
		lista.set(indice, audifonos);
		
	}

	@Override
	public void mostrar() {
		System.out.println(lista);
		
	}

	@Override
	public void eliminar(int indice) {
	    if (indice >= 0 && indice < lista.size()) {
	        lista.remove(indice);
	        System.out.println("El audífono fue eliminado.");
	    } else {
	        System.out.println("Error: el índice no existe.");
	    }
	}


	@Override
	public Audifonos buscar(int indice) {
	    if (indice >= 0 && indice < lista.size()) {
	        return lista.get(indice);
	    } else {
	        System.out.println("Error: índice fuera de rango.");
	        return null;
	    }
	}

	@Override
	public void contar() {
		int contardor=lista.size();
		System.out.println("la lista contien"+lista+"audifonos registrados");
		
	}

	@Override
	public void guardar(Audifonos audifonos) {
		   // Validar que no sea null
	    if (audifonos == null) {
	        System.out.println("Error: el audífono no puede ser nulo.");
	        return ;
	    }

	    lista.add(audifonos);
	    System.out.println("Audífono agregado correctamente.");
	}

	public boolean existe(Audifonos a) {
	   if (a== null)return false;
	   
		for (Audifonos item : lista) {
	        if (item !=null && item.getModelo().equalsIgnoreCase(a.getModelo()) &&
	            item.getMarca().equalsIgnoreCase(a.getMarca())) {
	            return true; // duplicado
	        }
	    }
	    return false;
	}


}
