package uo.cpm.modulo.model.alojamiento;

import java.text.MessageFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

import uo.cpm.modulo.service.EIITours;

public class Alojamiento {
	
	private Locale localizacion;
	private ResourceBundle textos;
	
	private String codigo;
	private TipoAlojamiento tipo;
	private int categoria;
	private String denominacion;
	private String codigoParque;
	private float precio;
	
	private String imagen;
	
	private boolean enOferta;
	
	public Alojamiento(String codigo, TipoAlojamiento tipo, int categoria, String denominacion, String codigoParque, float precio) {
		this.localizacion = Locale.getDefault(Locale.Category.FORMAT);
		this.textos = ResourceBundle.getBundle("rcs/textos", localizacion);
		
		this.codigo = codigo;
		this.tipo = tipo;
		this.categoria = categoria;
		this.denominacion = denominacion;
		this.codigoParque = codigoParque;
		this.precio = precio;
		
		this.imagen = "/img/" + codigo + ".png";
		this.enOferta = false;
	}

	public String getCodigo() {
		return codigo;
	}

	public TipoAlojamiento getTipo() {
		return tipo;
	}

	public int getCategoria() {
		return categoria;
	}
	
	public String getDenominacion() {
		return denominacion;
	}

	public String getCodigoParque() {
		return codigoParque;
	}

	public float getPrecio() {
		return precio;
	}
	
	private String formatoMoneda(float valor) {
		NumberFormat nf = NumberFormat.getCurrencyInstance(localizacion);
		return nf.format(valor);
	}

	private float precioConDescuento() {
		float v = (float) (precio * (1 - EIITours.DESCUENTO_OFERTA));
		return Math.round(v * 100f) / 100f;
	}
	
	public String getImagen() {
		return this.imagen;
	}
	
	public boolean isEnOferta() {
		return enOferta;
	}
	
	public void setEnOferta(boolean enOferta) {
		this.enOferta = enOferta;
	}
	
	public boolean isHotel() {
		return tipo == TipoAlojamiento.HO;
	}
	
	public String getInformacionBasica() {
		StringBuilder informacion = new StringBuilder();
		
		informacion.append(denominacion.toUpperCase() + "\n");
		
		String tipoAloj = MessageFormat.format(textos.getString("aloj.tipo"), tipo.toString());
		informacion.append(tipoAloj + "\n");
		
		String categoriaAloj = MessageFormat.format(textos.getString("aloj.categoria"), categoria);
		informacion.append(categoriaAloj + "\n");
		
		if (enOferta) {
			float precioConDto = precioConDescuento();
			
			if(isHotel())
				informacion.append(textos.getString("aloj.precio.HO"))
							.append(formatoMoneda(precio))
							.append(" → ")
							.append(formatoMoneda(precioConDto));
			else
				informacion.append(textos.getString("aloj.precio.AH.AP"))
							.append(formatoMoneda(precio))
							.append(" → ")
							.append(formatoMoneda(precioConDto));
			
		}
		else {
			if(isHotel())
				informacion.append(textos.getString("aloj.precio.HO"))
							.append(formatoMoneda(precio));
			else
				informacion.append(textos.getString("aloj.precio.AH.AP"))
							.append(formatoMoneda(precio));
		}
		return informacion.toString();
	}
	
	public String getInformacionDetallada() {
		StringBuilder informacion = new StringBuilder();
		
		informacion.append(denominacion.toUpperCase() + "\n\n");
		
		String tipoAloj = MessageFormat.format(textos.getString("aloj.tipo"), tipo.toString());
		informacion.append(tipoAloj + "\n");
		
		String categoriaAloj = MessageFormat.format(textos.getString("aloj.categoria"), categoria);
		informacion.append(categoriaAloj + "\n");
		
		if(isHotel())
			informacion.append(textos.getString("aloj.info.HO") + "\n\n");
		else
			informacion.append(textos.getString("aloj.info.AH.AP") + "\n\n");
		
		if (enOferta) {
			int porcentaje = (int) Math.round(EIITours.DESCUENTO_OFERTA * 100);
	        float precioConDto = precioConDescuento();
	        
	        if(isHotel())
	        	informacion.append(textos.getString("aloj.precio.HO"))
							.append(formatoMoneda(precio))
							.append(" → ")
							.append(formatoMoneda(precioConDto))
							.append(" (-").append(porcentaje).append("%)");
	        else
	        	informacion.append(textos.getString("aloj.precio.AH.AP"))
							.append(formatoMoneda(precio))
							.append(" → ")
							.append(formatoMoneda(precioConDto))
							.append(" (-").append(porcentaje).append("%)");
			
		}
		else {
			if(isHotel())
				informacion.append(textos.getString("aloj.precio.HO"))
    						.append(formatoMoneda(precio));
			else
				informacion.append(textos.getString("aloj.precio.AH.AP"))
							.append(formatoMoneda(precio));
		}
		
		return informacion.toString();
	}

}
