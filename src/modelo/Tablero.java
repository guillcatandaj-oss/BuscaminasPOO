package modelo;

import java.io.Serializable; 
import java.util.Random;

// Representa el tablero principal del juego

public class Tablero implements Serializable {
	
	private static final long serialVersionUID = 1L;
	private static final int NUMERO_MINAS = 10;
	
	private Casilla [][] casillas;
	public Tablero () {
		casillas = new Casilla [10][10];
		inicializarTablero();
		colocarMinas();
	}
	
	private void inicializarTablero() {
		for (int fila = 0; fila < 10; fila++) {
			for (int columna =0; columna < 10; columna++) {
				casillas[fila][columna] = new CasillaNormal();
			}
		}
	}
	
	private void colocarMinas () {
		Random random = new Random();
			int minasColocadas = 0;
			while (minasColocadas < NUMERO_MINAS ) {
				
				int fila = random.nextInt(10);
				int columna = random.nextInt(10);
				if (!(casillas[fila][columna] instanceof CasillaMina)) {
					casillas[fila][columna]=new CasillaMina();
					minasColocadas++;
				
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
