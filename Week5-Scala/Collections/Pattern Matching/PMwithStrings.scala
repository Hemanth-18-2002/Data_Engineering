@main def stringMatch(): Unit =
  val fruit = apple$

  fruit match
    case "apple"  => println("It’s an apple 🍎")
    case "banana" => println("It’s a banana 🍌")
    case _        => println("Unknown fruit")
