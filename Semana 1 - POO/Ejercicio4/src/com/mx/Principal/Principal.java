package com.mx.Principal;

import com.mx.Entidades.Computadora;
import com.mx.Implementacion.ImplementacionCompu;

public class Principal {

	public static void main(String[] args) {
		//intancias
		
		Computadora c1 = new Computadora(3541, "dell", "inter core i7 12th", 16, "500gb", "nogro");
		Computadora c2 = new Computadora(5841, "hp", "amd ryzen 3", 8, "1 tb", "azul");
		Computadora c3 = new Computadora(7845, "toshiba", "celeron", 4, "1 tb", "morado");


		//objeto auxiliar
		Computadora compu = null;
		
		//implementacion
		ImplementacionCompu impC = new ImplementacionCompu();
		
		impC.guardar(c1.getSku(),c1);
		impC.guardar(c2.getSku(),c2);
		impC.guardar(c3.getSku(),c3);
		
		impC.mostrar();
		
		//buscar 
		compu = (Computadora) impC.buscar(c1.getSku());
		System.out.println(compu);
		
		//eliminar
		impC.eliminar(c1.getSku());
		impC.mostrar();
		
		//contar
		impC.contar();

	}

}
