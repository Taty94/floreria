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
@Table(name = "detalle_pedido")
public class DetallePedidoEntity implements Serializable {/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_detalle_pedido;
	
	@Column(nullable = false)
	private Long id_pedido;
	
	@Column(nullable = false)
	private Long id_flor;
	
	@Column(nullable = false)
	private int cantidad;
	
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal precio_unitario;
	
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal subtotal;

}
