package com.mx.Principal;
// voy a utilizar mi clase object: es la clase de todas las clases 
// si se usa una hashmap o un lista (por ejemplo Hashmap objet estamos indicando que tanto la clave como la 
//clave como el valor puede ser de cualquier tipo
public interface IMetodos {

	public void guardar(Object value);
	public void editar(Object indice, Object value);
	public void eliminar (Object indice);
	public Object buscar(Object indice);
	public void mostrar();
}
