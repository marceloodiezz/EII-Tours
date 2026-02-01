package uo.cpm.modulo.model.parqueTematico;

import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

import uo.cpm.modulo.service.EIITours;

public class ParqueTematico {
	
	private Locale localizacion;
	private ResourceBundle textos;
	
	private String codigoParque;
	private String denominacion;
	private String pais;
	private String localidad;
	private String descripcion;
	private float precioAdulto;
	private float precioNino;
	
	private String imagen;
	
	private boolean enOferta;
	
	public ParqueTematico(String codigoParque, String denominacion, String pais, String localidad, String descripcion, float precioAdulto, float precioNino) {
		this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		this.textos = ResourceBundle.getBundle("rcs/textos", localizacion);
		
		this.codigoParque = codigoParque;
		this.denominacion = denominacion;
		this.pais = pais;
		this.localidad = localidad;
		this.descripcion = descripcion;
		this.precioAdulto = precioAdulto;
		this.precioNino = precioNino;
		
		this.imagen = "/img/" + codigoParque + ".png";
		this.enOferta = false;
	}

	public String getCodigoParque() {
		return codigoParque;
	}

	public String getDenominacion() {
		return denominacion;
	}

	public String getPais() {
		return pais;
	}

	public String getLocalidad() {
		return localidad;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public float getPrecioAdulto() {
		return precioAdulto;
	}
	
	public float getPrecioNino() {
	    return precioNino;
	}

	private String formatoMoneda(float valor) {
		NumberFormat nf = NumberFormat.getCurrencyInstance(localizacion);
		return nf.format(valor);
	}

	private float precioConDescuento(float precio) {
		float v = (float) (precio * (1 - EIITours.DESCUENTO_OFERTA));
		return Math.round(v * 100f) / 100f;
	}
	
	public String getImagen() {
		return imagen;
	}
	
	public boolean isEnOferta() {
		return enOferta;
	}
	
	public void setEnOferta(boolean enOferta) {
		this.enOferta = enOferta;
	}
	
	public String getInformacionBasica() {
		StringBuilder informacion = new StringBuilder();
		
		informacion.append(denominacion.toUpperCase() + "\n");
		
		String ubicacionParque = MessageFormat.format(textos.getString("parque.ubicacion"), localidad, pais);
		informacion.append(ubicacionParque + "\n");
		
		if(enOferta) {
			int porcentaje = (int) (EIITours.DESCUENTO_OFERTA * 100);
			
			float precioAdultoConDto = precioConDescuento(precioAdulto);
	        float precioNinoConDto = precioConDescuento(precioNino);
	        
	        informacion.append(textos.getString("parque.precioAdulto"))
	        			.append(formatoMoneda(precioAdulto))
	        			.append(" → ")
	        			.append(formatoMoneda(precioAdultoConDto))
	        			.append(" (-").append(porcentaje).append("%)\n");
	        
	        informacion.append(textos.getString("parque.precioNino"))
	        			.append(formatoMoneda(precioNino))
	        			.append(" → ")
	        			.append(formatoMoneda(precioNinoConDto))
	        			.append(" (-").append(porcentaje).append("%)");
		}
		else {
			informacion.append(textos.getString("parque.precioAdulto"))
						.append(formatoMoneda(precioAdulto))
						.append("\n");

			informacion.append(textos.getString("parque.precioNino"))
						.append(formatoMoneda(precioNino));
		}
		
		return informacion.toString();
	}
	
	public String getInformacionDetallada() {
		StringBuilder informacion = new StringBuilder();
		
		informacion.append(denominacion.toUpperCase() + "\n\n");
		
		String paisParque = MessageFormat.format(textos.getString("parque.pais"), pais);
		informacion.append(paisParque + "\n");
		
		String localidadParque = MessageFormat.format(textos.getString("parque.localidad"), localidad);
		informacion.append(localidadParque + "\n\n");
		
		String descripcionParque = MessageFormat.format(textos.getString("parque.descripcion"), descripcion);
		informacion.append(descripcionParque + "\n\n");
		
		if(enOferta) {
			int porcentaje = (int) (EIITours.DESCUENTO_OFERTA * 100);
			
			float precioAdultoConDto = precioConDescuento(precioAdulto);
	        float precioNinoConDto = precioConDescuento(precioNino);
	        
	        informacion.append(textos.getString("parque.precioAdulto"))
	        			.append(formatoMoneda(precioAdulto))
	        			.append(" → ")
	        			.append(formatoMoneda(precioAdultoConDto))
	        			.append(" (-").append(porcentaje).append("%)\n");

	        informacion.append(textos.getString("parque.precioNino"))
	        			.append(formatoMoneda(precioNino))
	        			.append(" → ")
	        			.append(formatoMoneda(precioNinoConDto))
	        			.append(" (-").append(porcentaje).append("%)");
		}
		else {
			informacion.append(textos.getString("parque.precioAdulto"))
						.append(formatoMoneda(precioAdulto))
						.append("\n");

			informacion.append(textos.getString("parque.precioNino"))
						.append(formatoMoneda(precioNino));
		}
		
		return informacion.toString();
	}

}
