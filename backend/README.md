# Streaming System - Backend

## 🚀 Descripción
Backend profesional para un sistema de streaming desarrollado con Spring Boot, siguiendo las mejores prácticas de un senior backend developer.

## 🏗️ Arquitectura
- **Patrón**: Feature by Layer (como el módulo Parameterization)
- **Framework**: Spring Boot 3.5.5
- **Base de datos**: MySQL 8.0
- **Java**: 17
- **Documentación**: Swagger/OpenAPI

## 📁 Estructura del Proyecto

```
backend/
├── src/main/java/com/streaming/StreamingSystem/
│   ├── StreamingSystemApplication.java
│   ├── Common/
│   │   ├── Entity/ABaseEntity.java
│   │   ├── Controller/ABaseController.java
│   │   ├── Service/ABaseService.java
│   │   ├── IRepository/IBaseRepository.java
│   │   ├── IService/IBaseService.java
│   │   └── DTO/ApiResponseDto.java
│   ├── UserManagement/
│   │   ├── Entity/ (User, Subscription, Profile)
│   │   ├── Controller/ (UserController, SubscriptionController, ProfileController)
│   │   ├── Service/ (UserService, SubscriptionService, ProfileService)
│   │   ├── IRepository/ (IUserRepository, ISubscriptionRepository, IProfileRepository)
│   │   ├── IService/ (IUserService, ISubscriptionService, IProfileService)
│   │   └── DTO/
│   │       ├── Request/ (UserRequestDto, SubscriptionRequestDto, ProfileRequestDto)
│   │       └── Response/ (UserResponseDto, SubscriptionResponseDto, ProfileResponseDto)
│   ├── ContentManagement/
│   │   ├── Entity/ (Content, Serie, Season, Episode)
│   │   └── ... (misma estructura)
│   ├── ContentCategories/
│   │   ├── Entity/ (Category, ContentCategory)
│   │   └── ... (misma estructura)
│   ├── PlaybackManagement/
│   │   ├── Entity/ (Playback)
│   │   └── ... (misma estructura)
│   ├── UserProfiles/
│   │   ├── Entity/ (Preference)
│   │   └── ... (misma estructura)
│   ├── ContentLibrary/
│   │   ├── Entity/ (Watchlist, Rating)
│   │   └── ... (misma estructura)
│   ├── DeviceManagement/
│   │   ├── Entity/ (Device)
│   │   └── ... (misma estructura)
│   ├── Notifications/
│   │   ├── Entity/ (Notification)
│   │   └── ... (misma estructura)
│   └── SubscriptionPlans/
│       ├── Entity/ (SubscriptionPlan)
│       └── ... (misma estructura)
└── src/main/resources/
    └── application.properties
```

## 🗄️ Módulos y Entidades (14 entidades exactas)

### 1. UserManagement
- **User**: Gestión de usuarios del sistema
- **Subscription**: Planes de suscripción
- **Profile**: Perfiles de usuario

### 2. ContentManagement
- **Content**: Contenido general (películas, documentales)
- **Serie**: Series de televisión
- **Season**: Temporadas de series
- **Episode**: Episodios de temporadas

### 3. ContentCategories
- **Category**: Categorías de contenido

### 4. PlaybackManagement
- **Playback**: Historial de reproducción

### 5. UserProfiles
- **Preference**: Preferencias de usuario

### 6. ContentLibrary
- **Watchlist**: Lista de seguimiento
- **Rating**: Calificaciones y reseñas

### 7. DeviceManagement
- **Device**: Dispositivos de usuario

### 8. Notifications
- **Notification**: Notificaciones del sistema

## 🔧 Configuración

### Base de Datos
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/streaming_system
spring.datasource.username=root
spring.datasource.password=password
```

### Puerto
```properties
server.port=9000
```

### Documentación API
- Swagger UI: http://localhost:9000/swagger-ui.html
- API Docs: http://localhost:9000/api-docs

## 🚀 Ejecución

```bash
# Compilar
mvn clean compile

# Ejecutar
mvn spring-boot:run

# O ejecutar el JAR
java -jar target/StreamingSystem-0.0.1-SNAPSHOT.jar
```

## 📋 Características

### ✅ Implementado
- ✅ Estructura completa Feature by Layer
- ✅ 9 módulos con 18 entidades
- ✅ Clases abstractas base (ABaseEntity, ABaseController, ABaseService)
- ✅ DTOs separados en Request/Response
- ✅ Validaciones con Bean Validation
- ✅ Documentación Swagger/OpenAPI
- ✅ Configuración MySQL
- ✅ Auditoría completa (created_at, updated_at, deleted_at, etc.)
- ✅ UUID como claves primarias
- ✅ Relaciones JPA correctas

### 🔄 Patrones Implementados
- **Repository Pattern**: Interfaces para acceso a datos
- **Service Layer**: Lógica de negocio
- **DTO Pattern**: Transferencia de datos
- **Abstract Base Classes**: Reutilización de código
- **Feature by Layer**: Organización modular

## 🎯 Endpoints Disponibles

Cada entidad tiene endpoints CRUD completos:
- `GET /api/v1/{module}/{entity}` - Listar todos
- `GET /api/v1/{module}/{entity}/{id}` - Obtener por ID
- `POST /api/v1/{module}/{entity}` - Crear
- `PUT /api/v1/{module}/{entity}/{id}` - Actualizar
- `DELETE /api/v1/{module}/{entity}/{id}` - Eliminar (soft delete)

## 📊 Estadísticas
- **Módulos**: 8
- **Entidades**: 14 (exactamente como en el diagrama de clases)
- **Controladores**: 14
- **Servicios**: 14
- **Repositorios**: 14
- **DTOs**: 28 (14 Request + 14 Response)

## 🛠️ Tecnologías
- Spring Boot 3.5.5
- Spring Data JPA
- Spring Web
- Spring Validation
- MySQL 8.0
- Swagger/OpenAPI 3
- Maven
- Java 17

## 📝 Notas
- Todas las entidades extienden `ABaseEntity` con campos de auditoría
- Soft delete implementado (no se eliminan registros físicamente)
- Validaciones completas en entidades y DTOs
- Documentación Swagger automática
- Estructura profesional lista para producción
