# Sistema Web de Gestión Académica

Aplicación web desarrollada con **Spring Boot** para la gestión de información académica, permitiendo administrar alumnos, carreras y cursos de forma estructurada.

El sistema incluye **registro de nuevos alumnos**, **listado de alumnos** y **listado de cursos con filtrado dinámico por carrera**, aplicando buenas prácticas de desarrollo backend y arquitectura en capas.

---


## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Thymeleaf
- Hibernate
- MySQL
- Maven
- Git

---

## Funcionalidades principales

- Registro de nuevos alumnos mediante formulario web.
- Listado de alumnos registrados.
- Asociación de alumnos a una carrera existente.
- Visualización de mensajes de éxito o error durante el registro.
- Listado de cursos.
- Relación entre cursos y carreras.
- Filtro dinámico de cursos según la carrera seleccionada.
- Persistencia de datos en base de datos relacional MySQL.

---

## Arquitectura del proyecto

El proyecto sigue una **arquitectura en capas** basada en el patrón **Modelo–Vista–Controlador (MVC)**, separando claramente responsabilidades:

- **Controller**: Manejo de peticiones HTTP y navegación entre vistas.
- **Service**: Lógica de negocio.
- **Repository**: Acceso a datos mediante Spring Data JPA.
- **Model**: Entidades JPA y relaciones entre tablas.
- **Templates**: Vistas HTML renderizadas con Thymeleaf.

### Estructura del proyecto
```text
src
└── main
    ├── java
    │   └── com.cibertec.examenuno
    │       ├── controllers
    │       ├── services
    │       ├── repositories
    │       └── models
    └── resources
        ├── templates
        │   ├── alumnos
        │   ├── carreras
        │   └── cursos
        └── application.yml

```
---

## Base de datos

La aplicación utiliza **MySQL** como base de datos relacional.

### Entidades principales:
- **Alumno**
- **Carrera**
- **Curso**

### Relaciones:
- Un **alumno** pertenece a una **carrera** (`@ManyToOne`).
- Un **curso** pertenece a una **carrera** (`@ManyToOne`).

Las entidades están mapeadas utilizando **JPA e Hibernate**, garantizando integridad referencial y persistencia eficiente.

---

## Ejecución del proyecto

### 1️⃣ Clonar el repositorio
```bash
git clone https://github.com/SusanVN/Sistema-Web-de-Gesti-n-Acad-mica.git
```

### 2️⃣ Crear la base de datos
```bash
CREATE DATABASE BD_Examen1;
```

### 3️⃣ Configurar la conexión en application.yml
```bash
spring:
datasource:
url: jdbc:mysql://localhost:3306/BD_Examen1
username: tu_usuario
password: tu_password
```
### 4️⃣ Ejecutar la aplicación
```bash
mvn spring-boot:run
```

---

## Acceso desde el navegador

Registro de alumnos: http://localhost:8080/nuevo

Lista de alumnos: http://localhost:8080/alumnos

Listado de cursos con filtro por carrera: http://localhost:8080/curso/listar

## Aprendizajes y competencias desarrolladas

- Desarrollo de aplicaciones web backend con Spring Boot.

- Implementación del patrón MVC.

- Uso de JPA e Hibernate para persistencia de datos.

- Modelado de entidades y relaciones en bases de datos relacionales.

- Integración backend–frontend con Thymeleaf.

- Diseño de formularios, validaciones y filtros dinámicos.

- Organización de proyectos siguiendo buenas prácticas de arquitectura.

