package Principal;

public class Gatos extends Mascotas {
	
	private String genero;
	private String color;
	private double consulta;
	
	public Gatos() {
		
	}

	
	public String getGenero() {
		return genero;
	}


	public void setGenero(String genero) {
		this.genero = genero;
	}


	public String getColor() {
		return color;
	}


	public void setColor(String color) {
		this.color = color;
	}


	public double getConsulta() {
		return consulta;
	}


	public void setConsulta(double consulta) {
		this.consulta = consulta;
	}


	@Override
	public String toString() {
		return "Gatos [genero=" + genero + ", color=" + color + ", consulta=" + consulta + ", toString()="
				+ super.toString() + ", getRasa()=" + getRasa() + ", getNombre()=" + getNombre() + ", getEdad()="
				+ getEdad() + ", getMalestar()=" + getMalestar() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + "]";
	}


	public Gatos(String rasa, String nombre, int edad, String malestar, String genero, String color, double consulta) {
		super(rasa, nombre, edad, malestar);
		this.genero = genero;
		this.color = color;
		this.consulta = consulta;
	}


	@Override
	public void consulta() {
		System.out.println("la consulta es:");
		
	}

}
