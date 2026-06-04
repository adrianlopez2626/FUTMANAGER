# Pruebas: Especificaciones

## 🧨 Requisitos de Testing
- Capa a probar: Predominantemente Backend.
- Framework: **JUnit 5**.

## 🧐 Tipos de pruebas
1. **Unitarias**: Services y Transformers usando Mockito.
2. **Integración**: TestContainers o @DataJpaTest para probar los repositorios y la persistencia en H2 para pruebas (o test containers de MySQL).

## 📊 Reportes
El backend debe generar poder ser testeado y debe existir un endpoint `/api/test-results` que devuelva, simulada o real, una estadística de los tests de JUnit, por ejemplo parseando los reportes XML de surefire si están generados, para mandarlos al Frontend.
