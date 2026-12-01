package vista;

import java.util.Scanner;

import modelo.Casilla;
import modelo.CasillaMina;
import modelo.CasillaNormal;
import modelo.Tablero;

public class ConsolaVista {

	private Scanner scanner;

	public ConsolaVista() {
		scanner = new Scanner(System.in);
	}

	public void mostrarTablero(Tablero tablero) {

		Casilla[][] casillas = tablero.getCasilla();

		System.out.println();

		for (int fila = 0; fila < 10; fila++) {

			for (int columna = 0; columna < 10; columna++) {

				if (casillas[fila][columna] instanceof CasillaMina) {

					System.out.print(" X ");

				} else {

					CasillaNormal casilla =
							(CasillaNormal) casillas[fila][columna];

					System.out.print(" "
							+ casilla.getMinasAlrededor()
							+ " ");
				}
			}

			System.out.println();
		}
	}

	public String leerCoordenada() {

		System.out.print("\nIngrese una coordenada (ejemplo A5): ");

		return scanner.nextLine().toUpperCase();
	}
}