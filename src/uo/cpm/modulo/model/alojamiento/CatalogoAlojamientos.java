package uo.cpm.modulo.model.alojamiento;

import java.util.ArrayList;
import java.util.List;

import uo.cpm.modulo.util.FileUtil;

public class CatalogoAlojamientos {
	
	private final String ficheroAlojamientos;
	private List<Alojamiento> listaAlojamientos = null;
	
	private int maxPrecioFiltrado;
	private String nombreFiltrado;
	private String tiposAlojamientoFiltrados;
	private String codigoParqueFiltrado;
	
	public CatalogoAlojamientos(String ficheroAlojamientos){
		this.ficheroAlojamientos = ficheroAlojamientos;
		listaAlojamientos = new ArrayList<Alojamiento>();
		cargarAlojamientos();
		inicializarCatalogoAlojamientos();
	}

	private void cargarAlojamientos() {
		FileUtil.loadFileAlojamientos(ficheroAlojamientos, listaAlojamientos);
	}
	
	private void inicializarCatalogoAlojamientos() {
		this.maxPrecioFiltrado = getMaxPrecio();
		this.nombreFiltrado = "";
		this.tiposAlojamientoFiltrados = "";
		this.codigoParqueFiltrado = "";
	}
	
	public Alojamiento[] getAlojamientos() {
		boolean sinFiltroPrecio = (maxPrecioFiltrado == 0);
	    boolean sinFiltroNombre = (nombreFiltrado == null || nombreFiltrado.isBlank());
	    boolean sinFiltroTipos = !hayTiposSeleccionados();
		
	    if (sinFiltroPrecio && sinFiltroNombre && sinFiltroTipos)
	        return listaAlojamientos.toArray(new Alojamiento[listaAlojamientos.size()]);
	    else
	        return getAlojamientosFiltrados();
	}
	
	private boolean hayTiposSeleccionados() {
	    if (tiposAlojamientoFiltrados == null || tiposAlojamientoFiltrados.isBlank())
	        return false;
	    
	    String[] tipos = tiposAlojamientoFiltrados.split("-");
	    for (String tipo : tipos)
	        if (!tipo.isBlank())
	            return true;
	    return false;
	}
	
	private Alojamiento[] getAlojamientosFiltrados() {
		List<Alojamiento> alojamientosFiltrados = new ArrayList<Alojamiento>();
	    
	    for (Alojamiento alojamiento : listaAlojamientos)
	        if (alojamiento.getPrecio() <= maxPrecioFiltrado
	                && alojamiento.getDenominacion().toLowerCase().contains(nombreFiltrado.toLowerCase())
	                && pasaFiltroTipos(alojamiento)
	                && pasaFiltroCodigoParque(alojamiento)
	                && !alojamientosFiltrados.contains(alojamiento))
	            
	        	alojamientosFiltrados.add(alojamiento);
	    
	    return alojamientosFiltrados.toArray(new Alojamiento[alojamientosFiltrados.size()]);
	}
	
	private boolean pasaFiltroTipos(Alojamiento alojamiento) {
	    if (!hayTiposSeleccionados())
	        return true;

	    String[] tipos = tiposAlojamientoFiltrados.split("-");
	    for (String tipo : tipos) {
	        if (tipo.isBlank())
	            continue;
	        if (alojamiento.getTipo().toString().equalsIgnoreCase(tipo))
	            return true;
	    }
	    return false;
	}
	
	private boolean pasaFiltroCodigoParque(Alojamiento alojamiento) {
		if (codigoParqueFiltrado == null || codigoParqueFiltrado.isBlank())
	        return true;

	    return alojamiento.getCodigoParque().equals(codigoParqueFiltrado);
	}
	
	public int getMaxPrecio() {
		float maxPrecio = 0;
		for(int i=0; i<listaAlojamientos.size(); i++)
			if(listaAlojamientos.get(i).getPrecio()>=maxPrecio)
				maxPrecio = listaAlojamientos.get(i).getPrecio();
		return (int) maxPrecio;
	}
	
	public int getMinPrecio() {
		float minPrecio = getMaxPrecio();
		for(int i=0; i<listaAlojamientos.size(); i++)
			if(listaAlojamientos.get(i).getPrecio()<=minPrecio)
				minPrecio = listaAlojamientos.get(i).getPrecio();
		return (int) minPrecio;
	}
	
	public int getMaxPrecioFiltrado() {
		return this.maxPrecioFiltrado;
	}
	
	public void setMaxPrecioFiltrado(int value) {
		this.maxPrecioFiltrado = value;
	}
	
	public String getNombreFiltrado() {
		return this.nombreFiltrado;
	}
	
	public void setNombreFiltrado(String nombre) {
		this.nombreFiltrado = nombre;
	}
	
	public String[] getTiposDisponibles() {
		List<String> tiposDisponibles = new ArrayList<String>();
		for(Alojamiento alojamiento : listaAlojamientos) {
			String tipo = alojamiento.getTipo().toString();
			if(!tiposDisponibles.contains(tipo))
				tiposDisponibles.add(tipo);
		}
		return tiposDisponibles.toArray(new String[tiposDisponibles.size()]);
	}
	
	public String getTiposFiltrados() {
		return this.tiposAlojamientoFiltrados;
	}
	
	public void setTiposFiltrados(String tipos) {
		this.tiposAlojamientoFiltrados = tipos;
	}
	
	public String getCodigoParqueFiltrado() {
	    return this.codigoParqueFiltrado;
	}

	public void setCodigoParqueFiltrado(String codigoParqueFiltrado) {
	    this.codigoParqueFiltrado = codigoParqueFiltrado;
	}
	
	public String obtenerImagenAlojamiento(String codigo) {
		for(Alojamiento alojamiento : listaAlojamientos)
			if(alojamiento.getCodigo().contentEquals(codigo))
				return alojamiento.getImagen();
		return "";
	}

}
