/*
 * Dado un fichero con líneas repetidas: 
hola 
adios 
hola 
hola 
adios 
Haz un programa que: 
1. Elimine duplicados 
2. Mantenga el orden original 
3. Sobrescriba el fichero 
Nivel extra 
● Ignorar mayúsculas/minúsculas 

 */

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio3 {

	
	public static void main(String[] args) {
		Path path=Path.of("fichero.txt");
		String linea="";
		List<String> resultado = new ArrayList<String>();
		
		try(BufferedReader br=Files.newBufferedReader(path)) {
			
			while((linea=br.readLine())!=null) {
				if(!resultado.contains(linea)) {
					resultado.add(linea);
				}
			}
			// Sobreescribir el fichero
			Files.write(path, resultado, StandardOpenOption.TRUNCATE_EXISTING);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		

	}

}
