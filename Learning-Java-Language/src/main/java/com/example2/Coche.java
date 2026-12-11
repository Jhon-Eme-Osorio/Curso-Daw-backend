package com.example2;

import com.example.Persona;

public class Coche {
	
	/*Propietario del coche va a ser una persona*/
	
	private Persona propietario;
	private String marca;
	private Modelo modelo;
	
	
	/*metodos de acceso getter and setter*/
	public Persona getPropietario() {
		return propietario;
	}

	public void setPropietario(Persona propietario) {
		this.propietario = propietario;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	@Override
	public String toString() {
		return "Coche [propietario=" + propietario + ", marca=" + marca + "]";
	}

	public Modelo getModelo() {
		return modelo;
	}

	public void setModelo(Modelo modelo) {
		this.modelo = modelo;
	}

	
	
	
	
}
