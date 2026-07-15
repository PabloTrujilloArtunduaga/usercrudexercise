# User CRUD Application (Spring Boot)

Este es un proyecto de gestión de usuarios (CRUD) desarrollado con **Java** y **Spring Boot**. La aplicación permite realizar las operaciones básicas de administración de usuarios, incluyendo la creación, lectura, actualización y eliminación (CRUD) de registros almacenados en una base de datos.

## 🚀 Tecnologías Utilizadas

*   **Java 17+**
*   **Spring Boot 3.x**
*   **Spring Data JPA** (Hibernate)
*   **Thymeleaf** (Motor de plantillas para el frontend)
*   **Bootstrap 5.3** (Diseño y componentes UI)
*   **PostgreSQL / H2** (Base de datos)

## 📋 Características Principales

*   **Gestión de Usuarios:** Registro completo de usuarios con atributos de nombre, apellido, correo electrónico y edad.
*   **Validación de Datos:** Validación de campos obligatorios y formato de correo electrónico.
*   **Unicidad:** Validación a nivel de base de datos y lógica de controlador para asegurar que no existan correos electrónicos duplicados.
*   **Interfaz Moderna:** Diseño responsive mejorado con CSS personalizado y componentes de Bootstrap 5.
*   **Acciones CRUD:**
    *   **Create:** Formulario para añadir nuevos usuarios.
    *   **Read:** Listado interactivo de usuarios registrados.
    *   **Update:** Formulario con precarga de datos para edición segura.
    *   **Delete:** Eliminación de registros con confirmación.

## 🏗️ Modelo de Datos (Entidad `User`)

El sistema utiliza la entidad `User` mapeada mediante JPA con las siguientes restricciones:

| Campo | Tipo | Restricciones |
| :--- | :--- | :--- |
| `id` | Long | Primary Key, Generación automática (Identity) |
| `name` | String | Not Null |
| `lastName` | String | Not Null |
| `email` | String | Not Null, Unique, Máx 150 caracteres |
| `age` | int | Not Null |


### **Acceso:**
 Una vez iniciada la aplicación, accede a través de tu navegador en:
    `http://localhost:8080/users`

## 📁 Estructura del Proyecto

*   `src/main/java/.../controllers/`: Controladores de Spring Web para la gestión de rutas.
*   `src/main/java/.../models/`: Entidades JPA y DTOs (Data Transfer Objects).
*   `src/main/java/.../repository/`: Interfaz para la persistencia de datos (Spring Data JPA).
*   `src/main/resources/templates/`: Vistas HTML (Thymeleaf).
*   `src/main/resources/static/css/`: Hojas de estilos personalizadas.

---
*Desarrollado con fines de aprendizaje y práctica de Spring Boot.*
