package controlador;

import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;
import modelo.Casilla;
import modelo.CasillaMina;
import modelo.Tablero;
import vista.ConsolaVista;
import excepciones.CasillaMarcadaException;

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

		try {

			validarCoordenada(coordenada);

		} catch (CoordenadaInvalidaException e) {

			System.out.println(e.getMessage());

			return;
		}

		int fila = obtenerFila(coordenada);
		int columna = obtenerColumna(coordenada);

		Casilla casilla =
				tablero.obtenerCasilla(
						fila,
						columna);
		try {

			validarCasillaMarcada(casilla);

		} catch (CasillaMarcadaException e) {

			System.out.println(
					e.getMessage());

			return;
		}

		try {

			descubrirCasilla(casilla);

		} catch (CasillaYaDescubiertaException e) {

			System.out.println(e.getMessage());

			return;
		}

		if (casilla instanceof CasillaMina) {

			System.out.println("========================");
			System.out.println("GAME OVER");
			System.out.println("Has descubierto una mina.");
			System.out.println("========================");

			return;
		}

		tablero.descubrirCasillasVacias(
				fila,
				columna);

		if (tablero.verificarVictoria()) {

			System.out.println("=====================");
			System.out.println("¡FELICIDADES!");
			System.out.println("HAS GANADO");
			System.out.println("=====================");

			return;
		}

		System.out.println(
				"Casilla descubierta correctamente.");

		vista.mostrarTablero(tablero);
	}

	private void descubrirCasilla(
			Casilla casilla)
			throws CasillaYaDescubiertaException {

		if (casilla.isDescubierta()) {

			throw new CasillaYaDescubiertaException(
					"La casilla ya fue descubierta.");
		}

		casilla.descubrir();
	}

	private void validarCoordenada(
			String coordenada)
			throws CoordenadaInvalidaException {

		if (!coordenadaValida(coordenada)) {

			throw new CoordenadaInvalidaException(
					"Coordenada inválida.");
		}
	}
	
	private void validarCasillaMarcada(
			Casilla casilla)
			throws CasillaMarcadaException {

		if (casilla.isMarcada()) {

			throw new CasillaMarcadaException(
					"La casilla está marcada.");
		}
	}
	
	private boolean coordenadaValida(
			String coordenada) {

		if (coordenada.length() < 2
				|| coordenada.length() > 3) {

			return false;
		}

		char fila = coordenada.charAt(0);

		if (fila < 'A' || fila > 'J') {

			return false;
		}

		try {

			int columna =
					Integer.parseInt(
							coordenada.substring(1));

			return columna >= 1
					&& columna <= 10;

		} catch (NumberFormatException e) {

			return false;
		}
	}

	private int obtenerFila(
			String coordenada) {

		return coordenada.charAt(0) - 'A';
	}

	private int obtenerColumna(
			String coordenada) {

		return Integer.parseInt(
				coordenada.substring(1)) - 1;
	}

	public static void main(
			String[] args) {

		JuegoControlador controlador =
				new JuegoControlador();

		controlador.iniciarJuego();
	}
}