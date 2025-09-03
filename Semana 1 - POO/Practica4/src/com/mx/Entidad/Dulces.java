package com.mx.Entidad;

public class Dulces {
	private String  nombre;//clave
	private String marca;
	private int precio;
	private String tienda;
	private String tipo;
	
public Dulces(){
		
	}
	
	


	public Dulces(String nombre, String marca, int precio, String tienda, String tipo) {
		super();
		this.nombre = nombre;
		this.marca = marca;
		this.precio = precio;
		this.tienda = tienda;
		this.tipo = tipo;
	}



	@Override
	public String toString() {
		return "Dulces [nombre=" + nombre + ", marca=" + marca + ", precio=" + precio + ", tienda=" + tienda + ", tipo="
				+ tipo + "]\n";
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public String getMarca() {
		return marca;
	}



	public void setMarca(String marca) {
		this.marca = marca;
	}



	public int getPrecio() {
		return precio;
	}



	public void setPrecio(int precio) {
		this.precio = precio;
	}



	public String getTienda() {
		return tienda;
	}



	public void setTienda(String tienda) {
		this.tienda = tienda;
	}



	public String getTipo() {
		return tipo;
	}



	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public Dulces(String nombre){
		this.nombre=nombre;
		
	}


}



