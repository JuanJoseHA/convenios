# Contexto del Proyecto ConveniosColaboracion

Este proyecto es una aplicación Spring Boot desarrollada en Java para gestionar convenios de colaboración entre empresas y asesores externos.

## Tecnologías Principales
- **Framework**: Spring Boot (versión basada en el pom.xml)
- **Lenguaje**: Java
- **Base de Datos**: Configurada en application.properties (probablemente H2 o similar para desarrollo)
- **Dependencias**: Incluye Spring Web, Spring Data JPA, Spring Boot Starter Test, etc.

## Estructura del Proyecto
La aplicación sigue una arquitectura en capas típica de Spring Boot:
- **modelo/**: Entidades JPA (Empresa, Convenio, AsesorExterno)
- **repositorio/**: Interfaces de repositorio con Spring Data JPA
- **servicio/**: Lógica de negocio con interfaces e implementaciones
- **controlador/**: Endpoints REST para APIs
- **dto/**: Objetos de transferencia de datos
- **mappear/**: Mapeadores entre entidades y DTOs
- **excepcion/**: Manejo de excepciones personalizadas

## Entidades Principales
- **Empresa**: Representa las empresas involucradas en los convenios
- **Convenio**: Acuerdos de colaboración
- **AsesorExterno**: Asesores asociados a las empresas

## Configuración
- Archivo principal: `src/main/resources/application.properties`
- Aplicación principal: `ConveniosApplication.java`

## Ejecución
Para ejecutar el proyecto:
1. Asegúrate de tener Maven instalado
2. Ejecuta `mvn spring-boot:run` desde la raíz del proyecto
3. La aplicación se ejecutará en el puerto configurado (por defecto 8080)

## Endpoints API
La aplicación expone los siguientes endpoints REST para gestionar las entidades. Todos los endpoints devuelven datos en formato JSON.

### Asesores Externos (`/api/asesores`)
- **POST** `/api/asesores`: Crear un nuevo asesor externo. Recibe un JSON con los datos del asesor.
- **GET** `/api/asesores/{id}`: Obtener un asesor específico por ID.
- **GET** `/api/asesores`: Obtener todos los asesores externos.
- **GET** `/api/asesores/alumno/{alumnoId}`: Obtener el nombre del asesor externo asignado a un alumno específico (retorna String, usado para generación de PDF).
- **PUT** `/api/asesores/{id}`: Actualizar un asesor existente. Recibe un JSON con los datos actualizados.
- **DELETE** `/api/asesores/{id}`: Eliminar un asesor por ID.

### Convenios (`/api/convenios`)
- **POST** `/api/convenios`: Crear un nuevo convenio. Recibe un JSON con los datos del convenio.
- **GET** `/api/convenios/{id}`: Obtener un convenio específico por ID.
- **GET** `/api/convenios/{id}/asesores`: Obtener un convenio con su lista de asesores asociados.
- **GET** `/api/convenios`: Obtener todos los convenios.
- **PUT** `/api/convenios/{id}`: Actualizar un convenio existente. Recibe un JSON con los datos actualizados.
- **DELETE** `/api/convenios/{id}`: Eliminar un convenio por ID.

### Empresas (`/api/empresas`)
- **POST** `/api/empresas`: Crear una nueva empresa. Recibe un JSON con los datos de la empresa.
- **GET** `/api/empresas/{id}`: Obtener una empresa específica por ID.
- **GET** `/api/empresas/{id}/convenios`: Obtener una empresa con su lista de convenios asociados.
- **GET** `/api/empresas/{id}/asesores`: Obtener una empresa con su lista de asesores asociados.
- **GET** `/api/empresas`: Obtener todas las empresas.
- **PUT** `/api/empresas/{id}`: Actualizar una empresa existente. Recibe un JSON con los datos actualizados.
- **DELETE** `/api/empresas/{id}`: Eliminar una empresa por ID.

### Notas sobre Conexión
- La aplicación utiliza CORS habilitado para permitir conexiones desde cualquier origen (en AsesorExternoControlador).
- Los endpoints requieren JSON válido en el body para POST y PUT.
- Respuestas incluyen códigos HTTP estándar (200 OK, 201 Created, etc.).
- Manejo de excepciones para recursos no encontrados.

## Notas Adicionales
- Pruebas unitarias en `src/test/java/`
- Recursos estáticos en `src/main/resources/static/`
- Templates en `src/main/resources/templates/` (si usa Thymeleaf o similar)

Este contexto es suficiente para entender la estructura, ejecutar el proyecto y hacer conexiones a los endpoints API.