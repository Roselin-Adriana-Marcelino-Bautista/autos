package com.mx.autos.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "AUTOS")


public class Auto {

	@Id
	private String matricula;
	private String modelo;
	private String marca;
	private int anio;
	private long kilometraje;
	private double precio;
	private int cilindros;
	@Column(name = "CURP_PERSONA")
	private String curpPersona;


	public Auto() {
	}


	public Auto(String matricula, String modelo, String marca, int anio, long kilometraje, double precio, int cilindros,
			String curpPersona) {
		this.matricula = matricula;
		this.modelo = modelo;
		this.marca = marca;
		this.anio = anio;
		this.kilometraje = kilometraje;
		this.precio = precio;
		this.cilindros = cilindros;
		this.curpPersona = curpPersona;
	}


	@Override
	public String toString() {
		return "Auto [matricula=" + matricula + ", modelo=" + modelo + ", marca=" + marca + ", anio=" + anio
				+ ", kilometraje=" + kilometraje + ", precio=" + precio + ", cilindros=" + cilindros + ", curpPersona="
				+ curpPersona + "]";
	}


	public String getMatricula() {
		return matricula;
	}


	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}


	public String getModelo() {
		return modelo;
	}


	public void setModelo(String modelo) {
		this.modelo = modelo;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public int getAnio() {
		return anio;
	}


	public void setAnio(int anio) {
		this.anio = anio;
	}


	public long getKilometraje() {
		return kilometraje;
	}


	public void setKilometraje(long kilometraje) {
		this.kilometraje = kilometraje;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}


	public int getCilindros() {
		return cilindros;
	}


	public void setCilindros(int cilindros) {
		this.cilindros = cilindros;
	}


	public String getCurpPersona() {
		return curpPersona;
	}


	public void setCurpPersona(String curpPersona) {
		this.curpPersona = curpPersona;
	}
	
	
	
}
