import org.apache.spark.sql.SparkSession
import examen_estructura.Examen

object RunExamen {
  def main(args: Array[String]): Unit = {

    implicit val spark: SparkSession = SparkSession.builder()
      .appName("Pruebas Examen Scala + Spark")
      .master("local[*]")
      .getOrCreate()

    import spark.implicits._

    // =====================================
    //   PRUEBA EJERCICIO 1
    // =====================================
    val estudiantesDF = Seq(
      ("Ana",     21, 9.5),
      ("Luis",    22, 7.8),
      ("Carla",   20, 8.3),
      ("Pedro",   23, 9.0),
      ("Marta",   19, 6.5),
      ("Jorge",   24, 8.8),
      ("Elena",   22, 7.2),
      ("Sofía",   20, 9.1),
      ("Andrés",  23, 8.0),
      ("Paula",   21, 7.9)
    ).toDF("nombre", "edad", "calificacion")

    println("=== EJERCICIO 1 ===")
    Examen.ejercicio1(estudiantesDF).show()

    // =====================================
    //   PRUEBA EJERCICIO 2
    // =====================================
    val numerosDF = Seq(1, 2, 3, 4, 5, 6).toDF("numero")

    println("=== EJERCICIO 2 ===")
    Examen.ejercicio2(numerosDF).show()

    // =====================================
    //   PRUEBA EJERCICIO 3
    // =====================================

    val estudiantesJoinDF = Seq(
      (1, "Ana"),
      (2, "Luis"),
      (3, "Carla"),
      (4, "Pedro"),
      (5, "Marta")
    ).toDF("id", "nombre")

    val calificacionesDF = Seq(
      (1, "Matemáticas", 9.0),
      (1, "Historia", 8.5),
      (2, "Matemáticas", 7.0),
      (2, "Historia", 7.8),
      (3, "Historia", 8.0),
      (4, "Matemáticas", 9.5),
      (4, "Historia", 8.8),
      (5, "Matemáticas", 6.0)
    ).toDF("id_estudiante", "asignatura", "calificacion")

    println("=== EJERCICIO 3 (JOIN + PROMEDIO) ===")
    Examen.ejercicio3(estudiantesJoinDF, calificacionesDF).show()

    // =====================================
    //   PRUEBA EJERCICIO 4
    // =====================================
    val listaPalabras = List(
      "Scala", "Spark", "scala", "RDD", "spark", "Spark", "DataFrame", "scala"
    )

    println("=== EJERCICIO 4 (RDD conteo de palabras) ===")
    Examen.ejercicio4(listaPalabras).toDF("palabra", "conteo").show()

    // =====================================
    //   PRUEBA EJERCICIO 5
    // =====================================

    val rutaCSV = "C:\\Users\\jonab\\Downloads\\ventas.csv"

    val ventasDF = spark.read
      .option("header", "true")
      .option("inferSchema", "true")
      .csv(rutaCSV)

    println("=== EJERCICIO 5 (ventas original) ===")
    ventasDF.show()

    println("=== EJERCICIO 5 (ingreso total por producto) ===")
    Examen.ejercicio5(ventasDF).show()

    spark.stop()
  }
}