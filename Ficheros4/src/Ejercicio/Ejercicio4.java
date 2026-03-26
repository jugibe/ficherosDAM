package Ejercicio;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/*
 * Pide al usuario una palabra y muestra: 
1. Las líneas donde aparece 
2. Número de veces que aparece 
3. Número de línea 
   Nivel extra 
   	● Búsqueda sin distinguir mayúsculas
 */

public class Ejercicio4 {

	public static void main(String[] args) {
		String linea;
		Path path = Path.of("fichero.txt");
		Scanner sc = new Scanner(System.in);
		String palabraBuscar;
		int contadorLineas=1;
		int total=0;
		//Preguntar la palabra a buscar
		System.out.println("Introduce la palabra buscar");
		palabraBuscar= sc.nextLine();
		try(BufferedReader br=Files.newBufferedReader(path)){
			while((linea=br.readLine())!=null) {
				//Metodo que devuelve las veces que aparece la palabraBuscar en linea.
				int veces=vecesAparece(linea,palabraBuscar);
				System.out.println("la palabra " + palabraBuscar + " aparece " + veces + " vez en la linea " + contadorLineas);
				contadorLineas++;
				total=total+veces;
			}
			System.out.println("La palabra " + palabraBuscar + "Aparece un total de " + total + " ocasiones en el fichero");
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * linea es la linea en la que vamos a buscar palabraBuscar
	 * 
	 * @param linea
	 * @param palabraBuscar
	 * @return numero de veces que aparece palabraBuscar en linea.
	 */
	//Modificar este metodo para que cuente realmente las veces que aparece la palabra en la linea
	//Ahora solo cuenta uno si esta.
	
	private static int vecesAparece(String linea, String palabraBuscar) {
			
		int contador=0;//Contar las vecds que aparece la palabra
		String[] palabras =linea.split("[ ,.:;]");//palabras que componen la linea
		//recorro las palabras y veo si coinciden con la palabra a buscar
		for(String s:palabras){
			if(s.equalsIgnoreCase(palabraBuscar)) {contador ++;}
		}
		return contador;
	}
}
