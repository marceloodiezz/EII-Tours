package uo.cpm.modulo.model.juego;

import uo.cpm.modulo.model.juego.Casilla.TipoCasilla;

public class Juego {
	
	private Tablero tablero;
	private Casilla casillaDescubierta;
	private boolean finJuego;
	private boolean premioConseguido;

	public Juego() {
		inicializarJuego();
	}

	public void inicializarJuego() {
		tablero = new Tablero();
		casillaDescubierta = null;
		finJuego = false;
		premioConseguido = false;
	}

	public Tablero getTablero() {
		return tablero;
	}

	public Casilla getCasillaDescubierta() {
		return casillaDescubierta;
	}

	public void setCasillaDescubierta(Casilla casillaDescubierta) {
		this.casillaDescubierta = casillaDescubierta;
	}
	
	public boolean isFinJuego() {
		return finJuego;
	}
	
	public boolean isPremioConseguido() {
		return premioConseguido;
	}

	public void descubrir(int i) {
		setCasillaDescubierta(tablero.getCasillas()[i]);
		TipoCasilla casilla = getCasillaDescubierta().getTipoCasilla();
		
		switch(casilla) {
			case VACIO:
				finJuego = true;
				premioConseguido = false;
				break;
			
			case PREMIO:
				finJuego = true;
				premioConseguido = true;
				break;
		}
	}

	public String obtenerImagen(int i) {
		return getTablero().obtenerImagen(i);
	}

}
