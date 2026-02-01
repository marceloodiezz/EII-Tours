package uo.cpm.modulo.model.juego;

public class Casilla {
	
	public enum TipoCasilla { VACIO, PREMIO };
	
	private String nombre;
	private TipoCasilla tipoCasilla;
	private String imagen;
	
	public Casilla(String nombre, TipoCasilla tipoCasilla, String imagen) {
		this.nombre = nombre;
		this.tipoCasilla = tipoCasilla;
		this.imagen = imagen;
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
	
	public TipoCasilla getTipoCasilla() {
		return tipoCasilla;
	}

	public void setTipoCasilla(TipoCasilla tipoCasilla) {
		this.tipoCasilla = tipoCasilla;
	}

}
