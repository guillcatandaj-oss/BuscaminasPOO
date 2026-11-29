package vista;

import modelo.Casilla;
import modelo.CasillaMina;
import modelo.CasillaNormal;
import modelo.Tablero;

public class ConsolaVista {
	public void mostrarTablero(Tablero tablero) {
		Casilla[][] casillas = tablero.getCasilla();
		
		System.out.println();
		
		for (int fila = 0; fila < 10; fila++) {
			for (int columna = 0; columna < 10; columna++) {
				if (casillas [fila][columna] instanceof CasillaMina) {
					
				
				System.out.print("X");
				
			} else {
				
				CasillaNormal casilla = (CasillaNormal) casillas [fila][columna];
				 
				System.out.print("" + casilla.getMinasAlrededor()+ "");
				
			}
		}
		
		System.out.println();
		
		
		}
	}
	
}
