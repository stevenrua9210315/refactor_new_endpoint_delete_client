# Resumen Técnico del Proyecto

## 1. Qué se implementó
* **Refactorización del API de registro:** se corrigió la operación de creación de clientes que presentaba fallos al insertar registros en la base de datos.
* **Configuración de conexión a SQL Server:** se ajustaron y estabilizaron los parámetros de conexión de la base de datos en el proyecto.
* **Corrección de dependencia de Lombok:** se resolvió el problema de configuración/dependencia de Lombok para el procesamiento de anotaciones y generación de código en compilación.
* **Implementación del API de eliminado:** se incorporó el endpoint y la lógica de eliminación de clientes por identificador (`id`).
* **Documentación con SpringDoc OpenAPI:** se configuró la documentación automática de los endpoints y ejemplos de respuesta.

---

## 2. Cómo se implementó
* **Capa de acceso a datos (`JdbcTemplate`):**
    * En el registro se especificaron explícitamente las columnas de datos (`first_name`, `last_name`, `surname`, `phon`) en la sentencia `INSERT`, dejando que la columna `id` (`IDENTITY`) sea generada automáticamente por SQL Server.
    * En el eliminado se implementó el borrado por `id` mediante `jdbcTemplate.update("DELETE FROM client WHERE id = ?", id)`, evaluando la cantidad de filas afectadas para confirmar si el registro existía.
* **Capa de servicio y controlador:**
    * Se conectó el controlador HTTP con el servicio para recibir el parámetro de ruta (`id`), ejecutar la operación de eliminado y devolver respuestas coherentes según el resultado.
* **Configuración y dependencias:**
    * Se corrigió la configuración de conexión JDBC hacia SQL Server y se alineó la dependencia de Lombok en `pom.xml` junto con la configuración de SpringDoc para Swagger UI.

---

## 3. Dificultades al detectar el problema en el Repository
* **Desajuste entre valores enviados y columnas de la tabla:** al ejecutar un `INSERT` sin listar columnas, SQL Server rechazaba la operación porque la tabla incluye la columna `id` autogenerada (`IDENTITY`) y no coincidía con la cantidad de valores pasados.
* **Diagnóstico entre configuración y consulta SQL:** al haber problemas previos en la configuración de conexión y dependencias (como Lombok), fue necesario aislar si el fallo provenía del entorno/conexión o directamente de la sentencia SQL y el mapeo de campos en el repositorio.
* **Validación de filas afectadas al eliminar:** en operaciones `DELETE` con `JdbcTemplate`, el método devuelve el número de filas modificadas, por lo que hubo que contemplar el caso en que no existe un registro con el `id` consultado (`0` filas afectadas).

---

## 4. Mejoras recomendadas
* **Personalización de excepciones:** crear excepciones de negocio más específicas (por ejemplo, `ClienteNoEncontradoException` o `ErrorPersistenciaException`) y mapearlas de forma granular en el manejador global de excepciones para entregar mensajes claros y códigos HTTP exactos.
* **Reajustes en la lógica del código:** extraer validaciones repetidas (como comprobar datos obligatorios o formatos de `id` y teléfono) hacia métodos o capas de validación dedicadas, y mantener el controlador enfocado únicamente en la petición y respuesta HTTP.
* **Validaciones de entrada (`Bean Validation`):** agregar anotaciones como `@NotBlank`, `@Size` o `@Positive` en los DTOs de entrada para rechazar datos inválidos antes de llegar a la base de datos.
* **Pruebas unitarias y de integración:** incorporar pruebas automatizadas para servicio, repositorio y controladores (cubriendo casos exitosos, `id` inexistente y fallos de base de datos).
* **Uso de variables de entorno para credenciales:** mover contraseñas, cadenas de conexión y puertos a variables de entorno para evitar exponer datos sensibles en el repositorio.
* **Logs estructurados y trazabilidad:** mejorar los mensajes de log en puntos clave (inicio/fin de operación, `id` procesado y causas de error) para facilitar el diagnóstico en desarrollo y pruebas.