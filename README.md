# ⚽ FutManager

Aplicación full stack que simula un gestor de jugadores estilo FUT (Ultimate Team). Permite gestionar jugadores, equipos y cartas FUT con un diseño visual premium.

## 🧱 Stack Tecnológico

| Capa           | Tecnología                 |
|----------------|----------------------------|
| Frontend       | React + Vite               |
| Backend        | Spring Boot (Java 17+)     |
| Base de Datos  | MySQL (Docker)             |
| Pruebas        | JUnit 5 + Mockito          |
| Contenedores   | Docker + Docker Compose    |

## 🚀 Puesta en Marcha

### 1. Levantar MySQL con Docker

```bash
docker-compose up -d
```

### 2. Ejecutar el Backend

```bash
cd backend
chmod +x mvnw
./mvnw spring-boot:run
```

El backend arranca en **http://localhost:8080**

### 3. Ejecutar el Frontend

```bash
cd frontend
npm install  # (solo la primera vez)
npm run dev
```

El frontend arranca en **http://localhost:5173**

## 📡 Endpoints API

| Método | Endpoint              | Descripción                         |
|--------|-----------------------|-------------------------------------|
| GET    | /api/equipos          | Listar todos los equipos            |
| POST   | /api/equipos          | Crear un equipo                     |
| GET    | /api/jugadores        | Listar todos los jugadores          |
| POST   | /api/jugadores        | Crear un jugador                    |
| GET    | /api/cartas           | Listar todas las cartas FUT         |
| POST   | /api/cartas           | Crear una carta FUT                 |
| GET    | /api/test-results     | Ejecutar tests JUnit y ver reporte  |

## 🧪 Tests

```bash
cd backend
./mvnw test
```

Los tests se pueden ejecutar también desde el **Panel de Tests** en el frontend.

## 📁 Estructura

```
FutManager/
├── backend/          (Spring Boot)
├── frontend/         (React + Vite)
├── .codex/           (Instrucciones para agentes IA)
├── docker-compose.yml
└── README.md
```
