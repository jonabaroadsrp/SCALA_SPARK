package examen_estructura

import org.apache.spark.rdd.RDD
import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions._

object Examen {

  /** ============================================================
   * EJERCICIO 1
   * ============================================================ */
  def ejercicio1(estudiantes: DataFrame)(implicit spark: SparkSession): DataFrame = {
    estudiantes.printSchema()

    estudiantes
      .filter(col("calificacion") > 8.0)
      .select("nombre", "calificacion")
      .orderBy(col("calificacion").desc)
  }

  /** ============================================================
   * EJERCICIO 2
   * ============================================================ */
  def ejercicio2(numeros: DataFrame)(implicit spark: SparkSession): DataFrame = {
    val parImpar: Int => String = n => if (n % 2 == 0) "par" else "impar"
    val parImparUDF = udf(parImpar)
    numeros.withColumn("par_impar", parImparUDF(col("numero")))
  }

  /** ============================================================
   * EJERCICIO 3
   * ============================================================ */
  def ejercicio3(
                  estudiantes: DataFrame,
                  calificaciones: DataFrame
                ): DataFrame = {

    val joined = estudiantes.join(
      calificaciones,
      estudiantes("id") === calificaciones("id_estudiante"),
      "inner"
    )

    joined
      .groupBy(estudiantes("id"), estudiantes("nombre"))
      .agg(avg("calificacion").alias("promedio_calificacion"))
      .orderBy(col("promedio_calificacion").desc)
  }

  /** ============================================================
   * EJERCICIO 4
   * ============================================================ */
  def ejercicio4(palabras: List[String])(implicit spark: SparkSession): RDD[(String, Int)] = {
    val sc = spark.sparkContext

    sc.parallelize(palabras)
      .map(_.toLowerCase)
      .map(p => (p, 1))
      .reduceByKey(_ + _)
  }

  /** ============================================================
   * EJERCICIO 5
   * ============================================================ */
  def ejercicio5(ventas: DataFrame)(implicit spark: SparkSession): DataFrame = {

    ventas.printSchema()

    val conIngresos = ventas.withColumn(
      "ingreso_total",
      col("cantidad") * col("precio_unitario")
    )

    conIngresos
      .groupBy("id_producto")
      .agg(sum("ingreso_total").alias("ingreso_total"))
      .orderBy("id_producto")
  }

}
