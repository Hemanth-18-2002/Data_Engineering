@main def immutableMapExample(): Unit =
  val employees = Map(101 -> "Alice", 102 -> "Bob", 103 -> "Charlie")

  println(s"Employees: $employees")

  val withNew = employees + (104 -> "David")
  println(s"After adding: $withNew")

  val removed = employees - 101
  println(s"After removing key 101: $removed")

  val upper = employees.mapValues(_.toUpperCase)
  println(s"Uppercase names: $upper")

  val filtered = employees.filter(_._2.length > 3)
  println(s"Names with >3 chars: $filtered")

  val merged = employees ++ Map(103 -> "Carl", 105 -> "Eve")
  println(s"Merged Map: $merged")

  println(s"Contains key 102? ${employees.contains(102)}")
  println(s"Value of key 104: ${employees.getOrElse(104, "Unknown")}")
