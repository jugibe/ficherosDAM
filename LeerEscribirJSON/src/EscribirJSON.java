import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class EscribirJSON {

	public static void main(String[] args) {

		Persona[] personas = { new Persona("Juan", 19), new Persona("Maria", 20), new Persona("Antonio", 35),
				new Persona("Rafa", 17), new Persona("Marta", 24) };

		// Crear Gson con formato bonito (opcional)
		Gson gson = new GsonBuilder().setPrettyPrinting().create();

		// Convertir array a JSON
		String json = gson.toJson(personas);
		System.out.println(json);
		
		//Escribir en un archivo
		Path path = Path.of("personas.json");
		try {
			Files.writeString(path, json, StandardOpenOption.CREATE);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

}
