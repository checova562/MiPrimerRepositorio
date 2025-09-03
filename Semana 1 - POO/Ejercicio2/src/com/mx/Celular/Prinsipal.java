package com.mx.Celular;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Prinsipal {

	public static void main(String[] args) {
		//intanciar
		Celular cel1 = new Celular("Motorola","motog6","negro", 52147891,"cotacore",2300);
		Celular cel2 = new Celular("Xiaomi", "Redmi Note 14", "Blanco", 5623124, "Snapdragon", 7500);
		Celular cel3 = new Celular("Huawei", "P40", "GRIS", 52144561, "octacore", 2300);
		Celular cel4 = new Celular("Infinix","Note35","Negro",631330890,"Mediatek",4050);
		Celular cel5 = new Celular("Xiaomi", "Redmi Note 11", "gris", 557894321, "Movistar", 7200);
		
		//objeto auxiliar
		Celular cell= null;
		//instanciar implementacion para poder usar sus metodos declarados
		Implementacion imp =new Implementacion();
		
		//ingresar metodos de la lista 
		imp.guardar(cel1);
		imp.guardar(cel2);
		imp.guardar(cel3);
		imp.guardar(cel4);
		imp.guardar(cel5);
		
		Scanner datos = new Scanner(System.in);
		int menuP = 0, menuS=0, indice=0;
		
		String marca, modelo, color, procesador;
		int imeil, precio;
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
					System.out.println("alta");
					System.out.println("llenar los siguentes datos");
					
					System.out.println("marca");
					marca= datos.nextLine();
					
					System.out.println("modelo");
					modelo = datos.nextLine();
					
					System.out.println("color");
					color = datos.nextLine();
					
					System.out.println("imeil");
					imeil = datos.nextInt();
					datos.nextLine();
					
					System.out.println("procesador");
					procesador = datos.nextLine();
					
					System.out.println("precio");
					precio = datos.nextInt();
					
					cell = new Celular(marca, modelo,color, imeil,procesador,precio);
					imp.guardar(cell);
					
					System.out.println("El celular "+cell.getMarca()+"se guardo con exito");
					break;
					
				case 2:
				System.out.println("********buscar*********");
				imprimirDatos(imp);
				if(imp.lista.size()>0) {
					System.out.println("indica el indice para qie muestee la informacion");
					indice = datos.nextInt();
					datos.nextLine();
					
					if(indice >=0 && indice < imp.lista.size()) {
						cell= imp.buscar(indice);
						System.out.println("esta es la informacion del celular ");
					}else {
						System.out.println("indice fuera del rango intenta dentro de la lista ");
					}
				}
				break;
				case 3:
					System.out.println("<<<<<<<<<<editar>>>>>>>>>>>");
					imprimirDatos(imp);
					if(imp.lista.size()>0) {
						indice = datos.nextInt();
						datos.nextLine();
						
						if(indice >=0 && indice < imp.lista.size()) {
							do {
								System.out.println("menu de edistar ");
								System.out.println("1 edistar marca ");
								System.out.println("2 edistar modelo");
								System.out.println("3 edistar color");
								System.out.println("4 edistar emeil");
								System.out.println("5 edistar procesador");
								System.out.println("6 edistar precio");
								
								menuS = datos.nextInt();
								datos.nextLine();
								cell = imp.buscar(indice);
								
								switch(menuS) {
								case 1:
									System.out.println("ingresa la nueva marca ");
									marca = datos.nextLine();
									cell.setMarca(marca);
									break;
									
								case 2:
									System.out.println("ingresa la nueva modelo ");
									modelo = datos.nextLine();
									cell.setModelo(modelo);
									break;
									
								case 3:
									System.out.println("ingresa la nueva color ");
									color = datos.nextLine();
									cell.setColor(color);
									break;
								case 4:
									System.out.println("ingresa la nueva emeil ");
									imeil = datos.nextInt();
									cell.setImeil(imeil);
									break;
									
								case 5:
									System.out.println("ingresa la nueva procesador ");
									procesador = datos.nextLine();
									cell.setProcesador(procesador);
									break;
									
								case 6:
									System.out.println("ingresa la nueva precio ");
									precio = datos.nextInt();
									cell.setPrecio(precio);
									break;
									
								case 7:
									System.out.println("regresando al menu principal");
									break;
									default:
										System.out.println("indice fuera de reanfo ");
										break;
									
									
								}
								System.out.println("edicion exitosa");
							}while(menuS !=7);
						}else {
							System.out.println("indice fuera de rango ");
						}
					}
					break;
				case 4:
					System.out.println("<<<<<<<<Eliminar>>>>>>>>>>");
					if(imp.lista.size()>0){
						System.out.println("indique los datoa a eliminar ");
						indice = datos.nextInt();
						if(indice >=0 && indice < imp.lista.size()) {
							imp.eliminar(indice);
							System.out.println("eliminacion exitosa");
						}else {
							System.out.println("el indice esta fuera de rango ");
							
						}
					}
					break;
				case 5:
					System.out.println("<<<<<<<msotrar>>>>>>>>");
					if(imp.lista.size()>0) {
						imp.mostrar();
					}else {
						System.out.println("no hay datos en esta lista");
					}
					break;
				case 6:
					System.out.println( "contar");
					imp.contar();
					break;
				case 7:
					System.out.println("salir del menu vuelve pronto");
					break;
					default:
				System.out.println("indice fuera del rango intganta de nuevo ");
					
				}
					
				
			}catch(InputMismatchException e) {
				datos.nextLine();
				
			}
			
		}while(menuP !=7);
		
	
	}
	//mi metodo estatico necesita estar relacionado con el clase
	private static void imprimirDatos(Implementacion imp) {
		System.out.println("----------celulares registrados-------------");
		if (imp.lista.size()>0) {
			for(int i = 0; i< imp.lista.size();i++) {
				System.out.println("El celular "+i+"¨]de marca:"+imp.lista.get(i).getMarca());
				
			}
		}else {
			System.out.println("no hay celulares registrados ");
		}
		
	}

}

/*//mostrar
imp.mostrar();
//buscar
cell = imp.buscar(0);
System.out.println(cell);
// edistar
cell = imp.buscar(1);
cell.setColor("azul");
imp.editar(1, cell);
imp.mostrar();


// eliminar
imp.eliminar(0);
imp.mostrar();
// metodo personalizado
imp.contar();*/
