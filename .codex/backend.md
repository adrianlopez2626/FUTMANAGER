# Backend: Especificaciones

## ⚙️ Tecnologías
- Java 17+
- Spring Boot 3.x
- Spring Web (REST)
- Spring Data JPA
- MySQL Driver
- JUnit 5 / Mockito

## 📁 Estructura Interna (com.futmanager)
- `entity`: JPA Entities (`Jugador`, `Equipo`, `CartaFut`)
- `repository`: Interfaces extendiendo `JpaRepository`
- `service`: Clases manejando la lógica de negocio.
- `controller`: Controladores HTTP definiendo la API.
- `dto`: Elementos comunes de respuesta o entrada para evitar exponer las Entities directamente.

## 📜 Endpoints principales
- `GET /api/jugadores`
- `POST /api/jugadores`
- `GET /api/equipos`
- `GET /api/cartas`
- `GET /api/test-results` (Ejecuta/Lee los tests y devuelve un sumario para el frontend)
