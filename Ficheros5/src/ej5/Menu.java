package ej5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class Menu {
	private static Scanner tec= new Scanner(System.in);
	public static void main(String[] args) {
		
		
		int opcion=0;
		Path path= Path.of("alumnos.txt");
		do {
			System.out.println("1. Mostrar alumnos \r\n"
					+ "2. Añadir alumno \r\n"
					+ "3. Buscar por nombre \r\n"
					+ "4. Filtrar por grupo"
					+ "\n  0. Salir\n");
			opcion=tec.nextInt();
			tec.nextLine();
			
			switch(opcion) {
			
			case 0:
			System.out.println("Fin de programa");
			break;
			case 1:
				mostrarAlumnos(path);
				
				break;
			case 2:
				anadirAlumno(path);
				break;
			case 3:
				filtrarNombre(path);
				break;
			case 4:
				filtrarGrupo(path);
				break;
			default:
				break;
			}
			
		}while(opcion!=0);
	}

	private static void filtrarGrupo(Path path) {
		
		System.out.println("Introduce el grupo");
		String grupo= tec.nextLine();
		
		try {
			List<String>linea = Files.readAllLines(path);
			
			for(String s:linea) {
				
				String[] datosAlumno= s.split(";");
				
				if(datosAlumno[2].equalsIgnoreCase(grupo)) {
					System.out.println(" Nombre->" + datosAlumno[0]+" Edad->" + datosAlumno[1]+ " Grupo ->" +datosAlumno[2]);
				}
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	private static void filtrarNombre(Path path) {
		System.out.println("Introduce el nombre");
		String nombre= tec.nextLine();
		
		try {
			List<String>linea = Files.readAllLines(path);
			
			for(String s:linea) {
				
				String[] datosAlumno= s.split(";");
				
				if(datosAlumno[0].equalsIgnoreCase(nombre)) {
					System.out.println(" Nombre->" + datosAlumno[0]+" Edad->" + datosAlumno[1]+ " Grupo ->" +datosAlumno[2]);
				}
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	private static void anadirAlumno(Path path) {
		System.out.println("Introduce el nombre");
		String nombre= tec.nextLine();
		
		System.out.println("Introduce la edad");
		String edad= tec.nextLine();
		System.out.println("Introduce el grupo");
		String grupo= tec.nextLine();
		
		//Escribir el Alumno en el fichero
		String lineaFichero= nombre+";"+edad+";"+grupo+";\n";
		try {
			Files.writeString(path, lineaFichero,StandardOpenOption.APPEND);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	private static void mostrarAlumnos(Path path) {
	
		try {
			List<String> lineas= Files.readAllLines(path);
			
			for ( String s : lineas) {
				String [] datosAlumno= s.split(";");
				System.out.println(" Nombre->" + datosAlumno[0]+" Edad->" + datosAlumno[1]+ " Grupo ->" +datosAlumno[2]);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
