package com.mx.Celular;

public class Celular {
	private String marca;
	private String modelo;
	private String color;
	private int imeil;
	private String procesador;
	private int precio;
	
	public Celular() {
		
	}

	public Celular(String marca, String modelo, String color, int imeil, String procesador, int i) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.color = color;
		this.imeil = imeil;
		this.procesador = procesador;
		this.precio = i;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getImeil() {
		return imeil;
	}

	public void setImeil(int imeil) {
		this.imeil = imeil;
	}

	public String getProcesador() {
		return procesador;
	}

	public void setProcesador(String procesador) {
		this.procesador = procesador;
	}

	public int getPrecio() {
		return precio;
	}

	public void setPrecio(int precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Celular [marca=" + marca + ", modelo=" + modelo + ", color=" + color + ", imeil=" + imeil
				+ ", procesador=" + procesador + ", precio=" + precio + "]\n";
	}
	
	
	
	
}
