package com.mx.Principal;

import com.mx.Entidad.Audifonos;
import com.mx.Implementacion.ImplementacionAudifono;

public class Prinsipal {

	public static void main(String[] args) {
		
		ImplementacionAudifono implAu =new ImplementacionAudifono();
		//instanciar
		Audifonos a1 = new Audifonos("WH-1000XM4", "Sony", "Over-ear", 6500);
		Audifonos a2 = new Audifonos("AirPodsPro2", "Apple", "In-ear", 5500);
		Audifonos a3 = new Audifonos("QuietComfort 45", "Bose", "Over-ear", 7200);
		Audifonos a4 = new Audifonos("Redmi Buds 4", "Xiaomi", "In-ear", 1200);

		Audifonos audifono_aux =null;
		
		implAu.guardar(a1);
		implAu.guardar(a2);
		implAu.guardar(a3);
		implAu.guardar(a4);
		
		System.out.println("mostrar");
		implAu.mostrar();
		
		System.out.println("editar");
		audifono_aux = (Audifonos) implAu.buscar(a1);
		System.out.println("audifono selecionado\n" + audifono_aux);
		audifono_aux.setMarca("sony");
		audifono_aux.setModelo("sony");
		audifono_aux.setTamano("nano");
		audifono_aux.setPrecio(6000);
		System.out.println("El audifono se edito \n "+ audifono_aux);
		
		//eliminar
		
		System.out.println("eliminar");
		implAu.eliminar(a2);
		System.out.println("audifono eliminado");
		implAu.mostrar();
		
		System.out.println("adifonos totoles\n");
		implAu.contar();
	}
	

}
