package com.mxEntidades;

public class Medico extends Profecionista {
	
	private String especialidad;
	private String consultorio;
	private double constoConsulta;

	@Override
	public void trabajar() {
		System.out.println("trabajos en turnos nocturnos");
		
	}
	public Medico() {
		
	}
	public Medico(String nombre, String apellido, int edad, int cedula, String universidad, int experiencia,
			String especialidad, String consultorio, double constoConsulta) {
		super(nombre, apellido, edad, cedula, universidad, experiencia);
		this.especialidad = especialidad;
		this.consultorio = consultorio;
		this.constoConsulta = constoConsulta;
	}
	@Override
	public String toString() {
		return "Medico [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", cedula=" + cedula
				+ ", universidad=" + universidad + ", experiencia=" + experiencia + ", especialidad=" + especialidad
				+ ", consultorio=" + consultorio + ", constoConsulta=" + constoConsulta + "]";
	}
	public String getEspecialidad() {
		return especialidad;
	}
	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}
	public String getConsultorio() {
		return consultorio;
	}
	public void setConsultorio(String consultorio) {
		this.consultorio = consultorio;
	}
	public double getConstoConsulta() {
		return constoConsulta;
	}
	public void setConstoConsulta(double constoConsulta) {
		this.constoConsulta = constoConsulta;
	}
	

}
