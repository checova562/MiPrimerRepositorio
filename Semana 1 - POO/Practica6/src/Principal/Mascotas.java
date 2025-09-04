package Principal;

public abstract class Mascotas {
	
	private String rasa;
	private String nombre;
	private int edad;
	private String malestar;
	
	
	public void coansulta(String consulta,double costo) {
		System.out.println("consulta de :"+consulta+"y cobrar:"+costo);
	}
	public abstract void consulta();
	
	public Mascotas() {
		
	}

	public Mascotas(String rasa, String nombre, int edad, String malestar) {
		super();
		this.rasa = rasa;
		this.nombre = nombre;
		this.edad = edad;
		this.malestar = malestar;
	}

	@Override
	public String toString() {
		return "Mascotas [rasa=" + rasa + ", nombre=" + nombre + ", edad=" + edad + ", malestar=" + malestar + "]";
	}

	public String getRasa() {
		return rasa;
	}

	public void setRasa(String rasa) {
		this.rasa = rasa;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getMalestar() {
		return malestar;
	}

	public void setMalestar(String malestar) {
		this.malestar = malestar;
	}

}
