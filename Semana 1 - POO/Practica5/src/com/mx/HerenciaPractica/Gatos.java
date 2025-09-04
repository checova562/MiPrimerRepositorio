package com.mx.HerenciaPractica;

public class Gatos extends Perro {
	
	private String genero;
	private String color;
	
	public Gatos() {
		
	}

	public Gatos(String rasa, String nombre, int edad, String malestar, String genero, String color) {
		super(rasa, nombre, edad, malestar);
		this.genero = genero;
		this.color = color;
	}

	@Override
	public String toString() {
		return "Gatos [getRasa()=" + getRasa() + ", getNombre()=" + getNombre() + ", getEdad()=" + getEdad()
				+ ", getMalestar()=" + getMalestar() + ", toString()=" + super.toString() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", genero=" + genero + ", color=" + color + "]";
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	

}
