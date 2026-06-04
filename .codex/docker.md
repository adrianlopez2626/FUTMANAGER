# Docker: Especificaciones

## 🐳 Estructura de Contenedores

En el archivo `docker-compose.yml` en la raíz se deben levantar los siguientes servicios:
1. **mysql-db**: Contenedor oficial de MySQL.
   - Variables de entorno: `MYSQL_ROOT_PASSWORD`, `MYSQL_DATABASE`, etc.
   - Puertos: `3306:3306`

Nota: En el inicio, se levantará MySQL localmente mediante Docker para desarrollo. El backend Spring se puede ejecutar desde el host o eventualmente integrarlo al compose. Pero inicialmente, basta con mysql.
