# Gestión de Empleados

## Descripción

Este es un proyecto de escritorio para la gestión de empleados, departamentos y empresas. La aplicación permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en cada una de estas entidades.

La aplicación está desarrollada en Java utilizando Swing para la interfaz gráfica y sigue el patrón de diseño MVC (Modelo-Vista-Controlador).

## Características

- **Gestión de Empleados**:
  - Crear nuevos empleados.
  - Ver la lista de empleados.
  - Actualizar la información de un empleado.
  - Eliminar un empleado.
  - Buscar un empleado por su DNI.

- **Gestión de Departamentos**:
  - Crear nuevos departamentos.
  - Ver la lista de departamentos.
  - Actualizar la información de un departamento.
  - Eliminar un departamento.
  - Buscar un departamento por su ID.

- **Gestión de Empresas**:
  - Crear nuevas empresas.
  - Ver la lista de empresas.
  - Actualizar la información de una empresa.
  - Eliminar una empresa.
  - Buscar una empresa por su CIF.

## Tecnologías Utilizadas

- **Java**: El lenguaje de programación principal.
- **Swing**: Para la interfaz gráfica de usuario.
- **MySQL**: Como sistema de gestión de bases de datos.
- **JDBC**: Para la conexión con la base de datos.
- **Maven**: Para la gestión de dependencias del proyecto.

## Cómo Ejecutar el Proyecto

1. **Clonar el repositorio**:
   ```bash
   git clone https://github.com/pablo-clueless/GestionEmpleados.git
   ```

2. **Configurar la base de datos**:
   - Asegúrate de tener un servidor de MySQL en funcionamiento.
   - Crea una base de datos llamada `empleadosdb`.
   - Ejecuta el siguiente script SQL para crear las tablas necesarias:
     ```sql
     CREATE TABLE empresa (
         cif VARCHAR(255) PRIMARY KEY,
         nombre VARCHAR(255)
     );

     CREATE TABLE departamento (
         id VARCHAR(255) PRIMARY KEY,
         nombre VARCHAR(255),
         localizacion VARCHAR(255),
         empresa_cif VARCHAR(255),
         FOREIGN KEY (empresa_cif) REFERENCES empresa(cif)
     );

     CREATE TABLE persona (
         dni VARCHAR(255) PRIMARY KEY,
         nombre VARCHAR(255),
         edad INT,
         estado VARCHAR(255)
     );

     CREATE TABLE empleado (
         dni VARCHAR(255) PRIMARY KEY,
         cargo VARCHAR(255),
         sueldo DOUBLE,
         departamento_id VARCHAR(255),
         FOREIGN KEY (dni) REFERENCES persona(dni),
         FOREIGN KEY (departamento_id) REFERENCES departamento(id)
     );
     ```

3. **Configurar la conexión a la base de datos**:
   - Abre el archivo `src/main/java/model/dao/ConexionBD.java`.
   - Modifica los siguientes campos con tus credenciales de MySQL:
     ```java
     private static final String URL = "jdbc:mysql://localhost:3307/empleadosdb";
     private static final String USER = "root";
     private static final String PASSWORD = "root";
     ```

4. **Ejecutar la aplicación**:
   - Abre el proyecto en tu IDE de Java preferido.
   - Ejecuta la clase `MainApp.java`.

## Autor

- **Pablo Carrillo**-
