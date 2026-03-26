import com.google.gson.Gson;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LeerJSON {

	public static void main(String[] args) {
		//Leer el fichero
		Path path = Path.of("personas.json");
		
		try {
			String contenido = Files.readString(path);
			System.out.println(contenido);
			
			//Covertir JSON a array de personas
		     Gson gson = new Gson();
		     Persona[] personas = gson.fromJson(contenido, Persona[].class);
		    
		     for( Persona p : personas) {
		    	 System.out.println(p.getNombre() +" : " + p.getEdad());
		     }
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
