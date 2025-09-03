package com.mx.Entidad;

public class Audifonos {
	
	private String modelo;
	private String marca;
	private String tamano;
	private int precio;
	
	
	public Audifonos() {
		
	}


	public Audifonos(String modelo, String marca, String tamano, int precio) {
		super();
		this.modelo = modelo;
		this.marca = marca;
		this.tamano = tamano;
		this.precio = precio;
	}


	public String getModelo() {
		return modelo;
	}


	public void setModelo(String modelo) {
		this.modelo = modelo;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public String getTamano() {
		return tamano;
	}


	public void setTamano(String tamano) {
		this.tamano = tamano;
	}


	public int getPrecio() {
		return precio;
	}


	public void setPrecio(int precio) {
		this.precio = precio;
	}


	@Override
	public String toString() {
		return "Audifonos [modelo=" + modelo + ", marca=" + marca + ", tamano=" + tamano + ", precio=" + precio + "]\n";
	}
	
	
}



