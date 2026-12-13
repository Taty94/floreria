# 🌸 Florería E-commerce

Sistema backend para la gestión de ventas en línea de una florería, enfocado en la administración del catálogo botánico (especies y flores), clientes, vendedores, empresas de envío y pedidos a domicilio.

## 🛠️ Tecnologías

* **Lenguaje:** Java 17+
* **Framework:** Spring Boot 3.x (Spring Data JPA)
* **Base de Datos:** PostgreSQL
* **Gestor de Dependencias:** Maven

## 🏗️ Arquitectura

El proyecto está estructurado siguiendo principios de **Arquitectura Limpia (Clean Architecture)** para mantener desacopladas las reglas de negocio, la persistencia y la exposición de servicios.


## 📂 Estructura del Proyecto

```text
src/main/java/com/uisrael/floreria/
├── dominio/          # Entidades del modelo de negocio y reglas centrales
├── aplicacion/     # Casos de uso y lógica de aplicación (en progreso)
├── infraestructura/  # Persistencia JPA, configuración de BD y adaptadores
    └── persistencia/
        └── jpa/
            ├── ClienteEntity.java
            ├── FlorEntity.java
            └── ...
└── presentacion/    # Controladores REST y DTOs (pendiente)
```

## 🚀 Configuración Básica de Base de Datos

1. Crea una base de datos en PostgreSQL llamada `floreria_db`.
2. Configura tus credenciales locales en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/floreria_db
spring.datasource.username=postgres
spring.datasource.password=tu_password
spring.jpa.hibernate.ddl-auto=validate
```# floreria-ecommerce
Proyecto Desarrollo de Software - Universidad Israel - Sexto Semestre Informatica B
