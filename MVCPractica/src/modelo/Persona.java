package modelo;

import java.time.LocalDate;

import enums.TipoEstudio;

public class Persona {
	
	private String nombre;
	private String dni;
	private LocalDate nacimiento;
	private boolean tieneHijoas;
	private TipoEstudio estudios;
	
	
	public Persona(String nombre, LocalDate nacimiento, String dni, boolean tieneHijoas, TipoEstudio estudios) {
		super();
		this.nombre = nombre;
		this.nacimiento = nacimiento;
		this.dni = dni;
		this.tieneHijoas = tieneHijoas;
		this.estudios = estudios;
		}
	
	public void edad() {
		
	}
	
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public boolean getTieneHijoas() {
		return tieneHijoas;
	}
	public void setTieneHijoas(boolean tieneHijoas) {
		this.tieneHijoas = tieneHijoas;
	}
	public LocalDate getNacimiento() {
		return nacimiento;
	}
	public void setNacimiento(LocalDate nacimiento) {
		this.nacimiento = nacimiento;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	
	public TipoEstudio getTipoEstudio() {
		return estudios;
	}
	public void setDni(TipoEstudio estudios) {
		this.estudios = estudios;
	}
	
}