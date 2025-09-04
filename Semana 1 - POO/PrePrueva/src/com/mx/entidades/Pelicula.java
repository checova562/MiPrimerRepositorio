package com.mx.entidades;

import com.mx.Principal.Disponible;

public class Pelicula implements Disponible{

	public String titulo;
	public int duracion;
	public boolean disponible;
	public String genero;
	public String director;
	
	
	public Pelicula() {
        this.duracion = 90;     // valor por defecto en minutos
        this.disponible = true; // valor por defecto en disponible
	}


	public Pelicula(String titulo, String genero, String director, int duracion) {
		super();
		this.titulo = titulo;
		this.genero = genero;
		this.director = director;
		this.duracion = duracion;
	}


	@Override
	public String toString() {
		return "Pelicula [titulo=" + titulo + ", duracion=" + duracion + ", disponible=" + disponible + ", genero="
				+ genero + ", director=" + director + "]";
	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public String getGenero() {
		return genero;
	}


	public void setGenero(String genero) {
		this.genero = genero;
	}


	public String getDirector() {
		return director;
	}


	public void setDirector(String director) {
		this.director = director;
	}


	@Override
	public void ocupar() {
		this.disponible=false;
		
	}


	@Override
	public void liberar() {
		this.disponible = true;
		
	}


	@Override
	public boolean isDisponible() {
		return disponible;
		
	}

	
	
	
}
