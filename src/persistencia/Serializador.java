package persistencia;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import modelo.Tablero;

public class Serializador {

	public void guardarPartida(Tablero tablero) {

		try {

			ObjectOutputStream salida =
					new ObjectOutputStream(
							new FileOutputStream("partida.dat"));

			salida.writeObject(tablero);

			salida.close();

			System.out.println(
					"Partida guardada correctamente.");

		} catch (IOException e) {

			System.out.println(
					"Error al guardar partida.");
		}
	}

	public Tablero cargarPartida() {

		try {

			ObjectInputStream entrada =
					new ObjectInputStream(
							new FileInputStream("partida.dat"));

			Tablero tablero =
					(Tablero) entrada.readObject();

			entrada.close();

			return tablero;

		} catch (Exception e) {

			System.out.println(
					"Error al cargar partida.");

			return null;
		}
	}
}