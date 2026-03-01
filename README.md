# ForoHub API

API REST desarrollada con Spring Boot como parte del Challenge Back-End.

ForoHub permite gestionar tópicos de un foro con autenticación basada en JWT.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- PostgreSQL
- Maven

---

## Funcionalidades

### Autenticación
- Login con usuario y contraseña
- Generación de token JWT
- Protección de endpoints con token

### CRUD de Tópicos
- Crear tópico
- Listar todos los tópicos
- Mostrar tópico específico
- Actualizar tópico
- Eliminar tópico

---

## Configuración del proyecto

### 1. Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/forohub.git
```

### 2. Configurar base de datos PostgreSQL

Crear una base de datos llamada `forohub` y editar `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/forohub
spring.datasource.username=postgres
spring.datasource.password=TU_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

### 3. Ejecutar la aplicación

Desde IntelliJ o usando:

```bash
mvn spring-boot:run
```

La API correrá en: `http://localhost:8080`

---

## Autenticación

### Login

**POST** `http://localhost:8080/login`

Body JSON:
```json
{
  "login": "admin",
  "password": "123456"
}
```

Respuesta:
```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

### Usar el token

Agregar en los headers de cada request:
```
Authorization: Bearer TU_TOKEN_AQUI
```

---

## Endpoints principales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | /login | Autenticación |
| GET | /topicos | Listar tópicos |
| GET | /topicos/{id} | Ver tópico específico |
| POST | /topicos | Crear tópico |
| PUT | /topicos/{id} | Actualizar tópico |
| DELETE | /topicos/{id} | Eliminar tópico |

---

## Estado del proyecto

- ✅ CRUD completo
- ✅ Seguridad con JWT
- ✅ Persistencia con PostgreSQL
- ✅ Arquitectura en capas

---

## Autora

**Magalí Coronel**  
Estudiante de Ingeniería en Informática  
Backend Developer en formación