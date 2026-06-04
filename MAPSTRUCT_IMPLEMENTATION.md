# Implementación de MapStruct

MapStruct ha sido incorporado al ecosistema de FutManager como motor principal para simplificar y acelerar las traducciones de objetos de dominio (Entities) a objetos de transferencia (DTOs).

## 1. Dependencias Añadidas al `pom.xml`

Para que MapStruct funcione requiere tanto la librería como un procesador de anotaciones durante la fase de compilación:

```xml
<dependency>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct</artifactId>
    <version>1.5.5.Final</version>
</dependency>
```

Y en el build configuration de Maven incluimos el procesador dentro del `maven-compiler-plugin`:
```xml
<path>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct-processor</artifactId>
    <version>1.5.5.Final</version>
</path>
```

## 2. Configuración Realizada e Interfaces de Mapeo

El enfoque primario fue crear un paquete independiente `com.futmanager.mapper` inyectando estos mappers como Beans reales de Spring.

**Ejemplo de uso de Configuración `componentModel`:**
```java
@Mapper(componentModel = "spring")
public interface JugadorMapper {
    @Mapping(source = "equipo.id", target = "equipoId")
    @Mapping(source = "equipo.nombre", target = "equipoNombre")
    JugadorDTO toDTO(Jugador jugador);

    @Mapping(source = "equipoId", target = "equipo.id")
    Jugador toEntity(JugadorDTO dto);
}
```

*Aquí MapStruct autogenerará una clase concreta `JugadorMapperImpl` anotada con `@Component` para que pueda ser resuelta mediante AutoWired en el constructor de nuestro `JugadorService`.*

## 3. Beneficios Obtenidos Frente al Mapeo Manual

- **Rendimiento Ultrarrápido**: MapStruct genera getters y setters puros en tiempo de compilación frente a enfoques que usan Reflection (como `ModelMapper`).
- **Seguridad en Tiempo de Compilación**: Cualquier propiedad que exista en el DTO pero no se pueda asociar en la Entidad (o viceversa), puede advertirte fallando la subida antes de enviar errores en Runtime.
- **Reducción radical de Boilerplate**: Eliminados más de 40 líneas de mapeo explícito verboso tipo `dto.setNombre(entidad.getNombre());`
- **Claridad de intenciones**: Al usar `@Mapping(source, target)`, se entiende a primera vista las transformaciones más especiales que ocurren (ej. "aplanamos" el nombre del equipo anidado `jugador.equipo.nombre` a un primitivo de primer nivel `equipoNombre`). 

La correcta ejecución de la Pipeline de Test (`mvn clean test`) corrobora que la serialización de todos los flujos de creación, lectura, actualización y eliminación sigue 100% activa.
