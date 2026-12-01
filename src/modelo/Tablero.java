package modelo;

import java.io.Serializable;
import java.util.Random;

/**
 * Representa el tablero principal del juego.
 */
public class Tablero implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final int NUMERO_MINAS = 10;

	private Casilla[][] casillas;

	public Tablero() {
		casillas = new Casilla[10][10];
		inicializarTablero();
		colocarMinas();
		calcularMinasAdyacentes();
	}

	private void inicializarTablero() {

		for (int fila = 0; fila < 10; fila++) {

			for (int columna = 0; columna < 10; columna++) {

				casillas[fila][columna] = new CasillaNormal();

			}
		}
	}

	private void colocarMinas() {

		Random random = new Random();

		int minasColocadas = 0;

		while (minasColocadas < NUMERO_MINAS) {

			int fila = random.nextInt(10);
			int columna = random.nextInt(10);

			if (!(casillas[fila][columna] instanceof CasillaMina)) {

				casillas[fila][columna] = new CasillaMina();

				minasColocadas++;

			}
		}
	}

	private void calcularMinasAdyacentes() {

		for (int fila = 0; fila < 10; fila++) {

			for (int columna = 0; columna < 10; columna++) {

				if (casillas[fila][columna] instanceof CasillaNormal) {

					int minas = contarMinasAlrededor(fila, columna);

					((CasillaNormal) casillas[fila][columna])
							.setMinasAlrededor(minas);
				}
			}
		}
	}

	private int contarMinasAlrededor(int fila, int columna) {

		int contador = 0;

		for (int i = fila - 1; i <= fila + 1; i++) {

			for (int j = columna - 1; j <= columna + 1; j++) {

				if (i >= 0 && i < 10 && j >= 0 && j < 10) {

					if (casillas[i][j] instanceof CasillaMina) {

						contador++;

					}
				}
			}
		}

		return contador;
	}

	public Casilla obtenerCasilla(int fila, int columna) {

		return casillas[fila][columna];

	}

	public void marcarCasilla(int fila, int columna) {

		Casilla casilla = casillas[fila][columna];

		if (casilla.isMarcada()) {

			casilla.desmarcar();

		} else {

			casilla.marcar();

		}
	}

	public Casilla[][] getCasillas() {
		return casillas;
	}

	public void setCasillas(Casilla[][] casillas) {
		this.casillas = casillas;
	}
}