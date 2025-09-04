package com.mx.Herencia;

public class Hijo extends Padre {
	
	private String colorOjos;
	private String colorCabello;
	
	public Hijo() {
		
	}

	public Hijo(String nombre, String apellido, int edad, String tez, String nacionalidad, String complexion,
			double altura, String colorOjos, String colorCabello) {
		super(nombre, apellido, edad, tez, nacionalidad, complexion, altura);
		this.colorOjos = colorOjos;
		this.colorCabello = colorCabello;
	}

	public String getColorOjos() {
		return colorOjos;
	}

	public void setColorOjos(String colorOjos) {
		this.colorOjos = colorOjos;
	}

	public String getColorCabello() {
		return colorCabello;
	}

	public void setColorCabello(String colorCabello) {
		this.colorCabello = colorCabello;
	}

	@Override
	public String toString() {
		return "Hijo [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", tez=" + tez
				+ ", nacionalidad=" + nacionalidad + ", complexion=" + complexion + ", altura=" + altura
				+ ", colorOjos=" + colorOjos + ", colorCabello=" + colorCabello + "]";
	}

	 
	
}
