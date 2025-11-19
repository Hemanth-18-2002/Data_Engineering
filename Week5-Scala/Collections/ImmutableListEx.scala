import scala.collection.immutable.List


@main def listOperationsDemo(): Unit =

  val nums = List(11, 20, 33, 43, 50)

  println(s"Head: ${nums.head}")
  println(s"Tail: ${nums.tail}")
  println(s"Last: ${nums.last}")
  println(s"Length: ${nums.length}")

  //val added = 5 :: nums :+ 60

  val added = 5 +: nums :+ 60

  println(s"After adding: $added")

  val even = nums.filter(_ % 20 == 0)
  println(s"Filtered: $even")

  val doubled = nums.map(_ * 2)
  println(s"Doubled: $doubled")

  val sum = nums.reduce(_ + _)
  println(s"Sum: $sum")

  val sortedDesc = nums.sortWith(_ > _)
  println(s"Sorted Desc: $sortedDesc")

  val zipped = nums.zip(List("A", "B", "C", "D", "E"))
  println(s"Zipped: $zipped")
