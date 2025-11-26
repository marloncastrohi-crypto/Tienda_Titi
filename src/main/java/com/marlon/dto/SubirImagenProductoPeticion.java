package com.marlon.dto;

public class SubirImagenProductoPeticion {
	private int productoId;
	private String imagenBase64;
	
	public SubirImagenProductoPeticion() {
		
	}

	public SubirImagenProductoPeticion(int productoId, String imagenBase64) {
		this.productoId = productoId;
		this.imagenBase64 = imagenBase64;
	}

	public int getProductoId() {
		return productoId;
	}

	public void setProductoId(int productoId) {
		this.productoId = productoId;
	}

	public String getImagenBase64() {
		return imagenBase64;
	}

	public void setImagenBase64(String imagenBase64) {
		this.imagenBase64 = imagenBase64;
	}
	
}
