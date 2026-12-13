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
@Table(name = "empresa_envio")
public class EmpresaEnvioEntity implements Serializable {/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_empresa_envio;
	
	@Column(length = 100, nullable = false, unique = true)
	private String nombre;
	
	@Column(length = 100, nullable = false)
	private String calle;
	
	@Column(length = 20, nullable = false)
	private String numero;
	
	@Column(length = 50)
	private String departamento;
	
	@Column(length = 20, nullable = false)
	private String telefono;
	
	@Column(nullable = false)
	private Boolean activo = true;

}
