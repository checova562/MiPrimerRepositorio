package com.mx.HerenciaPractica;

public class Perro {
	
	private String rasa;
	private String nombre;
	private int edad;
	private String malestar;
	
	public Perro() {
		
	}

	public Perro(String rasa, String nombre, int edad, String malestar) {
		super();
		this.rasa = rasa;
		this.nombre = nombre;
		this.edad = edad;
		this.malestar = malestar;
	}

	public String getRasa() {
		return rasa;
	}

	public void setRasa(String rasa) {
		this.rasa = rasa;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getMalestar() {
		return malestar;
	}

	public void setMalestar(String malestar) {
		this.malestar = malestar;
	}

	@Override
	public String toString() {
		return "Perro [rasa=" + rasa + ", nombre=" + nombre + ", edad=" + edad + ", malestar=" + malestar + "] \n";
	}


}
