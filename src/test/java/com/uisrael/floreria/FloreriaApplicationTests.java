package com.uisrael.floreria;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.uisrael.floreria.infraestructura.persistencia.jpa.ClienteEntity;

@SpringBootTest
class FloreriaApplicationTests {

	@Test
	void contextLoads() {
		ClienteEntity cliente = new ClienteEntity();
		cliente.setNombres("Tatiana Montenegro");
	}

}
