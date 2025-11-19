@main def listPatternMatch(): Unit =
  val nums = List(1, 2, 3,4,5,6)

  nums match
    case Nil => println("Empty list")
    case x :: Nil => println(s"Single element: $x")
    case x :: y :: Nil => println(s"Two elements: $x and $y")
    case x :: tail => println(s"Head is $x and tail is $tail")
