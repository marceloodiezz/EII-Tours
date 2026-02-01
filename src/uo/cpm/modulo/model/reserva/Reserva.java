package uo.cpm.modulo.model.reserva;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import uo.cpm.modulo.service.EIITours;
import uo.cpm.modulo.util.FileUtil;


public class Reserva {
	
	private ReservaParque reservaParque;
	private ReservaAlojamiento reservaAlojamiento;
	
	private String nombreYApellidosCliente;
	private String idCliente;
	private String comentarios;
	private String fechaReserva;
	private String nombreParqueReserva;
	
	private boolean bonoSiguienteReserva;
	
	private enum UltimaReserva {PARQUE, ALOJAMIENTO};
	private UltimaReserva ultimaReserva;
	
	public Reserva() {
		inicializarReserva();
	}
	
	private void inicializarReserva() {
		this.reservaParque = null;
		this.reservaAlojamiento = null;
		
		this.nombreYApellidosCliente = "";
		this.idCliente = "";
		this.comentarios = "";
		setFechaReserva();
		nombreParqueReserva = "";
		
		bonoSiguienteReserva = false;
		ultimaReserva = null;
	}
	
	public void limpiarReserva() {
		inicializarReserva();
	}
	
	public UltimaReserva getUltimaReserva() {
		return ultimaReserva;
	}
	
	public boolean isUltimaReservaParque() {
		return ultimaReserva.equals(UltimaReserva.PARQUE);
	}
	
	public boolean isUltimaReservaAlojamiento() {
		return ultimaReserva.equals(UltimaReserva.ALOJAMIENTO);
	}
	
	/** MÉTODOS RESERVA PARQUE **/
	
	public void nuevaReservaParque() {
		this.reservaParque = new ReservaParque();
		this.ultimaReserva = UltimaReserva.PARQUE;
	}
	
	public void reiniciarDatosReservaParque() {
		reservaParque.reiniciarDatosReservaParque();
	}
	
	public void eliminarReservaParque() {
		this.reservaParque = null;
		this.ultimaReserva = null;
	}
	
	public boolean hayReservaParque() {
		return reservaParque != null;
	}
	
	public ReservaParque getReservaParque() {
		return reservaParque;
	}
	
	public boolean comprobarReservaParqueVacia() {
		return reservaParque.comprobarReservaParqueVacia();
	}
	
	public double getPrecioReservaParque() {
		if(reservaParque == null)
			return 0.0;
		
		return reservaParque.calcularImporte();
	}
	
	public double getPrecioReservaParqueFinal() {
		double bruto = getPrecioReservaParque();

	    if (hayReservaParque() &&
	    		reservaParque.getParque() != null &&
	    		reservaParque.getParque().isEnOferta())
	    	return bruto * (1 - EIITours.DESCUENTO_OFERTA);

	    return bruto;
	}
	
	public boolean isReservaParqueEnProceso() {
		return reservaParque.isReservaEnProceso();
	}
	
	public void marcarReservaParqueEnProceso(boolean estado) {
		reservaParque.marcarReservaEnProceso(estado);
	}
	
	public boolean isReservaParqueFinalizada() {
		return reservaParque.isReservaFinalizada();
	}
	
	public void marcarReservaParqueFinalizada(boolean estado) {
		reservaParque.marcarReservaFinalizada(estado);
	}
	
	
	/** MÉTODOS RESERVA ALOJAMIENTOS **/
	
	public void nuevaReservaAlojamiento() {
		this.reservaAlojamiento = new ReservaAlojamiento();
		this.ultimaReserva = UltimaReserva.ALOJAMIENTO;
	}
	
	public void reiniciarDatosReservaAlojamiento() {
		reservaAlojamiento.reiniciarDatosReservaAlojamiento();
	}
	
	public void eliminarReservaAlojamiento() {
		this.reservaAlojamiento = null;
		this.ultimaReserva = null;
	}
	
	public boolean hayReservaAlojamiento() {
		return reservaAlojamiento != null;
	}
	
	public ReservaAlojamiento getReservaAlojamiento() {
		return reservaAlojamiento;
	}
	
	public boolean comprobarReservaAlojamientoVacia() {
		return reservaAlojamiento.comprobarReservaAlojamientoVacia();
	}
	
	public double getPrecioReservaAlojamiento() {
		if(reservaAlojamiento == null)
			return 0.0;
		
		return reservaAlojamiento.calcularImporte();
	}
	
	public double getPrecioReservaAlojamientoFinal() {
		double bruto = getPrecioReservaAlojamiento();

		if (hayReservaAlojamiento() &&
	    		reservaAlojamiento.getAlojamiento() != null &&
	    		reservaAlojamiento.getAlojamiento().isEnOferta())
			return bruto * (1 - EIITours.DESCUENTO_OFERTA);

		return bruto;
	}
	
	public boolean isReservaAlojamientoEnProceso() {
		return reservaAlojamiento.isReservaEnProceso();
	}
	
	public void marcarReservaAlojamientoEnProceso(boolean estado) {
		reservaAlojamiento.marcarReservaEnProceso(estado);
	}
	
	public boolean isReservaAlojamientoFinalizada() {
		return reservaAlojamiento.isReservaFinalizada();
	}
	
	public void marcarReservaAlojamientoFinalizada(boolean estado) {
		reservaAlojamiento.marcarReservaFinalizada(estado);
	}
	
	
	/** MÉTODOS RESERVA GENERAL **/
	
	public String getNombreYApellidosCliente() {
		return nombreYApellidosCliente;
	}

	public String getIdCliente() {
		return idCliente;
	}

	public String getComentarios() {
		return comentarios;
	}
	
	private boolean hayComentarios() {
		if(comentarios.isBlank() || comentarios.isEmpty())
			return false;
		return true;
	}

