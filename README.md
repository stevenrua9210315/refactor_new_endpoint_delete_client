Client Management API

API REST desarrollada con Spring Boot 3, Java 17 y SQL Server 2022 para la gestión de clientes mediante JdbcTemplate, con manejo global de errores y documentación automática con SpringDoc OpenAPI (Swagger UI).
Requisitos

Java JDK 17 y Maven 3.8+

Docker (para SQL Server 2022)

1. Base de datos (SQL Server en Docker)

Levantar el contenedor:

docker run -e "ACCEPT_EULA=Y" -e "MSSQL_SA_PASSWORD=TuPasswordSegura123!" \
-p 1433:1433 --name sqlserver-express -d mcr.microsoft.com/mssql/server:2022-latest


(Si ya existe, solo ejecuta docker start sqlserver-express).

Crear la base de datos y la tabla (en DBeaver o sqlcmd):

CREATE DATABASE Examen;
GO
USE Examen;
GO
CREATE TABLE dbo.client (
id INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
first_name VARCHAR(60) NULL,
last_name VARCHAR(60) NULL,
surname VARCHAR(60) NULL,
phon VARCHAR(60) NULL
);
GO


2. Configuración

Verifica src/main/resources/application.properties:

server.port=4200

spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=Examen;encrypt=true;trustServerCertificate=true
spring.datasource.username=sa
spring.datasource.password=${DB_PASSWORD:TuPasswordSegura123!}
spring.datasource.driver-class-name=com.microsoft.sqlserver.jdbc.SQLServerDriver

springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.swagger-ui.operationsSorter=method
springdoc.swagger-ui.tagsSorter=alpha


3. Ejecución local

Desde la raíz del proyecto (asegurando Java 17):

export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
mvn clean spring-boot:run


4. Documentación y pruebas

Con la aplicación corriendo en el puerto 4200:

Swagger UI: http://localhost:4200/swagger-ui.html

OpenAPI JSON: http://localhost:4200/v3/api-docs