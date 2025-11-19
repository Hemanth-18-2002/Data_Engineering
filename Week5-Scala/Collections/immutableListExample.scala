import scala.collection.immutable.List

@main def immutableListExample(): Unit =
  val names = List("Alice", "Bob", "Charlie")
  println(s"Original List: $names")

  // Add elements (creates new list)
  val newNames = names :+ "David"
  println(s"After adding: $newNames")

  // Prepend element
  val updatedNames = "Zara" +: names
  println(s"Prepend Zara: $updatedNames")

  // Concatenate
  val moreNames = names ++ List("Eve", "Frank")
  println(s"Concatenated: $moreNames")

  // Access by index
  println(s"Second element: ${names(1)}")

  // Map transformation
  val upper = names.map(_.toUpperCase)
  println(s"Uppercase: $upper")
