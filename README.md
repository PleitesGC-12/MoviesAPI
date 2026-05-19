# 🎬 MoviesAPI

Una API REST desarrollada con Spring Boot para consultar y gestionar información sobre películas famosas. Este proyecto de práctica implementa buenas prácticas de desarrollo, incluyendo mapeo de DTOs, validación de datos y documentación automatizada.

## 🛠️ Tecnologías y Herramientas

Este proyecto está construido con el siguiente stack tecnológico:

* ☕ **Java:** 21
* 🏗 **Framework:** Spring Boot 3.5.9
* 🔧 **Gestor de dependencias:** Gradle
* 🐘 **Base de Datos:** PostgreSQL
* 💾 **Persistencia:** Spring Data JPA / Spring Data REST
* 🗺 **Mapeo de Objetos:** MapStruct 1.6.3
* 🔩 **Reducción de Boilerplate:** Lombok
* ✅ **Validación:** Spring Boot Starter Validation
* 📚 **Documentación:** SpringDoc OpenAPI (Swagger)

---

## 🚀 Instrucciones de Ejecución (Para desarrollo local)

Para correr este proyecto en tu máquina local, sigue estos pasos:

### 1. Requisitos previos
* Tener instalado **Java 21** o superior.
* Tener instalado y en ejecución **PostgreSQL**.

### 2. Configuración de la Base de Datos
Crea una base de datos en tu servidor local de PostgreSQL. Luego, asegúrate de configurar las credenciales en tu archivo `src/main/resources/application.properties` (o `.yml`). Debería verse similar a esto:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/nombre_de_tu_base_de_datos
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA
spring.jpa.hibernate.ddl-auto=update
```
### 3. Clonar el repositorio
```
git clone <URL_DE_TU_REPOSITORIO>
cd <NOMBRE_DE_LA_CARPETA>
```

### 4. Ejecutar la aplicación
```
# En Linux/macOS
./gradlew bootRun
```
```
# En Windows
gradlew.bat bootRun
```
---
## 📡 Endpoints Principales
La API tiene configurado el context path /movies-play/api/v1. 
Todos los endpoints listados a continuación parten de esa ruta base (ej. http://localhost:8080/movies-play/api/v1/movies).

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **GET** | `/movies` | Retorna una lista con todas las películas disponibles. |
| **GET** | `/movies/{id}` | Busca y retorna una película específica por su ID. |
| **POST** | `/movies` | Crea y guarda una nueva película en la base de datos. |
| **PUT** | `/movies/{id}` | Actualiza la información de una película existente. |
| **DELETE**| `/movies/{id}` | Elimina una película basándose en su ID. |
---
## 📚 Documentación de la API
Este proyecto utiliza Springdoc OpenAPI para generar documentación interactiva.
Una vez que la aplicación esté en ejecución, puedes explorar y probar todos los endpoints 
directamente desde tu navegador ingresando a:

```
https://www.google.com/search?q=http://localhost:8080/movies-play/api/v1/docs
```
