package uo.cpm.modulo.service;

import java.util.Locale;
import java.util.ResourceBundle;

import uo.cpm.modulo.model.alojamiento.*;
import uo.cpm.modulo.model.juego.*;
import uo.cpm.modulo.model.parqueTematico.*;
import uo.cpm.modulo.model.reserva.*;


public class EIITours {
	
	private Locale localizacion;
	private ResourceBundle textos;
	
	private CatalogoAlojamientos catalogoAlojamientos;
	private final String ficheroAlojamientos;
	
	private CatalogoParques catalogoParques;
	private final String ficheroParques;
	
	private Reserva reservaActual;
	
	private Juego juego;
	
	private ParqueTematico parqueEnOferta;
    public static final double DESCUENTO_OFERTA = 0.15;
    
    public EIITours() {
    	this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		this.textos = ResourceBundle.getBundle("rcs/textos", localizacion);
		
    	this.ficheroParques = textos.getString("app.ficheroParques");
        this.ficheroAlojamientos = textos.getString("app.ficheroAlojamientos");
        
    	inicializarAplicacion();
    }
    
    public void inicializarAplicacion() {
    	catalogoAlojamientos = new CatalogoAlojamientos(ficheroAlojamientos);
    	
    	catalogoParques = new CatalogoParques(ficheroParques);
    	
    	reservaActual = new Reserva();
    	
    	juego = new Juego();
    	
    	seleccionarParqueEnOferta();
    	marcarParqueEnOferta();
    }
    
    
    /******************************/
	/** METODOS PARQUE EN OFERTA **/
    
    private void seleccionarParqueEnOferta() {
    	ParqueTematico[] parques = catalogoParques.getParques();
    	
    	if (parques.length > 0) {
    		int i = (int) (Math.random() * parques.length);
    		parqueEnOferta = parques[i];
    	}
    }
    
    private void marcarParqueEnOferta() {
    	if (parqueEnOferta == null)
    		return;
    	
    	String codigoOferta = parqueEnOferta.getCodigoParque();
    	
    	ParqueTematico[] parques = catalogoParques.getParques();
    	for (ParqueTematico parque : parques)
    		parque.setEnOferta(parque.getCodigoParque().contentEquals(codigoOferta));
    	
    	Alojamiento[] alojamientos = catalogoAlojamientos.getAlojamientos();
    	for (Alojamiento alojamiento : alojamientos)
    		alojamiento.setEnOferta(alojamiento.getCodigoParque().contentEquals(codigoOferta));
    }

    public ParqueTematico getParqueEnOferta() {
    	return parqueEnOferta;
    }
    
    public int getOferta() {
    	return (int)(DESCUENTO_OFERTA*100);
    }

    
    /***********************************/
	/** METODOS CATALOGO ALOJAMIENTOS **/
    
    private void limpiarCatalogoAlojamientos() {
		this.catalogoAlojamientos = new CatalogoAlojamientos(ficheroAlojamientos);
		marcarParqueEnOferta();
	}
	
	public Alojamiento[] getAlojamientos() {
		return catalogoAlojamientos.getAlojamientos();
	}
	
	public Alojamiento getAlojamiento(int pos) {
		return catalogoAlojamientos.getAlojamientos()[pos];
	}
	
	public int getNumAlojamientos() {
		return catalogoAlojamientos.getAlojamientos().length;
	}
	
	public int getMaxPrecioAlojamientos() {
		return catalogoAlojamientos.getMaxPrecio();
	}
	
	public int getMinPrecioAlojamientos() {
		return catalogoAlojamientos.getMinPrecio();
	}
	
	public int getMaxPrecioAlojamientosFiltrado() {
		return catalogoAlojamientos.getMaxPrecioFiltrado();
	}
	
	public void setMaxPrecioAlojamientosFiltrado(int value) {
		catalogoAlojamientos.setMaxPrecioFiltrado(value);
	}
	
	public String getNombreAlojamientosFiltrado() {
		return catalogoAlojamientos.getNombreFiltrado();
	}
	
	public void setNombreAlojamientosFiltrado(String nombre) {
		catalogoAlojamientos.setNombreFiltrado(nombre);
	}
	
	public String[] getTiposAlojamientosDisponibles() {
		return catalogoAlojamientos.getTiposDisponibles();
	}
	
	public String getTiposAlojamientosFiltrados() {
		return catalogoAlojamientos.getTiposFiltrados();
	}
	