	public String getFechaReserva() {
		return fechaReserva;
	}

	public void setFechaReserva() {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Calendar calendar = Calendar.getInstance();
		
		this.fechaReserva = sdf.format(calendar.getTime());
	}
	
	public String getNombreParqueReserva() {
	    return this.nombreParqueReserva;
	}
	
	public void setNombreParqueReserva(String nombreParqueReserva) {
	    this.nombreParqueReserva = nombreParqueReserva;
	}
	
	public boolean comprobarReservaVacia() {
		return reservaParque == null && reservaAlojamiento == null;
	}

	public double getPrecioBruto() {
		return getPrecioReservaParque() + getPrecioReservaAlojamiento();
	}
	
	public double getDescuentoOferta() {
		double descuentoParque = 0.0;
		double descuentoAlojamiento = 0.0;

		if (hayReservaParque() &&
				reservaParque.getParque() != null &&
				reservaParque.getParque().isEnOferta())
			descuentoParque = getPrecioReservaParque() * EIITours.DESCUENTO_OFERTA;

		if (hayReservaAlojamiento() &&
	    		reservaAlojamiento.getAlojamiento() != null &&
	    		reservaAlojamiento.getAlojamiento().isEnOferta())
	        descuentoAlojamiento = getPrecioReservaAlojamiento() * EIITours.DESCUENTO_OFERTA;

	    return descuentoParque + descuentoAlojamiento;
	}
	
	public double getPrecioFinal() {
		return getPrecioReservaParqueFinal() + getPrecioReservaAlojamientoFinal();
	}
	
	public boolean aplicaOferta() {
		if (comprobarReservaVacia())
			return false;
		
		if (hayReservaParque() &&
				reservaParque.getParque() != null &&
				reservaParque.getParque().isEnOferta())
			return true;
		
		if (hayReservaAlojamiento() && 
				reservaAlojamiento.getAlojamiento() != null && 
				reservaAlojamiento.getAlojamiento().isEnOferta())
			return true;
		
		return false;
	}
	
	public void registrarDatosCliente(String nombreYApellidos, String idCLiente, String comentarios) {
		this.nombreYApellidosCliente = nombreYApellidos;
		this.idCliente = idCLiente;
		this.comentarios = comentarios;
	}

	public String generarNombreReserva() {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		Calendar calendar = Calendar.getInstance();
		
	    return idCliente + "_" + sdf.format(calendar.getTime());
	}
	
	public void setBonoSiguienteOferta(boolean estado) {
		this.bonoSiguienteReserva = estado;
	}
	
	public void registrarReserva() {
		FileUtil.saveToFile(this);
	}
	
	public String getInformacionActual() {
		StringBuilder sbReserva = new StringBuilder();
		
		sbReserva.append("VIAJES EII-TOURS\n\n");
		
		sbReserva.append("--------------------------------------------------------------------------------------\n");
		sbReserva.append("DATOS DE LA RESERVA ACTUAL\n");
		sbReserva.append("--------------------------------------------------------------------------------------\n");
		
		if(hayReservaParque())
			sbReserva.append(reservaParque.toString());
		if(hayReservaAlojamiento())
			sbReserva.append(reservaAlojamiento.toString());
		
		sbReserva.append("\n**** IMPORTE RESERVA ****\n");
		if(hayReservaParque())
			sbReserva.append(String.format("Entradas:\t\t\t %.2f \u20AC\n", getPrecioReservaParque()));
		if(hayReservaAlojamiento())
			sbReserva.append(String.format("Alojamiento:\t\t\t %.2f \u20AC\n", getPrecioReservaAlojamiento()));
		if (aplicaOferta())
			sbReserva.append(String.format("Descuento oferta:\t\t %.2f \u20AC\n", getDescuentoOferta()));
		
		sbReserva.append(String.format("\nImporte Total:\t\t\t %.2f \u20AC", getPrecioFinal()));
		
		return sbReserva.toString();
	}
	
	@Override
	public String toString() {
		StringBuilder sbReserva = new StringBuilder();
		
		sbReserva.append("VIAJES EII-TOURS\n\n");
		
		sbReserva.append("--------------------------------------------------------------------------------------\n");
		sbReserva.append("JUSTIFICANTE DE RESERVA – " + fechaReserva + " - " + nombreParqueReserva + "\n");
		sbReserva.append(idCliente + " – " + nombreYApellidosCliente + "\n");
		sbReserva.append("--------------------------------------------------------------------------------------\n");
		
		sbReserva.append("\n**** DATOS DE LA RESERVA ****\n");
		
		if(hayReservaParque())
			sbReserva.append(reservaParque.toString());
		if(hayReservaAlojamiento())
			sbReserva.append(reservaAlojamiento.toString());
		if(hayComentarios()) {
			sbReserva.append("\n** COMENTARIOS **\n");
			sbReserva.append(comentarios + "\n");
		}
		
		sbReserva.append("\n**** IMPORTE RESERVA ****\n");
		if(hayReservaParque())
			sbReserva.append(String.format("Entradas:\t\t\t %.2f \u20AC\n", getPrecioReservaParque()));
		if(hayReservaAlojamiento())
			sbReserva.append(String.format("Alojamiento:\t\t\t %.2f \u20AC\n", getPrecioReservaAlojamiento()));
		if (aplicaOferta())
			sbReserva.append(String.format("Descuento oferta:\t\t %.2f \u20AC\n", getDescuentoOferta()));
		if(bonoSiguienteReserva)
			sbReserva.append("\nObtenido bono regalo de 100 euros para próxima reserva\n");
		
		sbReserva.append(String.format("\nImporte Total:\t\t\t %.2f \u20AC", getPrecioFinal()));
		
		return sbReserva.toString();
	}

}
