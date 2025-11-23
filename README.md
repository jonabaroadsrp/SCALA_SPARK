Examen Técnico: Desarrollo en Scala + Apache Spark

Autor: Jon Iñaki Abaroa Schilling
Tecnologías: Scala 2.12 · Apache Spark 3.2 · IntelliJ IDEA · DataFrames · RDDs · UDFs

📌 Descripción General

Este repositorio contiene la implementación completa y modular del examen técnico correspondiente al módulo de Scala + Apache Spark.
El objetivo principal es demostrar competencias aplicadas en procesamiento distribuido, manipulación de datos estructurados y no estructurados, programación funcional y uso de RDDs.

El proyecto sigue estándares industriales de organización y separación de responsabilidades, facilitando su lectura, mantenimiento y escalabilidad.

🧩 Componentes del Proyecto
1. Examen.scala

Archivo central donde se desarrolla la lógica de negocio para cada ejercicio:

Ejercicio 1 — DataFrames:
Transformaciones, filtrado, ordenamiento y uso de funciones SQL-like.

Ejercicio 2 — UDFs:
Creación y aplicación de funciones definidas por el usuario dentro de un DataFrame.

Ejercicio 3 — Joins + Agregaciones:
Unión de fuentes de datos y cálculo de métricas (promedio por estudiante).

Ejercicio 4 — RDDs:
Procesamiento funcional distribuido y conteo de ocurrencias de palabras.

Ejercicio 5 — Procesamiento CSV:
Ingesta de archivo ventas.csv, cálculo de ingresos totales por producto y generación de DataFrame agregado.

2. RunExamen.scala

Archivo principal encargado de:

Inicializar el SparkSession en modo local

Construir las estructuras de prueba requeridas

Ejecutar cada ejercicio de manera independiente

Mostrar los resultados en consola

Este enfoque desacopla por completo la lógica de negocio (Examen.scala) de la ejecución y pruebas (RunExamen.scala).

3. Archivo de datos: ventas.csv

Ubicado en:

C:\Users\jonab\Downloads\ventas.csv


Utilizado como entrada para el Ejercicio 5, simulando un flujo de procesamiento real de datos de ventas.

⚙️ Requisitos Técnicos

Scala: 2.12.15

Apache Spark: 3.2.x

JDK: 17

IDE recomendado: IntelliJ IDEA

SBT: para manejo de dependencias y build

El proyecto utiliza Spark en modo local:

.master("local[*]")

▶️ Ejecución del Proyecto

Clonar el repositorio

Abrirlo en IntelliJ IDEA

Verificar dependencias (sbt reload)

Ejecutar el archivo:

RunExamen.scala


Los resultados de cada ejercicio se desplegarán en la consola de ejecución.

🎯 Objetivo Profesional

Este repositorio refleja:

Dominio de Apache Spark en un entorno de desarrollo real

Buenas prácticas de desarrollo en Scala

Capacidad de estructurar un proyecto modular y escalable

Competencia en procesamiento de datos estructurados y no estructurados

Preparación para roles en Data Engineering, Big Data y Analítica Avanzada

📄 Licencia

Uso académico y profesional. Libre para revisión técnica y evaluación.
