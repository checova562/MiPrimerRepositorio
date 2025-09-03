package com.mx.Celular;


// una interface es como una plantilla que nos ayuda la contruccion de otras clases 
public interface IMetodos {
//las interfaces solo puden tener metodos abstractos 
	public void guardar(Celular celular);
	public void editar(int indice, Celular celular);
	public void mostrar();
	public void eliminar(int indice);
	public Celular buscar(int indice);
	
	
}
