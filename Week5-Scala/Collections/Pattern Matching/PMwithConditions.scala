@main def matchWithGuards(): Unit =
  val age = ''

  val category = age match
    case a if a < 13  => "Child"
    case a if a < 20  => "Teenager"
    case a if a < 60  => "Adult"
    case _            => "Senior"

  println(category)
