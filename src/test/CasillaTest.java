package test;

import modelo.CasillaNormal;

public class CasillaTest {

	public static void main(String[] args) {

		CasillaNormal casilla =
				new CasillaNormal();

		casilla.descubrir();

		if (casilla.isDescubierta()) {

			System.out.println("TEST OK");

		} else {

			System.out.println("TEST ERROR");
		}
	}
}