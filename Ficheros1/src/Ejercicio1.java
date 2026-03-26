/*Manuel Loren Ferrer 
 * 23/03/2026
 * Dispones de un fichero usuarios.txt con formato: 
usuario:password 
ana:1234 
juan:abcd 
Haz un programa que: 
1. Pida usuario y contraseña 
2. Compruebe si existe en el fichero 
3. Permita 3 intentos 
4. Si falla, mostrar error */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {

		Scanner tec = new Scanner(System.in);
		// Pedimos usuario y contraseña

		Path path = Path.of("usuarios.txt");
		int contador = 0;
		boolean comprobarUser = false;
		while (contador < 3 && !comprobarUser) {

			System.out.println("Introduce el nombre");
			String nombre = tec.nextLine();

			System.out.println("Introduce la contraseña");
			String contrasena = tec.nextLine();

			if (comprobarUser(path, nombre, contrasena)) {
				System.out.println("Usuario encontrado");
				comprobarUser = true;
			} else {
				System.out.println("Usuario no encontrado");
				contador++;
			}
		}
	}

	public static boolean comprobarUser(Path path, String nombre, String contrasena) {

		try {
			if(!Files.exists(path)) {
				System.out.println("Fichero no encontrado");
				System.exit(0);
			}
			List<String> lineas = Files.readAllLines(path);
			for (String s : lineas) {
				String[] lineaFichero = s.split(":");

				if (nombre.equals(lineaFichero[0]) && contrasena.equals(lineaFichero[1])) {
					return true;
				}
			}
		} catch (IOException e) {

			e.printStackTrace();
		}

		return false;

	}
}
