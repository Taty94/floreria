package com.uisrael.floreria.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "especie")
public class EspecieEntity implements Serializable {/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id_especie;
	
	@Column(length = 100,nullable = false ,unique=true)
	private String nombre;
	
	@Column(length = 50, nullable = false)
	private String epoca_floracion;
	
	@Column(length = 50, nullable = false)
	private String estacion_plantacion;
	
	@Column(length = 100, nullable = false)
	private String tipo_suelo_apropiado;
	
	@Column(length = 50, nullable = false)
	private String tiempo_recomendado;
	
	@Column(nullable = false)
	private Boolean activo=true;
}
