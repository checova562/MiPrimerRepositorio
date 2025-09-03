package com.mx.Dulces;

public class Principal {

	public static void main(String[] args) {
		Dulces d1 = new Dulces("chicle","clorex",50, "laquito","suabe");
		Dulces d2 = new Dulces("goma","tride",40, "miselanea","suabe");
		Dulces d3 = new Dulces("manita","vero",30, "esquina","caramelo");
		Dulces d4 = new Dulces("cervesa","vero",80, "parque","caramelo");
		Dulces d5 = new Dulces("payaso","ricolino",150, "parque","bombon");
		
		Dulces dul = null;
		
		Implementacion imp = new Implementacion();
		
		imp.guardar(d1);
		imp.guardar(d2);
		imp.guardar(d3);
		imp.guardar(d4);
		imp.guardar(d5);
		
		imp.mostrar();
		
		
		// buscar
		dul = new Dulces("chicle");
		dul = imp.buscar(dul);
		System.out.println("informacion completa:"+dul);
		
		// Buscar
        dul = new Dulces("cervesa");
        dul = imp.buscar(dul);
        System.out.println("Informacion completa: " + dul);

        // Editar
        dul = new Dulces("cervesa");
        dul = imp.buscar(dul);
        dul.setMarca("Barrendero");
        dul.setPrecio(180);
        imp.editar(dul);
        System.out.println("Informacion editada: " + dul);

        // Eliminar
        dul = new Dulces("manita");
        dul = imp.buscar(dul);
        imp.eliminar(dul);
        System.out.println("Lista actualizada");
        imp.mostrar();

        // Contar
        imp.contar();
	}

}
