import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LeerCSV {

	public static void main(String[] args) {
		
		//Vamos a leer un archivo de numeros separados por comas
		Path path = Path.of("Libro1.csv");
		try {
			List<String> resultados = Files.readAllLines(path);
			for(String s : resultados) {
				System.out.println(suma(s));
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	private static int suma(String s) {
	int suma = 0;
	String[] numero = s.split(",");
	for(String n : numero) {
		suma = suma + Integer.parseInt(n);
	}
		
		return suma;
	}

}
