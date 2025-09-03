package com.mx.Audifonos;


public interface IMetodos {
	
	public void editar(int indice, Audifonos audifonos);
	public void mostrar();
	public void eliminar(int indice);
	public Audifonos buscar(int indice);
	public void contar();
	public void guardar(Audifonos audifonos);
	
}
