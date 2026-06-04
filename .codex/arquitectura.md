# Arquitectura

El sistema es una aplicación de 3 capas contenerizada.

## 🗺️ Diagrama de Capas
- **Frontend** (React): UI rica para la interacción del usuario. Se comunica mediante APIs REST al backend.
- **Backend** (Spring Boot): Exposición de API REST, Lógica de Negocio y Gestión de la Persistencia de Datos.
- **Base de Datos** (MySQL): Persistencia de información del negocio. Funciona en un contenedor Docker.

## 🛣️ Flujo de Datos
1. UI -> (HTTP GET/POST/PUT/DELETE) -> Backend Controllers
2. Backend Controllers -> Services (Business Logic)
3. Services -> Repositories (Spring Data JPA) -> MySQL (Docker)

## 📁 Estructura del repositorio
FutManager/
├── backend/ (Proyecto Maven y Spring Boot)
├── frontend/ (Proyecto React y Vite)
└── docker-compose.yml
