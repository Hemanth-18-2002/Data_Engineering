@main def immutableCollectionsDemo(): Unit = {
  // Immutable List
  val nums = List(1, 2, 3)
  println("List: " + nums)

  // Immutable Set
  val set1 = Set(10, 20, 30)
  println("Set: " + set1)

  // Immutable Map
  val marks = Map("Alice" -> 90, "Bob" -> 85)
  println("Map: " + marks)

  // Immutable Vector
  val vec = Vector("A", "B", "C")
  println("Vector: " + vec)

  // Immutable Range
  val range = 1 to 5
  println("Range: " + range.mkString(", "))

  // Immutable Tuple
  val person = ("John", 30, "Developer")
  println(s"Tuple: Name=${person._1}, Age=${person._2}, Job=${person._3}")
}
