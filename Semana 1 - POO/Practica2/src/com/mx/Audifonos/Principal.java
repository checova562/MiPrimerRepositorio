package com.mx.Audifonos;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Audifonos a1 = new Audifonos("WH-1000XM4", "Sony", "Over-ear", 6500);
		Audifonos a2 = new Audifonos("AirPodsPro2", "Apple", "In-ear", 5500);
		Audifonos a3 = new Audifonos("QuietComfort 45", "Bose", "Over-ear", 7200);
		Audifonos a4 = new Audifonos("Redmi Buds 4", "Xiaomi", "In-ear", 1200);

		Audifonos a;
		Implementacion imp = new Implementacion();

		imp.guardar(a1);
		imp.guardar(a2);
		imp.guardar(a3);
		imp.guardar(a4);

		Scanner datos = new Scanner(System.in);
		int menuP = 0, menuS = 0, indice = 0;

		String modelo, marca, tamano;
		int precio;

		do {
			System.out.println("****MENU******");
			System.out.println("1,- ALTA");
			System.out.println("2,- buscar");
			System.out.println("3,- editar");
			System.out.println("4 eliminar");
			System.out.println("5 mostrar");
			System.out.println("6 contar");
			System.out.println("7 salir");
			System.out.println("*****elihe una opcion***");

			try {
				menuP = datos.nextInt();
				datos.nextLine();

				switch (menuP) {
				case 1:
				    System.out.println("***** ALTA *****");

				    
				    System.out.println("Modelo:");
				    modelo = datos.nextLine().trim();
				    if (modelo.isEmpty()) {
				        System.out.println("Error: el modelo no puede estar vacío.");
				        break;
				    }
				    System.out.println("Marca:");
				    marca = datos.nextLine().trim();
				    if (marca.isEmpty()) {
				        System.out.println("Error: la marca no puede estar vacía.");
				        break;
				    }

				    System.out.println("Tamaño:");
				    tamano = datos.nextLine().trim();
				    if (tamano.isEmpty()) {
				        System.out.println("Error: el tamaño no puede estar vacío.");
				        break;
				    }

				    System.out.println("Precio:");
				    try {
				        precio = datos.nextInt();
				        datos.nextLine(); // limpiar buffer
				        if (precio <= 0) {
				            System.out.println("Error: el precio debe ser mayor a 0.");
				            break;
				        }
				    } catch (InputMismatchException e) {
				        System.out.println("Error: el precio debe ser un número válido.");
				        datos.nextLine(); // limpiar buffer
				        break;
				    }

				     a = new Audifonos(modelo, marca, tamano, precio);

				    // Verificar duplicados antes de guardar
				    if (imp.existe(a)) {
				     //   imp.guardar(a);
				       
				        System.out.println("Error: ya existe un audífono con esos datos.");
				    } else {
				       imp.guardar(a);
				       System.out.println("El audífono " + a.getMarca() + " se guardó con éxito.");
				       
				    }
				    break;

				case 2:
					System.out.println("********buscar*********");
					imprimirDatos(imp);
					if (imp.lista.size() > 0) {
						System.out.println("indica el indice para qie muestee la informacion");
						indice = datos.nextInt();
						datos.nextLine();

						if (indice >= 0 && indice < imp.lista.size()) {
							a = imp.buscar(indice);
							System.out.println("esta es la informacion del audifono ");
						} else {
							System.out.println("indice fuera del rango intenta dentro de la lista ");
						}
					}
					break;
				case 3:
					System.out.println("***** EDITAR *****");
					imprimirDatos(imp);
					if (imp.lista.size() > 0) {
						indice = datos.nextInt();
						datos.nextLine();

						if (indice >= 0 && indice < imp.lista.size()) {
							do {
								System.out.println("Menú de edición:");
								System.out.println("1. Editar marca");
								System.out.println("2. Editar modelo");
								System.out.println("3. Editar tamaño");
								System.out.println("4. Editar precio");
								System.out.println("5. Regresar al menú principal");

								menuS = datos.nextInt();
								datos.nextLine();
								a = imp.buscar(indice);

								switch (menuS) {
								case 1:
									System.out.println("Ingresa la nueva marca:");
									marca = datos.nextLine();
									a.setMarca(marca);
									break;

								case 2:
									System.out.println("Ingresa el nuevo modelo:");
									modelo = datos.nextLine();
									a.setModelo(modelo);
									break;

								case 3:
									System.out.println("Ingresa el nuevo tamaño:");
									tamano = datos.nextLine();
									a.setTamano(tamano);
									break;

								case 4:
									System.out.println("Ingresa el nuevo precio:");
									precio = datos.nextInt();
									a.setPrecio(precio);
									break;

								case 5:
									System.out.println("Regresando al menú principal...");
									break;

								default:
									System.out.println("Opción inválida.");
									break;
								}
								System.out.println("Edición exitosa.");
							} while (menuS != 5);
						} else {
							System.out.println("Índice fuera de rango.");
						}
					}
					break;
				case 4:
					System.out.println("<<<<<<<<Eliminar>>>>>>>>>>");
					if (imp.lista.size() > 0) {
						System.out.println("indique los datoa a eliminar ");
						indice = datos.nextInt();
						if (indice >= 0 && indice < imp.lista.size()) {
							imp.eliminar(indice);
							System.out.println("eliminacion exitosa");
						} else {
							System.out.println("el indice esta fuera de rango ");

						}
					}
					break;
				case 5:
					System.out.println("<<<<<<<msotrar>>>>>>>>");
					if (imp.lista.size() > 0) {
						imp.mostrar();
					} else {
						System.out.println("no hay datos en esta lista");
					}
					break;
				case 6:
					System.out.println("contar");
					imp.contar();
					break;
				case 7:
					System.out.println("salir del menu vuelve pronto");
					break;
				default:
					System.out.println("indice fuera del rango intganta de nuevo ");

				}

			} catch (InputMismatchException e) {
				datos.nextLine();

			}

		} while (menuP != 7);

	}

	// mi metodo estatico necesita estar relacionado con el clase
	private static void imprimirDatos(Implementacion imp) {
		System.out.println("----------audifonos registrados-------------");
		if (imp.lista.size() > 0) {
			for (int i = 0; i < imp.lista.size(); i++) {
				System.out.println("El audifono " + i + "¨]de marca:" + imp.lista.get(i).getMarca());

			}
		} else {
			System.out.println("no hay Audifonos registrados ");
		}

	}
}

/*
 * imp.mostrar(); a = imp.buscar(0); System.out.println(a);
 * 
 * a=imp.buscar(1); a.setMarca("apple"); imp.editar(1, a);
 * 
 * imp.eliminar(0); imp.mostrar();
 * 
 * imp.contar();
 */