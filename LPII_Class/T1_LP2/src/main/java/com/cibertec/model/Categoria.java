package com.cibertec.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categoria")
public class Categoria implements Serializable {
	private static final long serialVersionUID = 1L;


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_cate;

    @Column(nullable = false, length = 100)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FrecuenciaCompra frecuencia_compra;

    public Categoria() {}

	public Long getId_cate() {
		return id_cate;
	}

	public void setId_cate(Long id_cate) {
		this.id_cate = id_cate;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public FrecuenciaCompra getFrecuencia_compra() {
		return frecuencia_compra;
	}

	public void setFrecuencia_compra(FrecuenciaCompra frecuencia_compra) {
		this.frecuencia_compra = frecuencia_compra;
	}

   
}