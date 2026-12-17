/*los tipos de datos pueden ser primitivos u objetos
	 * 
	 * que diferencia hay
	 * 
	 * los primitivos se escriben todo en letras minusculas y los objetos
	 * con la primera letra en mayuscula
	 * los primitivos no tienen propiedades ni metodos, los objetos si
	 * 
	 * los objetos no existen son un envoltorio de los 
	 * primitivos por lo cual siempre que sea posible el tipo de datos
	 * se debe selecionarse como primitivo
	 * 
	 * excepto el tipo String (no existe primitivo String),
	 * todos los primitivos tienen su contraparte Objeto
	 * 
	 * */


package com.example;

import java.time.LocalDate;
import java.util.Objects;

public class Persona {
	
	private String nombre;
	private String primerApellido;
	private Genero genero;
	private LocalDate fechaNacimiento;
	private double estatura;
	
	public Persona() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Persona(String nombre, String primerApellido, Genero genero, LocalDate fechaNacimiento, double estatura) {
		super();
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.genero = genero;
		this.fechaNacimiento = fechaNacimiento;
		this.estatura = estatura;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPrimerApellido() {
		return primerApellido;
	}

	public void setPrimerApellido(String primerApellido) {
		this.primerApellido = primerApellido;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public double getEstatura() {
		return estatura;
	}

	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", primerApellido=" + primerApellido + ", genero=" + genero
				+ ", fechaNacimiento=" + fechaNacimiento + ", estatura=" + estatura + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(Double.valueOf(estatura), fechaNacimiento, genero, nombre, primerApellido);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Double.doubleToLongBits(estatura) == Double.doubleToLongBits(other.estatura)
				&& Objects.equals(fechaNacimiento, other.fechaNacimiento) && genero == other.genero
				&& Objects.equals(nombre, other.nombre) && Objects.equals(primerApellido, other.primerApellido);
	}
	
	
	
	
	

}
