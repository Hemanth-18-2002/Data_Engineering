// File: MutableCollectionsDemo.scala
import scala.collection.mutable._

@main def mutableCollectionsDemo(): Unit = {

  println("===== Mutable Collections in Scala =====\n")

  // 1️⃣ Mutable ListBuffer
  val fruits = ListBuffer("Apple", "Banana", "Cherry")
  println("Original ListBuffer: " + fruits)
  fruits += "Mango"
  fruits -= "Banana"
  fruits.update(0, "Grapes")
  println("After modifications: " + fruits + "\n")

  // 2️⃣ Mutable Set
  val numbers = Set(10, 20, 30)
  println("Original Set: " + numbers)
  numbers += 40
  numbers -= 10
  numbers.add(50)
  println("After modifications: " + numbers + "\n")

  // 3️⃣ Mutable Map
  val studentMarks = Map("Alice" -> 85, "Bob" -> 90)
  println("Original Map: " + studentMarks)
  studentMarks("Charlie") = 95
  studentMarks("Alice") = 88 // update value
  studentMarks -= "Bob"
  println("After modifications: " + studentMarks + "\n")

  // 4️⃣ Mutable ArrayBuffer
  val arr = ArrayBuffer(1, 2, 3, 4)
  println("Original ArrayBuffer: " + arr)
  arr += 5
  arr -= 2
  arr(0) = 10
  println("After modifications: " + arr + "\n")

  // 5️⃣ Mutable Queue (FIFO)
  val q = Queue(100, 200, 300)
  println("Original Queue: " + q)
  q.enqueue(400)
  println("After enqueue: " + q)
  println("Dequeued element: " + q.dequeue())
  println("After dequeue: " + q + "\n")

  // 6️⃣ Mutable Stack (LIFO)
  val s = Stack(1, 2, 3)
  println("Original Stack: " + s)
  s.push(4)
  println("After push: " + s)
  println("Popped element: " + s.pop())
  println("After pop: " + s + "\n")

  println("===== End of Mutable Collections Demo =====")
}
