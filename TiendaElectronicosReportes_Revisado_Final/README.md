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

## Base de datos

Ejecutar en MySQL el archivo:

```text
database/tienda_electronicos.sql
```

La conexión se configura en:

```text
src/main/java/conexion/ConexionBD.java
```

Configuración por defecto:

```text
Base de datos: tienda_electronicos
Usuario: root
Clave: vacía
```

Si tu MySQL tiene contraseña, modifica esta línea:

```java
private static final String CLAVE = "tu_clave";
```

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
