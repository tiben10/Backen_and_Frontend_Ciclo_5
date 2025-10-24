package com.example.demo.models;

public class Ejecuciones {
	
	public int IdEjecuciones;
	
	public String Codigo;
	
	public String Descripcion;
	
	public int Cantidad;
	
	public float Costo;
	
	public float Importe;
	
	public float Igv;
	
	public float Total;

	public int getIdEjecuciones() {
		return IdEjecuciones;
	}

	public void setIdEjecuciones(int idEjecuciones) {
		IdEjecuciones = idEjecuciones;
	}

	public String getCodigo() {
		return Codigo;
	}

	public void setCodigo(String codigo) {
		Codigo = codigo;
	}

	public String getDescripcion() {
		return Descripcion;
	}

	public void setDescripcion(String descripcion) {
		Descripcion = descripcion;
	}

	public int getCantidad() {
		return Cantidad;
	}

	public void setCantidad(int cantidad) {
		Cantidad = cantidad;
	}

	public float getCosto() {
		return Costo;
	}

	public void setCosto(float costo) {
		Costo = costo;
	}

	public float getImporte() {
		return Importe;
	}

	public void setImporte(float importe) {
		Importe = importe;
	}

	public float getIgv() {
		return Igv;
	}

	public void setIgv(float igv) {
		Igv = igv;
	}

	public float getTotal() {
		return Total;
	}

	public void setTotal(float total) {
		Total = total;
	}

}
