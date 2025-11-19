import scala.collection.mutable.Map

@main def mutableMapExample(): Unit =
  val employees = Map(101 -> "Alice", 102 -> "Bob", 103 -> "Charlie")

  println(s"Initial: $employees")

  // Add
  employees += (104 -> "David")
  employees ++= Map(105 -> "Eve", 106 -> "Frank")
  println(s"After adding: $employees")

  // Update
  employees(102) = "Robert"
  employees(107) = "Grace"
  println(s"After update: $employees")

  // Remove
  employees -= 103
  employees --= List(101, 104)
  println(s"After removal: $employees")

  // Access
  println(s"Employee 105: ${employees.getOrElse(105, "Unknown")}")

   println(s"Employee 108: ${employees.getOrElse(108, "Unknown")}")

  // Filter
  val filtered = employees.filter(_._2.length > 4)
  println(s"Names >4 chars: $filtered")

  // Merge
  val newMap = Map(108 -> "Hannah", 109 -> "Ian")
  employees ++= newMap
  println(s"After merge: $employees")

  // Iterate
  for ((id, name) <- employees)
    println(s"$id -> $name")

  // Clear
  employees.clear()
  println(s"After clear: $employees")
