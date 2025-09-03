package com.mx.Perro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
	
	public static void main (String[]args) {
		
		
		Perro mascota1= new Perro("Sharpei", "kenji", 5, "articulaciones");
		Perro mascota2= new Perro("koker", "chencha", 10, "no ve ");
		Perro mascota3= new Perro("pastor aleman", "flako", 5, "cadera");
		Perro mascota4= new Perro("boxer", "cacheton", 3, "se le cae el pelo");
		Perro mascota5= new Perro("buldog", "pulga", 6, "se casa rapido");
		
		 ArrayList<Perro> lista = new ArrayList<>();
	        Scanner scan = new Scanner(System.in);
		
		lista.add(mascota1);
		lista.add(mascota2);
		lista.add(mascota3);
		lista.add(mascota4);
		lista.add(mascota5);
		
		System.out.println(lista);
		
	/*	Perro perro = null;
		perro= lista.get(0);
		System.out.println(perro); 
		
		perro = lista.get(3);
		perro.setRasa("popi");
		perro.setEdad(3);
		System.out.println(perro);

		lista.remove(4);
		System.out.println("lista de perros actualizada\n"+lista);
		
		System.out.println("existe"+lista.size()+"perros registrados ");
		
		lista.clear();
		
		if(lista.isEmpty()) {
			System.out.println("la lista esta vacia");
		}else {
			System.out.println("esta lista \n"+lista);
		}*/
		
		int menuPrincipal =0, menuSecundario=0, indice=0;
		String rasa, nombre, malestar;
		int edad;
		
	
		  do {
	            System.out.println("\n----- M E N U -----");
	            System.out.println("1.- Agregar un nuevo registro");
	            System.out.println("2.- Mostrar la lista");
	            System.out.println("3.- Editar");
	            System.out.println("4.- Buscar por índice");
	            System.out.println("5.- Eliminar por índice");
	            System.out.println("6.- Contar elementos");
	            System.out.println("7.- Eliminar todos");
	            System.out.println("8.- Buscar por nombre");
	            System.out.println("9.- Eliminar por nombre");
	            System.out.println("10.- Salir");
	            System.out.print("Elige una opción: ");
	            menuPrincipal = scan.nextInt();
	            scan.nextLine(); // limpiar buffer

	            switch (menuPrincipal) {
	                case 1: // Agregar
	                    System.out.print("Escribe la raza del perro: ");
	                    rasa = scan.nextLine();

	                    System.out.print("Escribe el nombre: ");
	                    nombre = scan.nextLine();

	                    System.out.print("Escribe la edad del perro: ");
	                    edad = scan.nextInt();
	                    scan.nextLine();

	                    System.out.print("Escribe el malestar: ");
	                    malestar = scan.nextLine();

	                    lista.add(new Perro(rasa, nombre, edad, malestar));
	                    System.out.println("Registro guardado con éxito.");
	                    break;

	                case 2: // Mostrar lista
	                    if (lista.isEmpty()) {
	                        System.out.println(" La lista está vacía.");
	                    } else {
	                        System.out.println("Lista de perros:");
	                        for (int i = 0; i < lista.size(); i++) {
	                            System.out.println(i + " -> " + lista.get(i));
	                        }
	                    }
	                    break;

	                case 3: // Editar por índice
	                    System.out.print("Ingresa el índice a editar: ");
	                    indice = scan.nextInt();
	                    scan.nextLine();

	                    if (indice >= 0 && indice < lista.size()) {
	                        Perro perro1 = lista.get(indice);
	                        do {
	                            System.out.println("\n--- Editar perro ---");
	                            System.out.println("1. Editar raza");
	                            System.out.println("2. Editar nombre");
	                            System.out.println("3. Editar edad");
	                            System.out.println("4. Editar malestar");
	                            System.out.println("5. Regresar");
	                            System.out.print("Opción: ");
	                            menuSecundario = scan.nextInt();
	                            scan.nextLine();

	                            switch (menuSecundario) {
	                                case 1:
	                                    System.out.print("Nueva raza: ");
	                                    perro1.setRasa(scan.nextLine());
	                                    break;
	                                case 2:
	                                    System.out.print("Nuevo nombre: ");
	                                    perro1.setNombre(scan.nextLine());
	                                    break;
	                                case 3:
	                                    System.out.print("Nueva edad: ");
	                                    perro1.setEdad(scan.nextInt());
	                                    scan.nextLine();
	                                    break;
	                                case 4:
	                                    System.out.print("Nuevo malestar: ");
	                                    perro1.setMalestar(scan.nextLine());
	                                    break;
	                                case 5:
	                                    System.out.println("Volviendo al menú principal...");
	                                    break;
	                                default:
	                                    System.out.println(" Opción inválida.");
	                            }
	                        } while (menuSecundario != 5);
	                    } else {
	                        System.out.println(" No existe un perro en ese índice.");
	                    }
	                    break;

	                case 4: // Buscar por índice
	                    System.out.print("Índice a buscar: ");
	                    indice = scan.nextInt();
	                    if (indice >= 0 && indice < lista.size()) {
	                        System.out.println("Encontrado: " + lista.get(indice));
	                    } else {
	                        System.out.println(" No existe ese índice.");
	                    }
	                    break;

	                case 5: // Eliminar por índice
	                    System.out.print("Índice a eliminar: ");
	                    indice = scan.nextInt();
	                    if (indice >= 0 && indice < lista.size()) {
	                        lista.remove(indice);
	                        System.out.println(" Eliminado correctamente.");
	                    } else {
	                        System.out.println(" No existe ese índice.");
	                    }
	                    break;

	                case 6: // Contar elementos
	                    System.out.println(" Hay " + lista.size() + " perros registrados.");
	                    break;

	                case 7: // Eliminar todos
	                    lista.clear();
	                    System.out.println(" Todos los registros fueron eliminados.");
	                    break;

	                case 8: // Buscar por nombre
	                    System.out.print("Escribe el nombre a buscar: ");
	                    nombre = scan.nextLine();
	                    boolean encontrado = false;
	                    for (Perro p : lista) {
	                        if (p.getNombre().equalsIgnoreCase(nombre)) {
	                            System.out.println(" Encontrado: " + p);
	                            encontrado = true;
	                        }
	                    }
	                    if (!encontrado) {
	                        System.out.println(" No existe un perro con ese nombre.");
	                    }
	                    break;

	                case 9: // Eliminar por nombre
	                    System.out.print("Escribe el nombre a eliminar: ");
	                    nombre = scan.nextLine();
	                    boolean eliminado = false;
	                    for (int i = 0; i < lista.size(); i++) {
	                        if (lista.get(i).getNombre().equalsIgnoreCase(nombre)) {
	                            lista.remove(i);
	                            System.out.println("Eliminado correctamente.");
	                            eliminado = true;
	                            break;
	                        }
	                    }
	                    if (!eliminado) {
	                        System.out.println(" No existe un perro con ese nombre.");
	                    }
	                    break;

	                case 10: // Salir
	                    System.out.println(" Saliendo del sistema...");
	                    break;

	                default:
	                    System.out.println(" Opción inválida.");
	            }
	        } while (menuPrincipal != 10);

	        scan.close();
	    }
	}

