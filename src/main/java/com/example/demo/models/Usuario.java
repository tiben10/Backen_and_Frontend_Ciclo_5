package com.example.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name="Usuario")
public class Usuario implements Serializable {
    
	//@Id
	//@GeneratedValue(strategy=GenerationType.IDENTITY)
	public int IdUsuario;
	@Column(name="unombres",length=45,nullable=false)
	public String Nombres;
	@Column(name="uapellidos",length=45,nullable=false)
	public String Apellidos;
	@Column(name="udni",length=8,nullable=false)
	public String DNI;
	@Column(name="usexo",length=15,nullable=false)
	public String Sexo;
	@Column(name="udireccion",length=85,nullable=false)
	public String Direccion;
	@Column(name="uestadocivil",length=15,nullable=false)
	public String EstadoCivil;
	
	
	public Usuario(int idUsuario, String nombres, String apellidos, 
			String dNI, String sexo, String direccion,
			String estadoCivil) {
		this.IdUsuario=idUsuario;
		this.Nombres=nombres;
		this.Apellidos=apellidos;
		this.DNI=dNI;
		this.Sexo=sexo;
		this.Direccion=direccion;
		this.EstadoCivil=estadoCivil;
		
		// TODO Auto-generated constructor stub
	}
	public int getIdUsuario() {
		return IdUsuario;
	}
	public void setIdUsuario(int idUsuario) {
		IdUsuario = idUsuario;
	}
	public String getNombres() {
		return Nombres;
	}
	public void setNombres(String nombres) {
		Nombres = nombres;
	}
	public String getApellidos() {
		return Apellidos;
	}
	public void setApellidos(String apellidos) {
		Apellidos = apellidos;
	}
	public String getDNI() {
		return DNI;
	}
	public void setDNI(String dNI) {
		DNI = dNI;
	}
	public String getSexo() {
		return Sexo;
	}
	public void setSexo(String sexo) {
		Sexo = sexo;
	}
	public String getDireccion() {
		return Direccion;
	}
	public void setDireccion(String direccion) {
		Direccion = direccion;
	}
	public String getEstadoCivil() {
		return EstadoCivil;
	}
	public void setEstadoCivil(String estadoCivil) {
		EstadoCivil = estadoCivil;
	}

	
}
