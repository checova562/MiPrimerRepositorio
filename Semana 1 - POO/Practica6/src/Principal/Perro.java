package Principal;

public class Perro extends Mascotas {
	
	private String pelaje;
	private String cola;
	private String orejas;
	private double consulta;
	
	
	public Perro(String rasa, String nombre, int edad, String malestar, String pelaje, String cola, String orejas,
			double consulta) {
		super(rasa, nombre, edad, malestar);
		this.pelaje = pelaje;
		this.cola = cola;
		this.orejas = orejas;
		this.consulta = consulta;
	}

	public double getConsulta() {
		return consulta;
	}

	public void setConsulta(double consulta) {
		this.consulta = consulta;
	}

	public Perro() {
		
	}



	@Override
	public String toString() {
		return "Perro [pelaje=" + pelaje + ", cola=" + cola + ", orejas=" + orejas + ", consulta=" + consulta
				+ ", getConsulta()=" + getConsulta() + ", getPelaje()=" + getPelaje() + ", getCola()=" + getCola()
				+ ", getOrejas()=" + getOrejas() + "]";
	}

	public String getPelaje() {
		return pelaje;
	}

	public void setPelaje(String pelaje) {
		this.pelaje = pelaje;
	}

	public String getCola() {
		return cola;
	}

	public void setCola(String cola) {
		this.cola = cola;
	}

	public String getOrejas() {
		return orejas;
	}

	public void setOrejas(String orejas) {
		this.orejas = orejas;
	}

	@Override
	public void consulta() {
		System.out.println("costo de consulta");
		
	}

	
	
}
