package uo.cpm.modulo.model.parqueTematico;

import java.util.ArrayList;
import java.util.List;

import uo.cpm.modulo.util.FileUtil;

public class CatalogoParques {
	
	private final String ficheroParques;
	private List<ParqueTematico> listaParques = null;
	
	private int maxPrecioAdultosFiltrado;
	private String nombreFiltrado;
	private String paisesFiltrados;
	private String codigoParqueFiltrado;
	
	public CatalogoParques(String ficheroParques) {
		this.ficheroParques = ficheroParques;
		listaParques = new ArrayList<ParqueTematico>();
		cargarParques();
		inicializarCatalogoParques();
	}

	private void cargarParques() {
		FileUtil.loadFileParquesTematicos(ficheroParques, listaParques);
	}
	
	private void inicializarCatalogoParques() {
		this.maxPrecioAdultosFiltrado = getMaxPrecioAdultos();
		this.nombreFiltrado = "";
		this.paisesFiltrados = "";
		this.codigoParqueFiltrado = "";
	}
	
	public ParqueTematico[] getParques() {
		boolean sinFiltroPrecio = (maxPrecioAdultosFiltrado == 0);
	    boolean sinFiltroNombre = (nombreFiltrado == null || nombreFiltrado.isBlank());
	    boolean sinFiltroPaises = !hayPaisesSeleccionados();
		
	    if (sinFiltroPrecio && sinFiltroNombre && sinFiltroPaises)
	        return listaParques.toArray(new ParqueTematico[listaParques.size()]);
	    else
	        return getParquesFiltrados();
	}
	
	private boolean hayPaisesSeleccionados() {
	    if (paisesFiltrados == null || paisesFiltrados.isBlank())
	        return false;
	    
	    String[] paises = paisesFiltrados.split("-");
	    for (String pais : paises)
	        if (!pais.isBlank())
	            return true;
	    return false;
	}
	
	private ParqueTematico[] getParquesFiltrados() {
		List<ParqueTematico> parquesFiltrados = new ArrayList<ParqueTematico>();
	    
	    for (ParqueTematico parque : listaParques)
	        if (parque.getPrecioAdulto() <= maxPrecioAdultosFiltrado
	                && parque.getDenominacion().toLowerCase().contains(nombreFiltrado.toLowerCase())
	                && pasaFiltroPaises(parque)
	                && pasaFiltroCodigoParque(parque)
	                && !parquesFiltrados.contains(parque))
	            
	            parquesFiltrados.add(parque);
	    
	    return parquesFiltrados.toArray(new ParqueTematico[parquesFiltrados.size()]);
	}
	
	private boolean pasaFiltroPaises(ParqueTematico parque) {
	    if (!hayPaisesSeleccionados())
	        return true;

	    String[] paises = paisesFiltrados.split("-");
	    for (String pais : paises) {
	        if (pais.isBlank())
	            continue;
	        if (parque.getPais().equalsIgnoreCase(pais))
	            return true;
	    }
	    return false;
	}
	
	private boolean pasaFiltroCodigoParque(ParqueTematico parque) {
		if (codigoParqueFiltrado == null || codigoParqueFiltrado.isBlank())
	        return true;

	    return parque.getCodigoParque().equals(codigoParqueFiltrado);
	}
	
	public int getMaxPrecioAdultos() {
		float maxPrecio = 0;
		for(int i=0; i<listaParques.size(); i++)
			if(listaParques.get(i).getPrecioAdulto()>=maxPrecio)
				maxPrecio = listaParques.get(i).getPrecioAdulto();
		return (int) maxPrecio;
	}
	
	public int getMinPrecioAdultos() {
		float minPrecio = getMaxPrecioAdultos();
		for(int i=0; i<listaParques.size(); i++)
			if(listaParques.get(i).getPrecioAdulto()<=minPrecio)
				minPrecio = listaParques.get(i).getPrecioAdulto();
		return (int) minPrecio;
	}
	
	public int getMaxPrecioAdultosFiltrado() {
		return this.maxPrecioAdultosFiltrado;
	}
	
	public void setMaxPrecioAdultosFiltrado(int value) {
		this.maxPrecioAdultosFiltrado = value;
	}
	
	public String getNombreFiltrado() {
		return this.nombreFiltrado;
	}
	
	public void setNombreFiltrado(String nombre) {
		this.nombreFiltrado = nombre;
	}
	
	public String[] getPaisesDisponibles() {
		List<String> paisesDisponibles = new ArrayList<String>();
		for(ParqueTematico parque : listaParques) {
			String pais = parque.getPais();
			if(!paisesDisponibles.contains(pais))
				paisesDisponibles.add(pais);
		}
		return paisesDisponibles.toArray(new String[paisesDisponibles.size()]);
	}
	
	public String getPaisesFiltrados() {
		return this.paisesFiltrados;
	}
	
	public void setPaisesFiltrados(String paises) {
		this.paisesFiltrados = paises;
	}
	
	public String getCodigoParqueFiltrado() {
	    return this.codigoParqueFiltrado;
	}

	public void setCodigoParqueFiltrado(String codigoParqueFiltrado) {
	    this.codigoParqueFiltrado = codigoParqueFiltrado;
	}
	
	public ParqueTematico getParquePorCodigo(String codigoParque) {
	    if (codigoParque == null)
	    	return null;

	    for (ParqueTematico parque : listaParques)
	        if (parque.getCodigoParque().equals(codigoParque))
	            return parque;
	    return null;
	}
	
	public String obtenerImagenParque(String codigo) {
		for(ParqueTematico parque : listaParques)
			if(parque.getCodigoParque().contentEquals(codigo))
				return parque.getImagen();
		return "";
	}

}
