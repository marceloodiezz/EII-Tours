package uo.cpm.modulo.model.reserva;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import uo.cpm.modulo.model.parqueTematico.ParqueTematico;

public class ReservaParque {
	
	private Locale localizacion;
	
	private ParqueTematico parque;
	private String fechaInicio;
	private String fechaFin;
	private int numDias;
	private int numAdultos;
	private int numNinos;
	
	private boolean reservaEnProceso;
	private boolean reservaFinalizada;
	
	private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_LOCAL_DATE;

	public ReservaParque() {
		this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		
		inicializarReservaParque();
	}
	
	public void inicializarReservaParque() {
		this.parque = null;
		this.fechaInicio = toISO(LocalDate.now());
		this.fechaFin = toISO(LocalDate.now().plusDays(1));
		setNumDias();
		this.numAdultos = 0;
		this.numNinos = 0;
		
		this.reservaEnProceso = false;
		this.reservaFinalizada = false;
	}
	
	public void reiniciarDatosReservaParque() {
		this.fechaInicio = toISO(LocalDate.now());
		this.fechaFin = toISO(LocalDate.now().plusDays(1));
		setNumDias();
		this.numAdultos = 0;
		this.numNinos = 0;
		
		this.reservaEnProceso = false;
		this.reservaFinalizada = false;
	}

	public ParqueTematico getParque() {
		return parque;
	}

	public void setParque(ParqueTematico parque) {
		this.parque = parque;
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

	public String getFechaInicio() {
		return formatUI(this.fechaInicio);
	}

	public void setFechaInicio(String fechaInicioUI) {
		this.fechaInicio = toISO(parseUI(fechaInicioUI));
	}
	
	public String[] getFechasInicio() {
		List<String> fechas = new ArrayList<>();
	    LocalDate d = LocalDate.now();

	    for (int i = 0; i < 365; i++) {
	        fechas.add(d.format(fmtUI()));
	        d = d.plusDays(1);
	    }
	    return fechas.toArray(new String[0]);
    }

	public String getFechaFin() {
		return formatUI(this.fechaFin);
	}

	public void setFechaFin(String fechaFinUI) {
		this.fechaFin = toISO(parseUI(fechaFinUI));
	}
	
	public String[] getFechasFin() {
		List<String> fechas = new ArrayList<>();
	    
		LocalDate inicio = parseISO(this.fechaInicio);
	    LocalDate d = inicio.plusDays(1);

	    for (int i = 0; i < 365; i++) {
	        fechas.add(d.format(fmtUI()));
	        d = d.plusDays(1);
	    }
	    return fechas.toArray(new String[0]);
    }

	public int getNumDias() {
		return numDias;
	}

	public void setNumDias() {
		LocalDate inicio = parseISO(this.fechaInicio);
	    LocalDate fin = parseISO(this.fechaFin);
	    
	    int dias = (int) ChronoUnit.DAYS.between(inicio, fin);
	    
	    if(dias < 0)
	    	this.numDias = 0;
	    else
	    	this.numDias = dias;
	}

	public int getNumAdultos() {
		return numAdultos;
	}

	public void setNumAdultos(int numAdultos) {
		this.numAdultos = numAdultos;
	}

	public int getNumNinos() {
		return numNinos;
	}

	public void setNumNinos(int numNinos) {
		this.numNinos = numNinos;
	}
	
	public double calcularImporte() {
		return numDias * (numAdultos * parque.getPrecioAdulto() + numNinos * parque.getPrecioNino());
	}
	
	public boolean comprobarReservaParqueVacia() {
		return numAdultos == 0 && numNinos == 0;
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
		StringBuilder sbReservaParque = new StringBuilder();
		
		sbReservaParque.append("\n** ENTRADAS **\n");
		sbReservaParque.append("Parque: " + parque.getDenominacion() + "\n");
		sbReservaParque.append("Fecha inicio: " + fechaInicio + " / Número de días: " + numDias + "\n");
		sbReservaParque.append("N. Adultos: " + numAdultos + " / N. Niños: " + numNinos + "\n");
		
		return sbReservaParque.toString();
	}
	
}
