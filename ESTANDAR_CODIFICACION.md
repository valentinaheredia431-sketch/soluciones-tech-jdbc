# Estándar de Codificación Aplicado — Soluciones Tech (JDBC)

Este proyecto sigue las convenciones oficiales de **Java Code Conventions** y arquitectura en capas (Modelo - DAO - Conexión - Aplicación):

1. Nomenclatura de Paquetes: Todo en minúsculas y singular (`conexion`, `modelo`, `dao`, `app`).
2. Nomenclatura de Clases: Formato `PascalCase` con sustantivos descriptivos (`ConexionBD`, `Sede`, `SedeDAO`, `Main`).
3. Nomenclatura de Métodos y Variables: Formato `camelCase` iniciando con verbo para métodos (`obtenerConexion`, `insertarSede`, `listarSedes`, `actualizarSede`, `eliminarSede`) y sustantivos para atributos (`codigo`, `nombre`, `direccion`).
4. Constantes: Formato `UPPER_SNAKE_CASE` con modificadores `private static final` (`URL_BD`, `USUARIO_BD`, `CLAVE_BD`).
5. Seguridad y Gestión de Recursos:
   - Uso de `PreparedStatement` con parámetros (`?`) para prevenir inyección SQL.
   - Uso de bloques `try-with-resources` para cerrar automáticamente `Connection`, `PreparedStatement` y `ResultSet`.
6. Indentación y Formato: Sangría de 4 espacios por nivel y llaves de apertura en la misma línea de declaración.