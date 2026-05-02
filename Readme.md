# CRUD Funcionarios en Java

Aplicacion de escritorio que permite gestionar la información de funcionarios mediante operaciones CRUD (Crear, Leer, Actualizar y Eliminar).

##  Objetivo
Implementar técnicas de programación orientada a objetos utilizando el patrón Dao y excepciones en Java que permita administrar los funcionarios de la empresa

## Tecnologías implementadas
- Java (JDK 17)
- Java Swing
- MySQL
- JDBC

## Funcionalidades
- Crear funcionarios
- Listar funcionarios
- Editar funcionarios
- Eliminar funcionarios

## Arquitectura
El proyecto utiliza el patrón DAO (Data Access Object) para separar la lógica de acceso a datos de la lógica de la aplicación.

## Base de datos
El sistema utiliza una base de datos relacional con las siguientes tablas:

- cargo
- departamento
- funcionario

Incluye script SQL para la creación de la base de datos y datos iniciales.

## Ejecución
1. Crear la base de datos en MySQL con el script proporcionado
2. Configurar la conexión en la clase `Conexion`
3. Ejecutar la clase `Main`

## Autor
Santiago Cantor Torres