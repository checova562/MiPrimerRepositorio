package com.mx.Implementacion;

import java.util.ArrayList;
import java.util.List;

import com.mx.Principal.IMetodos;



public class ImplementacionGenerica implements IMetodos{

	
	
List<Object> lista = new ArrayList<Object>();

@Override
public void guardar(Object key) {
	lista.add(key);
	
}

@Override
public void editar(Object key, Object value) {
	int index =(Integer) key;
	lista.set(index, value);
	
}

@Override
public void eliminar(Object key) {
	int index = (Integer) key;
	lista.remove(index);
	
}

@Override
public Object buscar(Object key) {
	int index = (Integer) key;
	return lista.get(index);
}

@Override
public void mostrar() {
	System.out.println(lista);
	
}

}
	
	
	
