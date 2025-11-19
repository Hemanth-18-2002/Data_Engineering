@main def tupleMatch(): Unit =
  val pair = (10, 20)

  pair match
    case (x, y) if x == y => println("Both are equal")
    //case (x, y) => println(s"x = $x, y = $y")
