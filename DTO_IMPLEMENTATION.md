# Implementación de DTOs en FutManager

Este documento detalla la estructura y refactorización realizada para implementar el patrón DTO (Data Transfer Object) en la API del proyecto FutManager, salvaguardando las entidades de base de datos directamente de la capa de presentación.

## 1. DTOs Existentes

Para adaptarse a la estructura y necesidades reales del frontend (y del contrato actual de entidades), la aplicación utiliza los siguientes DTOs:

- **`JugadorDTO`**: Contiene la información del jugador, así como la resolución de la entidad relacionada `Equipo` (`equipoId`, `equipoNombre`). 
- **`EquipoDTO`**: Transporta datos clave como `id`, `nombre` y `liga`.
- **`CartaFutDTO`**: Modela todos los attributes visuales y las estadísticas de la carta FUT, unificando la lectura de la entidad `CartaFut` y de su `Jugador` asociado (`jugadorId`, `jugadorNombre`, `equipoNombre`, `nacionalidad`, etc).

> Hemos **eliminado** la duplicidad de DTOs de creación (`CreateJugadorDTO`, `CreateCartaDTO`), consolidando las operaciones de creación y actualización para que reciban los DTOs principales, simplificando radicalmente la capa de red.

## 2. Modificaciones en Capa de Red (`Controllers`)

Los Controladores REST han sido actualizados garantizando que las respuestas sean siempre representaciones seguras mediante generics:
- Reciben `DTOs` en los parámetros de request (`@RequestBody`).
- Devuelven `ResponseEntity<DTO>` en el retorno de las llamadas de éxito.
No exponen jamás una Entidad manejada por Hibernate.

**Ejemplo modificado:**
```java
@PostMapping
public ResponseEntity<JugadorDTO> create(@RequestBody JugadorDTO dto) {
    return ResponseEntity.ok(jugadorService.create(dto));
}
```

## 3. Modificaciones en Lógica de Negocio (`Services`)

Los `Service` han sido restructurados para hacer de pasarela exclusiva de mapeo en sus fronteras:
- Reciben los `DTOs` procedentes de los Controladores.
- Realizan validaciones de relación (búsqueda de FK como el `equipo_id` en BBDD).
- Delegan al Mapper generado por MapStruct la conversión: `mapper.toEntity(dto)` o `mapper.toDTO(entity)`.

## 4. Mappers Adicionados

Hemos delegado la responsabilidad manual de mapeo (que existía como métodos en los `Service`, propensos a fallos y muy acoplados) a interfaces procesados estáticamente:
1. `JugadorMapper`
2. `EquipoMapper`
3. `CartaFutMapper`

## ✨ Ventajas de esta Arquitectura

1. **Evita Exposición Sensible y Referencias Circulares**: Al cortar la estructura JPA antes del serializador (Jackson), bloqueamos inyecciones inesperadas, evitamos ciclos como las relaciones *bidireccionales*, o el parseo infinito si un `Jugador` contuviera su `Equipo` entero.
2. **Homogeneización del Contrato API**: Un modelo DTO asegura que la respuesta del endpoint permanezca estable inclusive si las tablas de base de datos evolucionan en un futuro a nombres de columna diferentes.
3. **Mantenibilidad Estricta**: Cada capa cumple el Principio de Responsabilidad Única (SRP); los repositorios lidian con Entidades, los Controladores lidian con DTOs.
