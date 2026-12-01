package vista;

import java.util.Scanner;

import modelo.Casilla;
import modelo.Tablero;

public class ConsolaVista {

	private Scanner scanner;

	public ConsolaVista() {
		scanner = new Scanner(System.in);
	}

	public void mostrarTablero(Tablero tablero) {

		Casilla[][] casillas = tablero.getCasillas();

		System.out.println();

		System.out.print("   ");

		for (int i = 1; i <= 10; i++) {
			System.out.print(i + " ");
		}

		System.out.println();

		for (int fila = 0; fila < 10; fila++) {

			System.out.print((char) ('A' + fila) + "  ");

			for (int columna = 0; columna < 10; columna++) {

				Casilla casilla = casillas[fila][columna];

				if (casilla.isMarcada()) {

					System.out.print("F ");

				} else if (!casilla.isDescubierta()) {

					System.out.print("* ");

				} else {

					System.out.print(casilla.mostrarContenido() + " ");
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