	public void setTiposAlojamientosFiltrados(String tipos) {
		catalogoAlojamientos.setTiposFiltrados(tipos);
	}
	
	public String getCodigoParqueAlojamientosFiltrado() {
		return catalogoAlojamientos.getCodigoParqueFiltrado();
	}
	
	public void setCodigoParqueAlojamientosFiltrado(String codigoParque) {
	    catalogoAlojamientos.setCodigoParqueFiltrado(codigoParque);
	    actualizarNombreParqueReserva();
	}

	public void limpiarCodigoParqueAlojamientosFiltrado() {
	    catalogoAlojamientos.setCodigoParqueFiltrado("");
	}
	
	
	/****************************************/
	/** METODOS CATALOGO PARQUES TEMATICOS **/
	
	private void limpiarCatalogoParques() {
		this.catalogoParques = new CatalogoParques(ficheroParques);
		marcarParqueEnOferta();
	}
	
	public ParqueTematico[] getParquesTematicos() {
		return catalogoParques.getParques();
	}
	
	public ParqueTematico getParqueTematico(int pos) {
		return catalogoParques.getParques()[pos];
	}
	
	public int getNumParquesTematicos() {
		return catalogoParques.getParques().length;
	}
	
	public int getMaxPrecioAdultosParques() {
		return catalogoParques.getMaxPrecioAdultos();
	}
	
	public int getMinPrecioAdultosParques() {
		return catalogoParques.getMinPrecioAdultos();
	}
	
	public int getMaxPrecioParquesFiltrado() {
		return catalogoParques.getMaxPrecioAdultosFiltrado();
	}
	
	public void setMaxPrecioAdultosParquesFiltrado(int value) {
		catalogoParques.setMaxPrecioAdultosFiltrado(value);
	}
	
	public String getNombreParquesFiltrado() {
		return catalogoParques.getNombreFiltrado();
	}
	
	public void setNombreParquesFiltrado(String nombre) {
		catalogoParques.setNombreFiltrado(nombre);
	}
	
	public String[] getPaisesParquesDisponibles() {
		return catalogoParques.getPaisesDisponibles();
	}
	
	public String getPaisParquesFiltrados() {
		return catalogoParques.getPaisesFiltrados();
	}
	
	public void setPaisesParquesFiltrados(String paises) {
		catalogoParques.setPaisesFiltrados(paises);
	}
	
	public String getCodigoParqueParquesFiltrado() {
		return catalogoParques.getCodigoParqueFiltrado();
	}
	
	public void setCodigoParqueParquesFiltrado(String codigoParque) {
		catalogoParques.setCodigoParqueFiltrado(codigoParque);
	}

	public void limpiarCodigoParqueParquesFiltrado() {
		catalogoParques.setCodigoParqueFiltrado("");
	}
	
	
	/*********************/
	/** METODOS RESERVA **/
	
	public Reserva getReserva() {
		return reservaActual;
	}
	
	public void limpiarReserva() {
		reservaActual.limpiarReserva();
	}
	
	public void nuevaReservaParque() {
		limpiarCatalogoParques();
		reservaActual.nuevaReservaParque();
	}
	
	public void reiniciarDatosReservaParque() {
		reservaActual.reiniciarDatosReservaParque();
	}
	
	public void eliminarReservaParque() {
		reservaActual.eliminarReservaParque();
	}
	
	public boolean hayReservaParque() {
		return reservaActual.hayReservaParque();
	}
	
	public ReservaParque getReservaParque() {
		return reservaActual.getReservaParque();
	}
	
	public boolean comprobarReservaParqueVacia() {
		return reservaActual.comprobarReservaParqueVacia();
	}
	
	public double getPrecioReservaParque() {
		return reservaActual.getPrecioReservaParque();
	}
	
	public double getPrecioReservaParqueFinal() {
	    return reservaActual.getPrecioReservaParqueFinal();
	}
	
	public ParqueTematico getParqueTematicoEscogido() {
		return reservaActual.getReservaParque().getParque();
	}
	
	public void setParqueTematicoEscogido(ParqueTematico parque) {
		reservaActual.getReservaParque().setParque(parque);
	}
	
	public boolean isReservaParqueEnProceso() {
		return reservaActual.isReservaParqueEnProceso();
	}
	
	public void marcarReservaParqueEnProceso(boolean estado) {
		reservaActual.marcarReservaParqueEnProceso(estado);
	}
	
