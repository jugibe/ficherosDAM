import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class Ejercicio1Escribir {

	public static void main(String[] args) {

		Scanner tec = new Scanner(System.in);
		// Pedimos usuario y contraseña
		String user;
		String pass;
		Path path = Path.of("usuarios.txt");
		
		System.out.println("Introduce un usuario");
		user = tec.nextLine();
		System.out.println("Introduce una contraseña");
		pass = tec.nextLine();
		
		String linea = user + ":" + pass + "\n";
		
		try {
			Files.writeString(path, linea, StandardCharsets.UTF_8, StandardOpenOption.APPEND, StandardOpenOption.CREATE);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Fin de programa");
	}

}
