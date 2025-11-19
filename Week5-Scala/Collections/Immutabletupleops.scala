@main def tupleOperations(): Unit ={


import scala.math.Ordering.Implicits._   // ✅ allows <, >, <=, >=

  val student = ("Kumar", 102, "Scala", 92.5)

  println("Tuple: " + student)
  println("Name: " + student._1)
  println("Roll No: " + student._2)
  println("Subject: " + student._3)
  println("Marks: " + student._4)

  println("\nIterating tuple:")
  student.productIterator.foreach(println)

  val pair = ("India", "Delhi")
  println("\nSwapped Tuple2: " + pair.swap)

  val (name, roll, subject, marks) = student
  println(s"\nName: $name, Roll: $roll, Subject: $subject, Marks: $marks")

  val t1 = (1, 2)
  val t2 = (3, 4)
  val combined = (t1, t2)
  println("\nCombined Tuple: " + combined)

  val ((a1, a2), (b1, b2)) = combined
  println(s"Flattened: $a1, $a2, $b1, $b2")


  // Comparing tuples
  val t3 = (1, "apple")
  val t4 = (2, "banana")

  println(t3 == t4)   // Equality check
  println(t3 != t4)   // Inequality check
  println(t3 < t4)    // Lexicographic comparison
  println(t3 > t4)

  // Convert Array/List to Tuple
  val arr = Array(1, 2)
  val tuple = (arr(0), arr(1))
  println(tuple)  // (1,2)

  // From Map entries
  val m = Map("A" -> 1, "B" -> 2)
  for (pair <- m) println(pair)  // Each entry is a Tuple2

  // Combining two lists into tuples (zip)
  val names = List("Alice", "Bob", "Charlie")
  val marks1 = List(85, 90, 95)

  val combined1 = names.zip(marks1)
  println(combined1)

}




