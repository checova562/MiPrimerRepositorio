package com.mx.entidades;

import com.mx.Principal.Disponible;

public class Documental implements Disponible {
	
	public String titulo;
	public int numeroDeEpisodios;
	public boolean disponible;
	public String categoria;
	public String director;
	
	public Documental() {
		this.numeroDeEpisodios =5;
		this.disponible = true;
	}

	public Documental(String titulo, String categoria) {
		this.titulo = titulo;
		this.numeroDeEpisodios = 5;
		this.disponible = true;
		this.categoria = categoria;
		
	}

	public Documental(String titulo, int numeroDeEpisodios, String categoria, String director) {
		super();
		this.titulo = titulo;
		this.numeroDeEpisodios = numeroDeEpisodios;
		this.disponible = true;
		this.categoria = categoria;
		this.director = director;
	}

	@Override
	public String toString() {
		return "Documental [titulo=" + titulo + ", numeroDeEpisodios=" + numeroDeEpisodios + ", disponible="
				+ disponible + ", categoria=" + categoria + ", director=" + director + "]";
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getNumeroDeEpisodios() {
		return numeroDeEpisodios;
	}

	public void setNumeroDeEpisodios(int numeroDeEpisodios) {
		this.numeroDeEpisodios = numeroDeEpisodios;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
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
		this.disponible=true;
		
	}

	@Override
	public boolean isDisponible() {
		return disponible;
		
	}


	
	

}
