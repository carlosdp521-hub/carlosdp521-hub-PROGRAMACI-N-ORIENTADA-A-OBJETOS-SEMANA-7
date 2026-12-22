# TiendaElectronicosReportes - Versión revisada final

Proyecto Java para la Semana 7 de Programación Orientada a Objetos. Incluye aplicación gráfica Swing, conexión JDBC con MySQL y reportes JasperReports para inventario y ventas diarias.

## Estado de revisión

Se revisó la estructura del proyecto y se corrigieron detalles para facilitar su ejecución en VS Code y Eclipse:

- `Main.java` mejorado con manejo de errores y apariencia nativa del sistema.
- `VentaDAO.java` corregido con transacción JDBC completa, `commit`, `rollback` y cierre seguro de conexión.
- Estructura Maven validada: `src/main/java` y `src/main/resources`.
- Archivos `.jrxml` ubicados en `src/main/resources/reportes`.
- Reportes cargados mediante `getResourceAsStream`, evitando errores de ruta.
- Sintaxis Java revisada con compilación local usando clases auxiliares para JasperReports.
- XML de los reportes validado correctamente.

> Nota: en este entorno no se pudo ejecutar Maven porque el comando `mvn` no está instalado. En VS Code, con Maven instalado, el proyecto debe compilar descargando automáticamente las dependencias indicadas en `pom.xml`.

## Requisitos

- Java JDK 17 o superior.
- Visual Studio Code o Eclipse.
- Extension Pack for Java en VS Code.
- Apache Maven.
- MySQL Server.

## Base de datos y configuración

Ejecuta en MySQL el script `TiendaElectronicosReportes_Revisado_Final/database/tienda_electronicos.sql`.

La conexión JDBC lee variables de entorno:

| Variable | Desarrollo local |
|---|---|
| `APP_ENV` | `development` |
| `DB_URL` | `jdbc:mysql://localhost:3306/tienda_electronicos?serverTimezone=America/Santiago` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | Vacía solo si tu instalación local de MySQL no tiene contraseña |

El archivo `.env.example` documenta los nombres de las variables, pero Java no carga archivos `.env` automáticamente: configura las variables en tu terminal o IDE. En producción define `APP_ENV=production`, credenciales de mínimo privilegio y una URL JDBC con TLS habilitado. No guardes claves en el código ni en Git.

## Ejecutar en VS Code

1. Abrir VS Code.
2. Ir a `File > Open Folder`.
3. Seleccionar la carpeta del proyecto.
4. Esperar que VS Code detecte Maven.
5. Abrir `Main.java`.
6. Presionar `Run`.

También se puede ejecutar por terminal:

```bash
mvn clean compile exec:java
```

## Reportes

- Inventario: reporte sin parámetros.
- Ventas diarias: reporte con parámetro `fechaReporte` en formato `YYYY-MM-DD`.

## Importante

Antes de registrar ventas, debe existir al menos:

- Un proveedor.
- Un producto asociado al proveedor.
- Un cliente.

El sistema valida stock antes de registrar la venta y descuenta el inventario si la venta se registra correctamente.


## Validación automatizada

GitHub Actions ejecuta `mvn clean package` con JDK 17 para comprobar que el proyecto Maven compila y empaqueta correctamente. La compilación no reemplaza una prueba funcional con una instancia MySQL de prueba.

## Limpieza del repositorio

Los archivos generados por Maven en `target/` no se versionan. Los reportes fuente se mantienen en `src/main/resources/reportes/`.
