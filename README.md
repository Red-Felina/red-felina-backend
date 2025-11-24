# 🐾 Red Felina – Backend

Backend del sistema **Red Felina**, una plataforma diseñada para gestionar colonias felinas, turnos de voluntariado y usuarios con diferentes roles.  
Este backend está desarrollado con **Spring Boot**, utilizando autenticación con **JWT**, acceso a base de datos mediante **Spring Data JPA**, y arquitectura modular para facilitar la escalabilidad.

---

## 🎯 Objetivo del proyecto

Proveer una API robusta y segura que permita la gestión completa de colonias felinas, turnos y voluntarios, ofreciendo a coordinadores y administradores una herramienta eficaz para organizar y supervisar las actividades diarias del programa Red Felina.

---

## 🚀 Características principales

- **Autenticación y autorización con JWT**
- **Gestión de usuarios y roles**
  - Coordinadores
  - Voluntarios
- **CRUD de colonias**
  - Activar/desactivar colonias
- **Gestión de turnos**
  - Crear turnos
  - Consultar turnos del día
- **Listado de voluntarios activos**
- **Validaciones y manejo de excepciones personalizado**
- **DTOs y Mappers para separar capas**
- **Estructura REST clara y escalable**

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|-----------|-----|
| **Java 17+** | Lenguaje principal |
| **Spring Boot** | Framework backend |
| **Spring Security** | Autenticación y autorización |
| **JWT** | Manejo de sesiones sin estado |
| **Spring Data JPA** | Repositorios y acceso a base de datos |
| **MySQL / PostgreSQL** (según configuración) | Base de datos |
| **Lombok** | Reducción de boilerplate |
| **ModelMapper o MapStruct** | Mapeo entre entidades y DTOs |

---

## 📁 Estructura de carpetas (propuesta)

```
src/main/java/com/redfelina/red_felina_backend/
│── controller/
│── service/
│── repository/
│── entity/
│── dto/
│── mapper/
│── security/
│   ├── config/
│   ├── jwt/
│── exception/
│── RedFelinaBackendApplication.java
```

## ⚙️ Instalación y configuración
1. Clonar el repositorio

```
git clone [https://github.com/turepo/red-felina-backend.git](https://github.com/Red-Felina/red-felina-backend.git
cd red-felina-backend

```

2. Configurar la base de datos en application.properties o .yml

Ejemplo:

```
spring.datasource.url=jdbc:mysql://localhost:8080/redfelina
spring.datasource.username=root
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect

```

3. Configurar JWT

```
jwt.secret=clave-super-secreta
jwt.expiration=86400000

```

4. Construir el proyecto

```
mvn clean install
```

## 📡 Endpoints principales (resumen)
Auth

- POST /auth/register

- POST /auth/login

Colonias

- GET /colonias/active

- POST /colonias

- PUT /colonias/{id}

- PATCH /colonias/{id}/activar

- PATCH /colonias/{id}/desactivar

Turnos

- POST /turnos

- GET /turnos/hoy

Voluntarios

- GET /voluntarios/activos

## 🐾 Sobre Red Felina

Sistema creado para apoyar la gestión de colonias felinas y mejorar la coordinación del voluntariado, aportando herramientas de administración, registro y planificación.

## Team
- 👩‍💻 **Developer** → [Luisa Moreno - GitHub](https://github.com/LuMorenoM)  
