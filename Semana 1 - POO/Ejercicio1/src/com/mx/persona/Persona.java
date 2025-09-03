package com.mx.persona;

public class Persona {
	//declaracion de atrivutos : sin kas variables qu8e reprecentan las variables del objeto
	private String nombre;
	private String apellido;
	private int edad;
	private String nacionalidad;
	
	//declaracion de los metodos }: son las funciones que descriven los comprtameientosd del los objetos
	// contructor por defecto (default) o como conocido vacio iniciando el objeto 
	public Persona() {
		
	}

	//contructore parametrisado: inicializa el objeto con los parametros (atributos) espesificos 
	public Persona (String nombre, String apellido, int edad, String nacionalidad) {
		this.nombre= nombre;
		this.apellido=apellido;
		this.edad=edad;
		this.nacionalidad=nacionalidad;
	}
	//metos}dos get y set : en algun momento yo voy acceder a los atributos  pero al ser delcreados en private acceder desde otra calse 
	
	//get: permite obtener el valor del atributo
	public String getNombre() {
		return nombre;
	}
	
	//set: permite modificar el valor del atributo con validacion 
	//void: es un tipo de valor de retorno pero no devuelve ningun valor 
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}
	 //metodo toString: va a convertir mis atrributos en lebibles para que puedan ser impresos en consola

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", nacionalidad="
				+ nacionalidad + "]\n";
	}
	
	
}
