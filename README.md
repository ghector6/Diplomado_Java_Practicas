# Diplomado_Java_Practicas

Prácticas y ejercicios de código del **Diplomado de Desarrollo de Aplicaciones Empresariales con Java y Spring (UNAM)**.

Los apuntes teóricos de cada clase están en el repositorio [Diplomado_Java](https://github.com/ghector6/Diplomado_Java). Este repositorio contiene solo código.

## Contenido

| Carpeta | Descripción |
|---|---|
| [`modulo-1/Parte1`](modulo-1/Parte1) | Fundamentos: variables, operadores, entrada de datos, ciclos, métodos, sobrecarga, recursividad, arreglos, clases, constructores y encapsulamiento. |
| [`modulo-1/Parte2`](modulo-1/Parte2) | POO: herencia, polimorfismo, clases abstractas, interfaces, `final`, excepciones, enumeraciones, paquetes, genéricos, lambdas y `ArrayList`. |
| [`modulo-1/PracticaModulo1`](modulo-1/PracticaModulo1) | Ejercicios del plan de repaso de 2 semanas del Módulo 1, organizados por día. Desde el día 8 incluye pruebas con JUnit 5 (carpeta `test/`). |

## Módulos del diplomado

| Módulo | Tema | Estado |
|:---:|---|:---:|
| 1 | Programación Orientada a Objetos | Terminado |
| 2 | Manejo de Bases de Datos con Java | Inicia el 8 de enero de 2027 |
| 3 | Persistencia con Hibernate | Pendiente |
| 4 | Aplicaciones Empresariales con Jakarta EE | Pendiente |
| 5 | Introducción a Spring Framework | Pendiente |
| 6 | Persistencia con Spring Data | Pendiente |
| 7 | Aplicaciones Web con Spring Web MVC | Pendiente |
| 8 | API RESTful con Spring Boot | Pendiente |
| 9 | Spring Security | Pendiente |

## Cómo abrir un proyecto

Cada carpeta de práctica es un proyecto independiente de IntelliJ IDEA (JDK 17; el Módulo 1 no usa Maven ni Gradle).

1. En IntelliJ IDEA: *File → Open*.
2. Selecciona la carpeta del proyecto (por ejemplo, `modulo-1/Parte2`), **no** la raíz del repositorio.
3. Ejecuta cualquier clase con `main()` desde el triángulo verde junto a su nombre.
4. En `PracticaModulo1`, ejecuta las pruebas con clic derecho sobre `test/` → *Run 'All Tests'*. JUnit 5.14.5 está configurado como biblioteca del proyecto, e IntelliJ lo descarga desde Maven Central al abrirlo.

## Flujo de trabajo

- Se trabaja directamente en la rama `main`.
- En los ejercicios de repaso, primero se registra el intento y después la corrección, en commits separados:
  - `Día 3: intento herencia`
  - `Día 3: corrige constructor de Gerente`
