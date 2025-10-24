package com.example.demo.models;

public class Cargo {

	 public int IdCargo;
	 public String Nombre;
	 public String Codigo;
	 public int Sueldo;
	public Cargo(int idCargo, String nombre, String codigo, int sueldo) {
		// TODO Auto-generated constructor stub
	     this.IdCargo=idCargo;
	     this.Nombre=nombre;
	     this.Codigo=codigo;
	     this.Sueldo=sueldo;
	}
	public int getIdCargo() {
		return IdCargo;
	}
	public void setIdCargo(int idCargo) {
		IdCargo = idCargo;
	}
	public String getNombre() {
		return Nombre;
	}
	public void setNombre(String nombre) {
		Nombre = nombre;
	}
	public String getCodigo() {
		return Codigo;
	}
	public void setCodigo(String codigo) {
		Codigo = codigo;
	}
	public int getSueldo() {
		return Sueldo;
	}
	public void setSueldo(int sueldo) {
		Sueldo = sueldo;
	}
	
}