	public boolean isReservaParqueFinalizada() {
		return reservaActual.isReservaParqueFinalizada();
	}
	
	public void marcarReservaParqueFinalizada(boolean estado) {
		reservaActual.marcarReservaParqueFinalizada(estado);
	}
	
	public void nuevaReservaAlojamiento() {
		limpiarCatalogoAlojamientos();
		reservaActual.nuevaReservaAlojamiento();
	}
	
	public void reiniciarDatosReservaAlojamiento() {
		reservaActual.reiniciarDatosReservaAlojamiento();
	}
	
	public void eliminarReservaAlojamiento() {
		reservaActual.eliminarReservaAlojamiento();
	}
	
	public boolean hayReservaAlojamiento() {
		return reservaActual.hayReservaAlojamiento();
	}
	
	public ReservaAlojamiento getReservaAlojamiento() {
		return reservaActual.getReservaAlojamiento();
	}
	
	public boolean comprobarReservaAlojamientoVacia() {
		return reservaActual.comprobarReservaAlojamientoVacia();
	}
	
	public double getPrecioReservaAlojamiento() {
		return reservaActual.getPrecioReservaAlojamiento();
	}

	public double getPrecioReservaAlojamientoFinal() {
	    return reservaActual.getPrecioReservaAlojamientoFinal();
	}
	
	public Alojamiento getAlojamientoEscogido() {
		return reservaActual.getReservaAlojamiento().getAlojamiento();
	}
	
	public void setAlojamientoEscogido(Alojamiento alojamiento) {
		reservaActual.getReservaAlojamiento().setAlojamiento(alojamiento);
	}
	
	public boolean isReservaAlojamientoEnProceso() {
		return reservaActual.isReservaAlojamientoEnProceso();
	}
	
	public void marcarReservaAlojamientoEnProceso(boolean estado) {
		reservaActual.marcarReservaAlojamientoEnProceso(estado);
	}
	
	public boolean isReservaAlojamientoFinalizada() {
		return reservaActual.isReservaAlojamientoFinalizada();
	}
	
	public void marcarReservaAlojamientoFinalizada(boolean estado) {
		reservaActual.marcarReservaAlojamientoFinalizada(estado);
	}
	
	public double getPrecioBruto() {
		return reservaActual.getPrecioBruto();
	}
	
	public double getDescuentoOferta() {
		return reservaActual.getDescuentoOferta();
	}
	
	public double getPrecioFinal() {
		return reservaActual.getPrecioFinal();
	}
	
	public boolean aplicaOferta() {
		return reservaActual.aplicaOferta();
	}
	
	public void registrarDatosCliente(String nombreYApellidos, String idCliente, String comentarios) {
		reservaActual.registrarDatosCliente(nombreYApellidos, idCliente, comentarios);
	}
	
	public void registrarReserva() {
		reservaActual.registrarReserva();
	}
	
	public void limpiarFiltrosCodigoParque() {
	    limpiarCodigoParqueAlojamientosFiltrado();
	    limpiarCodigoParqueParquesFiltrado();
	}
	
	public void actualizarNombreParqueReserva() {
	    String nombreParque = null;

	    if (hayReservaParque()) {
	        nombreParque = getReservaParque().getParque().getDenominacion();
	    }
	    
	    else if (hayReservaAlojamiento()) {
	        String codigoParque = getReservaAlojamiento().getAlojamiento().getCodigoParque();
	        ParqueTematico parque = catalogoParques.getParquePorCodigo(codigoParque);
	        System.out.println(codigoParque + " - " + parque.getCodigoParque());
	        nombreParque = parque.getDenominacion();
	    }

	    reservaActual.setNombreParqueReserva(nombreParque);
	}
	
	public boolean isUltimaReservaParque() {
		return reservaActual.isUltimaReservaParque();
	}
	
	public boolean isUltimaReservaAlojamiento() {
		return reservaActual.isUltimaReservaAlojamiento();
	}
	
	/*******************/
	/** METODOS JUEGO **/
	
	public Juego getJuego()	{
		return juego;
	}
	
	public void descubrirCasilla(int i) {
		juego.descubrir(i);
	}
	
	public boolean isFinJuego() {
		return juego.isFinJuego();
	}
	
	public boolean isPremioConseguido() {
		reservaActual.setBonoSiguienteOferta(juego.isPremioConseguido());
		return juego.isPremioConseguido();
	}
	
	public String obtenerImagenCasilla(int i) {
		return juego.obtenerImagen(i);
	}

}
