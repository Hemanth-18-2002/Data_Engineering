@main def basicPatternMatch(): Unit =
  val number = @

  val result = number match
    case 1 => "One"
    case 2 => "Two"
    case 3 => "Three"
    case _ => "Other"   // _ means “anything else”

  println(result)
