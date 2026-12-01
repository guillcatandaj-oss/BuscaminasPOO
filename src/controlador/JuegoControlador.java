package controlador;

import modelo.CasillaMina;
import modelo.Tablero;
import vista.ConsolaVista;

public class JuegoControlador {

	private Tablero tablero;
	private ConsolaVista vista;

	public JuegoControlador() {
		tablero = new Tablero();
		vista = new ConsolaVista();
	}

	public void iniciarJuego() {

		vista.mostrarTablero(tablero);

		String coordenada = vista.leerCoordenada();

		if (!coordenadaValida(coordenada)) {

			System.out.println("Coordenada inválida.");

			return;
		}

		int fila = obtenerFila(coordenada);
		int columna = obtenerColumna(coordenada);

		if (tablero.obtenerCasilla(fila, columna) instanceof CasillaMina) {

			System.out.println("================================");
			System.out.println("GAME OVER");
			System.out.println("Has descubierto una mina.");
			System.out.println("================================");

			return;
		}

		tablero.obtenerCasilla(fila, columna).descubrir();

		System.out.println("Casilla descubierta correctamente.");
	}

	private boolean coordenadaValida(String coordenada) {

		if (coordenada.length() < 2 || coordenada.length() > 3) {
			return false;
		}

		char fila = coordenada.charAt(0);

		if (fila < 'A' || fila > 'J') {
			return false;
		}

		try {

			int columna = Integer.parseInt(coordenada.substring(1));

			return columna >= 1 && columna <= 10;

		} catch (NumberFormatException e) {

			return false;
		}
	}

	private int obtenerFila(String coordenada) {
		return coordenada.charAt(0) - 'A';
	}

	private int obtenerColumna(String coordenada) {
		return Integer.parseInt(coordenada.substring(1)) - 1;
	}

	public static void main(String[] args) {

		JuegoControlador controlador = new JuegoControlador();

		controlador.iniciarJuego();
	}
}