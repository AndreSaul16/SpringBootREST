<p align="center">
  <img src="https://github.com/user-attachments/assets/triple_project_hero_1772404460153.png" alt="Triple Project Hero" width="100%">
</p>

# 🚀 Triple Project - API RESTful y Cliente Java

[![Java](https://img.shields.io/badge/Java-17+-orange?style=for-the-badge&logo=java)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.5-brightgreen?style=for-the-badge&logo=spring-boot)](https://spring.io/projects/spring-boot)
[![SQLite](https://img.shields.io/badge/SQLite-Data-003B57?style=for-the-badge&logo=sqlite)](https://www.sqlite.org/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apache-maven)](https://maven.apache.org/)

**Triple Project** es una solución robusta y moderna que integra una API backend potente con un cliente de consola intuitivo, diseñado para la gestión eficiente de autores y sus obras literarias.

---

## 🏛️ Arquitectura del Sistema

El sistema sigue una arquitectura cliente-servidor desacoplada:

- **Backend (Spring Boot 3.2.5)**: 
  - Persistencia con **Spring Data JPA** y **SQLite**.
  - Generación automática de esquema (`ddl-auto=update`).
  - Base de datos local: `tripleproject.db`.
- **Frontend (Java CLI)**:
  - Cliente ligero basado en `java.net.http.HttpClient`.
  - Interfaz interactiva por consola con gestión de errores.

---

## ✨ Características Principales

- **🏛️ Arquitectura RESTful**: Endpoints limpios y documentados.
- **💾 Persistencia con SQLite**: Base de datos ligera y portátil sin configuración compleja.
- **🛠️ Spring Data JPA**: Capa de acceso a datos optimizada y escalable.
- **📖 Documentación Interactiva**: Integración completa con Swagger/OpenAPI.
- **💻 Cliente Pro**: Interfaz de consola reactiva para interactuar con la API en tiempo real.

---

## 🛠️ Tecnologías Utilizadas

| Componente | Tecnología |
| :--- | :--- |
| **Backend** | Spring Boot 3.2.5 |
| **Persistencia** | Spring Data JPA / Hibernate |
| **Base de Datos** | SQLite |
| **Documentación** | Swagger UI (Springdoc OpenAPI) |
| **Gestor de Dependencias** | Maven |

---

## 📊 Modelo de Datos

El sistema gestiona una relación **1:N** entre Autores y Libros:
- **Autor**: ID, Nombre, Nacionalidad.
- **Libro**: ID, Título, Año de Publicación, ID de Autor.

---

## 🔌 Endpoints de la API

### Autores
- `GET /api/autores` - Listar todos.
- `POST /api/autores` - Crear nuevo.
- `PUT /api/autores/{id}` - Actualizar asistente.
- `DELETE /api/autores/{id}` - Eliminar.

### Libros
- `GET /api/libros` - Listar todos.
- `POST /api/libros/autor/{id}` - Vincular libro a autor.
- `DELETE /api/libros/{id}` - Eliminar.

---

## 🚀 Guía de Instalación y Ejecución

### 1️⃣ Pre-requisitos
- **Java 17** o superior instalado.
- **Maven 3.6** o superior.

### 2️⃣ Compilación
Desde la raíz del proyecto, genera el paquete ejecutable:
```bash
mvn clean package
```

### 3️⃣ Lanzamiento del Servidor
Inicia la infraestructura del backend:
```bash
java -cp target/triple-project-1.0.0.jar org.springframework.boot.loader.JarLauncher
```
> [!NOTE]
> El servidor estará disponible en: `http://localhost:12345`

### 4️⃣ Lanzamiento del Cliente
Abre una nueva terminal y ejecuta la interfaz de usuario:
```bash
java -cp target/triple-project-1.0.0.jar com.tripleproject.client.MainCliente
```

---

## 📚 Documentación y Recursos

- **⚡ Swagger UI**: [Explorar Endpoints](http://localhost:12345/swagger-ui/index.html)
- **📂 Javadoc**: Consulta la documentación técnica en `target/site/apidocs/index.html`.

---
<p align="center">Desarrollado con ❤️ por el equipo de Triple Project</p>

