package com.mx.Empleado;

import java.util.HashMap;

public class Implementacion implements IMetodos {

	/*sintaxisa de hasmap
	 * HasMap<key, value>hash = new  hashmao<key,value>();
	 * hasmap  --> es una libreria de java.util
	 * keydatatype-> clase contenedora del dato primitivo del clave
	 * value dara type > el nombre del clase 
	 * nombre hash asignado por el programador
	 * new palabra reservada para invocar al contructor*/
	
	HashMap<String , Empleado> hash = new HashMap<String, Empleado>();
	
	@Override
	public void guardar(Empleado empleado) {
		hash.put(empleado.getNombre(), empleado);
		
	}

	@Override
	public Empleado buscar(Empleado empleado) {
		
		return hash.get(empleado.getNombre());
	}

	@Override
	public void editar(Empleado empleado) {
		hash.replace(empleado.getNombre(), empleado);
		
	}

	@Override
	public void eliminar(Empleado empleado) {
		hash.remove(empleado.getNombre());
		
		
	}

	@Override
	public void mostrar() {
		System.out.println(hash);		
	}
	public void contar () {
		System.out.println("el hash_Map contiene "+hash.size()+"empleado");
		
	}
}
