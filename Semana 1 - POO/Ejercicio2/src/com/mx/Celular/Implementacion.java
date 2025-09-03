package com.mx.Celular;

import java.util.ArrayList;
import java.util.List;

public class Implementacion  implements IMetodos{

	//definimos una estructura de datos para poder definir el comportamiento de los datos 
	List<Celular> lista = new ArrayList<Celular>();
	
	@Override
	public void guardar(Celular celular) {
		lista.add(celular);
		
	}

	@Override
	public void editar(int indice, Celular celular) {
		lista.set(indice, celular);
		
	}

	@Override
	public void mostrar() {
		System.out.println(lista);
		
	}

	@Override
	public void eliminar(int indice) {
		lista.remove(indice);
		
	}

	@Override
	public Celular buscar(int indice) {
		
		return lista.get(indice);
	}
	//metodo personalizado
	public void contar() {
		int contador =lista.size();
		System.out.println("La lista contiern"+ contador+"celulares registrados");
		
	}

}
