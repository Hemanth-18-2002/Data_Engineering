@main def immutableSetExample(): Unit =
  val setA = Set(1, 2, 3, 4)
  val setB = Set(3, 4, 5, 6)

  println(s"Set A: $setA")
  println(s"Set B: $setB")

  println(s"Union: ${setA union setB}")
  println(s"Intersection: ${setA intersect setB}")
  println(s"Difference (A - B): ${setA diff setB}")
  println(s"Subset check (A ⊆ B): ${setA.subsetOf(setB)}")

  val even = setA.filter(_ % 2 == 0)
  println(s"Even numbers in A: $even")

  val squared = setA.map(x => x * x)
  println(s"Squares of A: $squared")
