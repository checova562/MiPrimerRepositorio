package com.mx.Entidades;

public class Coche {
	
	private long indentificador;
	private String marca;
	private String modelo;
	private int precio;
	private String color;
	private String noPuertas;
	
	public Coche() {
		
	}

	public Coche(long indentificador, String marca, String modelo, int precio, String color, String noPuertas) {
		super();
		this.indentificador = indentificador;
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
		this.color = color;
		this.noPuertas = noPuertas;
	}

	@Override
	public String toString() {
		return "Coche [indentificador=" + indentificador + ", marca=" + marca + ", modelo=" + modelo + ", precio="
				+ precio + ", color=" + color + ", noPuertas=" + noPuertas + "]";
	}

	public long getIndentificador() {
		return indentificador;
	}

	public void setIndentificador(long indentificador) {
		this.indentificador = indentificador;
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

	public int getPrecio() {
		return precio;
	}

	public void setPrecio(int precio) {
		this.precio = precio;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getNoPuertas() {
		return noPuertas;
	}

	public void setNoPuertas(String noPuertas) {
		this.noPuertas = noPuertas;
	}
	

}
