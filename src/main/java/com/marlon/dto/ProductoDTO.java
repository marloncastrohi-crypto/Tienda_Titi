package com.marlon.dto;

import java.util.List;
import java.util.Set;

import com.marlon.model.Categoria;
import com.marlon.model.Proveedor;

public class ProductoDTO {
	private int id;
	private String nombre;
	private String descripcion;
	private double precio_compra;
	private String tipo;
	private int cantidad; 
    private Set<Categoria> categorias;
	private Proveedor proveedor; 
	private String imagen;
	public ProductoDTO(int id, String nombre, String descripcion, double precio_compra, String tipo, int cantidad,
			Set<Categoria> categorias, Proveedor proveedor, String imagen) {

		this.id = id;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio_compra = precio_compra;
		this.tipo = tipo;
		this.cantidad = cantidad;
		this.categorias = categorias;
		this.proveedor = proveedor;
		this.imagen = imagen;
	}
	public ProductoDTO() {
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public double getPrecio_compra() {
		return precio_compra;
	}
	public void setPrecio_compra(double precio_compra) {
		this.precio_compra = precio_compra;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public Set<Categoria> getCategorias() {
		return categorias;
	}
	public void setCategorias(Set<Categoria> categorias) {
		this.categorias = categorias;
	}
	public Proveedor getProveedor() {
		return proveedor;
	}
	public void setProveedor(Proveedor proveedor) {
		this.proveedor = proveedor;
	}
	public String getImagen() {
		return imagen;
	}
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}
}
