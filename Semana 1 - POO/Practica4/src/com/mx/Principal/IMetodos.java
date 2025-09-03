package com.mx.Principal;

import com.mx.Entidad.Audifonos;

public interface IMetodos {
	
	
	public void editar(Object object, Object value);
	public void eliminar (Object indObject);
	public Object buscar(Object inObject);
	public void mostrar();
	public void guardar(Object indObject);

}
