package controlador;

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

		System.out.println("Coordenada ingresada: " + coordenada);
	}

	public static void main(String[] args) {

		JuegoControlador controlador = new JuegoControlador();

		controlador.iniciarJuego();
	}
}