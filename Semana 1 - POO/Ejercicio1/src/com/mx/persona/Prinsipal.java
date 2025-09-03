package com.mx.persona;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Prinsipal {

	// metodo que hace que se compile mi programa 
	public static void main (String[]args) {
		//intanciar los objetos(crear el objeto de los metodos ceclarados en mi clase persona 
		// se manda a llemar a la clase para darle el vcalor de esa clase a una variable objeto 
		//utilizadola palabra reservada new que manda a traer a mis constructores
		Persona gente1 = new Persona("Raul", "Jimenez", 23 , "mexicano");
	    Persona gente2 = new Persona("Jorge", "Hernandez", 25, "Mexicana");
	    Persona gente3 = new Persona("Carlos", "Jaramillo", 24, "Mexicana");
	    Persona gente4 = new Persona("Eduardo", "Blanco", 23, "Mexicana");
	    Persona gente5 = new Persona("Sergio", "Carrubias", 33, "Mexicano");
	    Persona persona1 = new Persona("Takio", "Sanchez", 31, "Mexicana");

		
		List<Persona> lista = new ArrayList<Persona>();
		//agregar a los objetos a la lista 
		   lista.add(gente1);
	        lista.add(gente2);
	        lista.add(gente3);
	        lista.add(gente4);
	        lista.add(gente5);
	        lista.add(persona1);
	        //mostar lo que tiene la lista  
	        System.out.println(lista);
		
		/*
		 * //agregar a los objetos a la lista lista.add(gente1); lista.add(gente2);
		 * lista.add(gente3); lista.add(gente4); lista.add(gente5); lista.add(persona1);
		 * //mostar lo que tiene la lista System.out.println(lista);
		 * 
		 * //crear un axiliar Persona perso = null; perso = lista.get(0);
		 * System.out.println(perso);
		 * 
		 * //editar un objeto perso = lista.get(2); perso.setNombre("mariana");
		 * perso.setEdad(33); System.out.println(perso);
		 * 
		 * //eliminar un objeto de la lista lista.remove(5);
		 * System.out.println("lista a ctualizada\n"+lista); //contar los elementos en
		 * la lista System.out.println("Existen " +lista.size()+
		 * "personas rtegistradas");
		 * 
		 * //limpiar lalista lista.clear();
		 * 
		 * //validar si la lista es vacia
		 * 
		 * if(lista.isEmpty()) { System.out.println("la lista esta vacia");
		 * 
		 * }else { System.out.println("esta es la lista\n"+lista);
		 * 
		 * }
		 */
		//rear un axiliar
		Persona perso = null;
		//crear un menu interactivo de la informacion desde consola
		Scanner scan = null;// se utiliza oara leer lka entada de un usuario
		int menuPrinsipal = 0, menuSecundario =0, indice = 0;
		//lis menus: son bariables que van a alamacenar opciones
		//indice va a simular el indice de un objeto
		
		// variable locales 
		
		String nombre, apellido, nacionalidad;
		int edad;
		
		// inicio de nuestro menu interactivo 
		//uso del ciclo do while en java es una estrucutura que permite ejecutar el bloque de codigo almenos 
		//una ves y este continua su ejecucion hasta que se cumpl a la condicion
		do {
			System.out.println("----- M E N U -----");
			System.out.println("1.- agregar un menu registro");
			System.out.println("2.- mostrar una lista");
			System.out.println("3 editar");
			System.out.println("4buscar un ellemento en la lista ");
			System.out.println("5 eliminar un elemento");
			System.out.println("6 contar con todos los elementos");
			System.out.println("7 salir del menu");
			System.out.println("*** elije una opcion deltro del menu ****");
			scan = new Scanner(System.in);
			menuPrinsipal = scan.nextInt();
			
			/*metdod swich o metodo case: es una esdtructura de control de flujo quye permete ejecutrar 
			 * difertntes bloques de codigo basados en el valor de la exprecion tambien conocido como metodo 
			 * case por que dentr de un switch se 
			 * utiliza diferentes case para manejar  los diferentes casas de una pso}ible exprecion 
			 * */
			 switch(menuPrinsipal) {
			 case 1: 
				 System.out.println("1.- agregar un nuevo registro");
				 System.out.println("Escriva el nombre de la persona ");
				 scan = new Scanner(System.in);
				 nombre = scan.nextLine();
				 
				 System.out.println("Escriva el apellido de la persona ");
				 scan = new Scanner(System.in);
				 apellido = scan.nextLine();
				 
				 System.out.println("Escriva el edad de la persona ");
				 scan = new Scanner(System.in);
				 edad = scan.nextInt();
				 scan.nextLine();
				 
				 System.out.println("Escriva el nacionalidad de la persona ");
				 scan = new Scanner(System.in);
				 nacionalidad = scan.nextLine();
				
				 perso = new Persona(nombre, apellido, edad, nacionalidad);
				 lista.add(perso);
				 System.out.println("El registro se guardo con exito");
				 break;
				 
			 case 2:
				 System.out.println("2.- mostrar la lista");
				 System.out.println("la informacion de la lista es :\n"+ lista);
				 break;
				 
			 case 3:
				 System.out.println("3.- editar");
				 System.out.println("ingresa el indice para editar");
				 scan = new Scanner(System.in);
				 indice = scan.nextInt();
				 
				 perso = lista.get(indice);
				 
				 do {
					 System.out.println("1 edistr nombre");
					 System.out.println("2 editar apellido");
					 System.out.println("3 editar edad ");
					 System.out.println("4 editar nacionalidad ");
					 System.out.println("5 regresar al menu principal");
					 System.out.println("elige una opcion valida en el menu ");
					 scan = new Scanner(System.in);
					 menuSecundario = scan.nextInt();
					  switch (menuSecundario) {
					  case 1:
						  System.out.println("Escriva el nuebo nombre");
						  scan = new Scanner(System.in);
					        nombre = scan.nextLine();
					        perso.setNombre(nombre);
					        lista.set(indice, perso);
					        System.out.println("Se editó correctamente");
					        break;
						  
					   case 2:
					        System.out.println("Escribe el nuevo apellido");
					        scan = new Scanner(System.in);
					        apellido = scan.nextLine();
					        perso.setApellido(apellido);
					        lista.set(indice, perso);
					        System.out.println("Se editó correctamente");
					        break;

					    case 3:
					        System.out.println("Escribe la nueva edad");
					        scan = new Scanner(System.in);
					        edad = scan.nextInt();
					        perso.setEdad(edad);
					        lista.set(indice, perso);
					        System.out.println("Se editó correctamente");
					        break;

					    case 4:
					        System.out.println("Escribe la nueva nacionalidad");
					        scan = new Scanner(System.in);
					        nacionalidad = scan.nextLine();
					        perso.setNacionalidad(nacionalidad);
					        lista.set(indice, perso);
					        System.out.println("Se editó correctamente");
					        break;

					    case 5:
					        System.out.println("Saliendo del menú");
					        break;
					    	default:
					    		System.out.println("Opción no válida");
					    		break;        
						  
					}
				 }while(menuSecundario !=5);
				 break;
				 
			 case 4:
				 System.out.println("4 buscar elementos en la lista");
				 System.out.println("cual es el indice que deseas buscar ");
				 scan = new Scanner(System.in);
				 indice = scan.nextInt();
				 perso = lista.get(indice);
				 System.out.println("elementos encontrados: \n"+ perso);
				 break;
				 
			 case 5:
				 System.out.println("5 eliminar un elemento ");
				 System.out.println("que desaeas eleiminar ");
				 scan = new Scanner(System.in);
				 indice = scan.nextInt();
				 lista.remove(indice);
				 System.out.println("el elemiento eliminado \nLista actualizada \n"+lista);
				 break;
				 
			 case 6:
				 System.out.println("6 contando los elemetos de la lista");
				 System.out.println("existen " + lista.size() + "personas registradas");
				 break;
				 
			 case 7:
				 System.out.println("saliendo del menu vuelve pronto");
				 break;
				 default:
					 System.out.println("opcion invalida");
					 break;
				 
			 }
		}while(menuPrinsipal !=7);
	}
}
