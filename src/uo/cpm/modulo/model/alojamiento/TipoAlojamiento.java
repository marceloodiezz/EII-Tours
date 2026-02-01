package uo.cpm.modulo.model.alojamiento;

public enum TipoAlojamiento {
	
	AP("Apartamento"), HO("Hotel"), AH("Apartahotel");
	
	private String tipo;
	
	TipoAlojamiento(String tipo){
		this.tipo = tipo;
	}
	
	public String getCodigo() {
        return name();
    }
	
	public String getTipo() {
        return this.tipo;
    }
	
	@Override
	public String toString() {
		return this.tipo + " (" + name() + ")";
	}

}
