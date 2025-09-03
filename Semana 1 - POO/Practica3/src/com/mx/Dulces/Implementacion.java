package com.mx.Dulces;

import java.util.HashMap;

public class Implementacion implements IMetodos {

	HashMap<String, Dulces> hash = new HashMap<String,Dulces>();
	@Override
	public void guardar(Dulces dulces) {
		hash.put(dulces.getNombre(), dulces);
		
	}

	@Override
	public Dulces buscar(Dulces dulces) {
		// TODO Auto-generated method stub
		return hash.get(dulces.getNombre());
	}

	@Override
	public void editar(Dulces dulces) {
		hash.replace(dulces.getNombre(), dulces);
		
	}

	@Override
	public void eliminar(Dulces dulces) {
		hash.remove(dulces.getNombre());
		
	}

	@Override
	public void mostrar() {
		System.out.println(hash);
		
	}

	public void contar() {
		System.out.println("el hash_map contien" +hash.size()+ "dulces");
	}
}
