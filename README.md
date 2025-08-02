
# InventoryAppSpringBoot

Este es un proyecto de ejemplo desarrollado con **Spring Boot** que implementa un sistema CRUD básico para la gestión de productos. La aplicación permite listar, agregar, actualizar y eliminar productos, utilizando Spring Data JPA para la persistencia en base de datos.

## Tecnologías utilizadas

- Java 20
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- MySQL
- Maven

## Estructura del proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com.inventory/
│   │       ├── controller/         # Controladores REST
│   │       │   └── ProductController.java
│   │       ├── model/              # Entidades JPA
│   │       │   └── Product.java
│   │       ├── repository/         # Repositorios JPA
│   │       │   └── ProductRepository.java
│   │       └── InventoryAppSpringBootApplication.java
│   └── resources/
│       ├── application.properties  # Configuración de base de datos
│       └── static/                 # Archivos estáticos (si aplica)
└── test/                          # Pruebas (pendientes o futuras)
```

## Configuración

### 1. Base de datos

Asegúrate de tener una base de datos MySQL en funcionamiento con una tabla llamada `products`.

**Ejemplo de estructura básica**:
```sql
CREATE TABLE products (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  quantity INT,
  price DOUBLE
);
```

### 2. Configura `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tu_basedatos
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

> Asegúrate de cambiar las credenciales y nombre de base de datos a los tuyos.

---

## Ejecución del proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/oNEOBYTEo/inventoryAppSpringBoot
   ```

2. Entra al proyecto:
   ```bash
   cd InventoryAppSpringBoot
   ```

3. Ejecuta el proyecto:
    - Desde tu IDE (IntelliJ, Eclipse, etc.)
    - O con Maven:
      ```bash
      ./mvnw spring-boot:run
      ```

---

## Endpoints

| Método | URL                  | Descripción                      |
|--------|----------------------|----------------------------------|
| GET    | `/api/products`      | Listar todos los productos       |
| GET    | `/api/products/{id}` | Obtener producto por ID          |
| POST   | `/api/products`      | Crear un nuevo producto          |
| PUT    | `/api/products/{id}` | Actualizar un producto existente |
| POST   | `/api/products/{id}` | Borrar un pr oducto              |

> Puedes probar los endpoints con Postman, cURL o tu navegador si usas `GET`.

---

## Licencia

Este proyecto es solo para fines educativos.

---
