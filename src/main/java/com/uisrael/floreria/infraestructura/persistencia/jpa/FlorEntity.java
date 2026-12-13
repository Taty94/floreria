package com.uisrael.floreria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "flor")
public class FlorEntity implements Serializable {/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_flor;
	
	@Column(nullable = false)	
	private Long id_especie;
	
	@Column(length = 20, nullable = false, unique=true)	
	private String codigo_flor;
	
	@Column(length = 100, nullable = false)	
	private String nombre;
	
	@Column(nullable = false, precision = 10, scale = 2)	
	private BigDecimal precio_venta;
	
	@Column(nullable = false)
	private int stock=0;
	
	@Column(nullable = false)
	private Boolean activo = true;
	
}
