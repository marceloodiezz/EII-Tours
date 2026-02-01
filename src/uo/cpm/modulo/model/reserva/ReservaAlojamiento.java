package uo.cpm.modulo.model.reserva;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import uo.cpm.modulo.model.alojamiento.Alojamiento;

public class ReservaAlojamiento {
	
	private Locale localizacion;
	
	private Alojamiento alojamiento;
	private String fechaEntrada;
	private String fechaSalida;
	private int numNoches;
	private int numPersonas;
	private int numHabitaciones;
	
	private boolean reservaEnProceso;
	private boolean reservaFinalizada;

	private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_LOCAL_DATE;
	
	public ReservaAlojamiento() {
		this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		
		inicializarReservaAlojamiento();
	}
	
	public void inicializarReservaAlojamiento() {
		this.alojamiento = null;
		this.fechaEntrada = toISO(LocalDate.now());
		this.fechaSalida = toISO(LocalDate.now().plusDays(1));
		setNumNoches();
		this.numPersonas = 1;
		this.numHabitaciones = 1;
		
		this.reservaEnProceso = false;
		this.reservaFinalizada = false;
	}
	
	public void reiniciarDatosReservaAlojamiento() {
		this.fechaEntrada = toISO(LocalDate.now());
		this.fechaSalida = toISO(LocalDate.now().plusDays(1));
		setNumNoches();
		this.numPersonas = 1;
		this.numHabitaciones = 1;
		
		this.reservaEnProceso = false;
		this.reservaFinalizada = false;
	}
	
	public Alojamiento getAlojamiento() {
		return this.alojamiento;
	}
	
	public void setAlojamiento(Alojamiento alojamiento) {
		this.alojamiento = alojamiento;
	}
	
	private DateTimeFormatter fmtUI() {
	    return DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(localizacion);
	}

	private LocalDate parseISO(String iso) {
	    return LocalDate.parse(iso, ISO);
	}

	private String toISO(LocalDate d) {
	    return d.format(ISO);
	}

	private LocalDate parseUI(String texto) {
	    return LocalDate.parse(texto, fmtUI());
	}

	private String formatUI(String iso) {
	    return parseISO(iso).format(fmtUI());
	}
	
	public String getFechaEntrada() {
	    return formatUI(this.fechaEntrada);
	}
	
	public void setFechaEntrada(String fechaEntradaUI) {
	    this.fechaEntrada = toISO(parseUI(fechaEntradaUI));
	}
	
	public String[] getFechasEntrada() {
	    List<String> fechas = new ArrayList<>();
	    LocalDate d = LocalDate.now();

	    for (int i = 0; i < 365; i++) {
	        fechas.add(d.format(fmtUI()));
	        d = d.plusDays(1);
	    }
	    return fechas.toArray(new String[0]);
	}
	
	public String getFechaSalida() {
	    return formatUI(this.fechaSalida);
	}

	public void setFechaSalida(String fechaSalidaUI) {
	    this.fechaSalida = toISO(parseUI(fechaSalidaUI));
	}
	
	public String[] getFechasSalida() {
	    List<String> fechas = new ArrayList<>();
	    
	    LocalDate entrada = parseISO(this.fechaEntrada);
	    LocalDate d = entrada.plusDays(1);

	    for (int i = 0; i < 365; i++) {
	        fechas.add(d.format(fmtUI()));
	        d = d.plusDays(1);
	    }
	    return fechas.toArray(new String[0]);
	}
	
	public int getNumNoches() {
		 return this.numNoches;
	}
	
	public void setNumNoches() {
	    LocalDate entrada = parseISO(this.fechaEntrada);
	    LocalDate salida = parseISO(this.fechaSalida);
	    
	    int noches = (int) ChronoUnit.DAYS.between(entrada, salida);
	    
	    if(noches < 0)
	    	this.numNoches = 0;
	    else
	    	this.numNoches = noches;
	}
	
	public int getNumPersonas() {
		return this.numPersonas;
	}
	
	public void setNumPersonas(int numPersonas) {
		this.numPersonas = numPersonas;
	}
	
	public int getNumHabitaciones() {
		return this.numHabitaciones;
	}
	
	public void setNumHabitaciones(int numHabitaciones) {
		this.numHabitaciones = numHabitaciones;
	}
	
	public int getNumMinHabitaciones() {
		if(alojamiento.isHotel())
			return (int) Math.ceil((double) getNumPersonas() / 2);
		else
			return (int) Math.ceil((double) getNumPersonas() / 4);
	}
	
	public int getNumMaxHabitaciones() {
		return getNumPersonas();
	}
	
	public double calcularImporte() {
		double precio = alojamiento.getPrecio();
		
		if(alojamiento.isHotel())
			return numNoches * numPersonas * precio;
		else
			return numNoches * numHabitaciones * precio;
	}
	
	public boolean comprobarReservaAlojamientoVacia() {
		return numPersonas == 0;
	}
	
	public boolean isReservaEnProceso() {
		return this.reservaEnProceso;
	}
	
	public void marcarReservaEnProceso(boolean estado) {
		this.reservaEnProceso = estado;
	}
	
	public boolean isReservaFinalizada() {
		return this.reservaFinalizada;
	}
	
	public void marcarReservaFinalizada(boolean estado) {
		this.reservaFinalizada = estado;
	}
	
	@Override
	public String toString() {
		StringBuilder sbReservaAlojamiento = new StringBuilder();
		
		sbReservaAlojamiento.append("\n** ALOJAMIENTO **\n");
		sbReservaAlojamiento.append("Alojamiento: " + alojamiento.getCodigo() + 
												" / " + alojamiento.getTipo().getCodigo() + 
												" / " + alojamiento.getCategoria() + " estrellas" +
												" / " + alojamiento.getDenominacion() +"\n");
		sbReservaAlojamiento.append("Fecha inicio: " + fechaEntrada + " / Número de noches: " + numNoches + "\n");
		sbReservaAlojamiento.append("N. Personas: " + numPersonas + "\n");
		
		return sbReservaAlojamiento.toString();
	}

}
