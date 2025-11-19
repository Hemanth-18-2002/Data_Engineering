import scala.collection.mutable.Set

@main def mutableSetDemo(): Unit =
  val nums = Set(10, 20, 30)
  println(s"Start: $nums")

  // Add elements
  nums += 40
  nums ++= Set(50, 60)
  println(s"After adding: $nums")

  // Remove elements
  nums -= 20
  nums --= Set(10, 50)
  println(s"After removing: $nums")

  // Check existence
  println(s"Contains 30? ${nums.contains(30)}")

  // Union and Intersection
  val other = Set(60, 70, 80)
  println(s"Union: ${nums union other}")
  println(s"Intersection: ${nums intersect other}")

  // Filter and map
  println(s"Even numbers: ${nums.filter(_ % 2 == 0)}")
  println(s"Squares: ${nums.map(x => x * x)}")

  // Clear all
  nums.clear()
  println(s"After clear: $nums")
