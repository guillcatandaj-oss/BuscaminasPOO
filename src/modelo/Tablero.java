package modelo;

import java.io.Serializable; 

// Representa el tablero principal del juego

public class Tablero implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Casilla [][] casillas;
	public Tablero () {
		casillas = new Casilla [10][10];
		inicializarTablero();
	}
	
	private void inicializarTablero() {
		for (int fila = 0; fila < 10; fila++) {
			for (int columna =0; columna < 10; columna++) {
				casillas[fila][columna] = new CasillaNormal();
			}
		}
	}

	public Casilla[][] getCasilla() {
		return casillas;
	}
	
	public void serCasillas(Casilla[][] casillas) {
		this.casillas = casillas;
	}
	
	
}
