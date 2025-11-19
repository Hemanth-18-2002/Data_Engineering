case class Person(name: String, age: Int)

@main def caseClassMatch(): Unit =
  val p = Person()

  p match
    case Person("Alice", 25) => println("Matched exact Alice!")
    case Person(name, age) if age < 18 => println(s"$name is a minor")
    case Person(name, age) => println(s"Person: $name, Age: $age")
