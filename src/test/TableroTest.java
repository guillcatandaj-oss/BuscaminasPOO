package test;

import modelo.Tablero;

public class TableroTest {

	public static void main(String[] args) {

		Tablero tablero =
				new Tablero();

		if (tablero.getCasillas() != null) {

			System.out.println("TEST OK");

		} else {

			System.out.println("TEST ERROR");
		}
	}
}