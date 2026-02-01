package uo.cpm.modulo.model.juego;

import uo.cpm.modulo.model.juego.Casilla.TipoCasilla;

public class Tablero {
	
	public static final int DIM = 5;
	Casilla[] casillas;
	
	int posicionPremio;
	
	public Tablero() {
		casillas = new Casilla[DIM];
		for (int i = 0; i < DIM; i++)
			casillas[i] = new Casilla("Vacío", TipoCasilla.VACIO, "/img/casillaVacio.png");
		posicionPremio = colocaPremio();
	}
	
	private int colocaPremio() {
		int posicionPremio = (int) (Math.random() * DIM);
		
		casillas[posicionPremio] = new Casilla("Premio", TipoCasilla.PREMIO, "/img/casillaPremio.png");
		return posicionPremio;
	}
	
	public int getPosicionPremio() {
		return this.posicionPremio;
	}
	
	public Casilla[] getCasillas() {
		return casillas;
	}

	public String obtenerImagen(int i) {
		return casillas[i].getImagen();
	}
	
	public int getDimension() {
		return DIM;
	}

}
