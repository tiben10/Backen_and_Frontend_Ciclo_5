package com.example.demo.models;

public class Empresa {
   
	public int IdEmpresa;
	public String RUC;
	public String RazonSocial;
	public String Direccion;
	public String ResponsableLegal;
	public int getIdEmpresa() {
		return IdEmpresa;
	}
	public void setIdEmpresa(int idEmpresa) {
		IdEmpresa = idEmpresa;
	}
	public String getRUC() {
		return RUC;
	}
	public void setRUC(String rUC) {
		RUC = rUC;
	}
	public String getRazonSocial() {
		return RazonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		RazonSocial = razonSocial;
	}
	public String getDireccion() {
		return Direccion;
	}
	public void setDireccion(String direccion) {
		Direccion = direccion;
	}
	public String getResponsableLegal() {
		return ResponsableLegal;
	}
	public void setResponsableLegal(String responsableLegal) {
		ResponsableLegal = responsableLegal;
	}
	
}
