package com.uisrael.floreria.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pedido")
public class PedidoEntity implements Serializable {/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_pedido;
	
	@Column(nullable = false)
	private Long id_cliente;
	
	@Column(nullable = false)
	private Long id_vendedor;
	
	@Column(nullable = false)
	private Long id_empresa_envio;
	
	@Column(length = 30, nullable = false)
	private String numero_pedido;
	
	@Column( nullable = false)
	private LocalDateTime  fecha_venta;
	
	@Column( nullable = false)
	private LocalDateTime fecha_entrega;
	
	@Column(nullable = false, length = 20)
	private String estado;
	
	@Column(nullable = false, length = 100)
	private String calle;
	
	@Column(nullable = false, length = 20)
	private String numero;
	
	@Column(length = 50)
	private String departamento;
	
	@Column(nullable = false, precision = 10, scale = 2)	
	private BigDecimal costo_envio;
	
	@Column(nullable = false, precision = 10, scale = 2)	
	private BigDecimal importe_total;
	
}
