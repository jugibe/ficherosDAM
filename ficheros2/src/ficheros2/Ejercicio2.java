package ficheros2;

import java.io.IOException;
import java.net.StandardSocketOptions;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ejercicio2 {

	public static void main(String[] args) {
		 
		Path pathRanking=Path.of("ranking.txt");
		Path path=Path.of("puntuaciones.txt");
		Map<String, Integer> puntuaciones=leerFichero(path);
		
		System.out.println(puntuaciones);
		//Vamos a ordenar el mapa por valor 
		List<Map.Entry<String, Integer>>lista=new ArrayList<Map.Entry<String, Integer>>(puntuaciones.entrySet());
		lista.sort((a,b)->b.getValue().compareTo(a.getValue()));
		System.out.println(lista);
		//Ahora escribirlo en el archivo llamado ranking.txt
		
		String lineasEscribir="";
		
		for(Map.Entry<String, Integer>msmp:lista) {
			
			lineasEscribir=lineasEscribir+msmp.getKey()+":"+msmp.getValue() + "\n";
			
		}
		try {
			Files.writeString(pathRanking, lineasEscribir, StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	private static Map<String, Integer> leerFichero(Path path) {
		HashMap<String, Integer> resultado=new HashMap <String, Integer>();
		try {
			if(!Files.exists(path)) {
				System.out.println("Fichero no encontrado");
				System.exit(0);
			}
			List<String> lineas = Files.readAllLines(path);
			for (String s:lineas) {
				String[] linea=s.split(":"); 
				if(!resultado.containsKey(linea[0])) {
					resultado.put(linea[0], Integer.parseInt(linea[1]));
				}else {
					resultado.put(linea[0], resultado.get(linea[0])+ Integer.parseInt(linea[1]));
				}
			}
		} catch (IOException e) {
			
		}
		return resultado;
	}
	
}
