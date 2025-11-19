import scala.collection.mutable.ListBuffer

@main def mutableListExamples(): Unit = {

  println("=== Example 1: Create Mutable List ===")
  val nums = ListBuffer(1, 2, 3, 4)
  println(s"Original ListBuffer: $nums")
  println()

  println("=== Example 2: Add Elements ===")
  nums += 5                          // Append single element
  0 +=: nums                         // Prepend element
  nums ++= Seq(6, 7)                 // Add multiple elements
  println(s"After additions: $nums")
  println()

  println("=== Example 3: Insert and Update ===")
  nums.insert(2, 99)                 // Insert 99 at index 2
  nums(3) = 100                      // Update element at index 3
  println(s"After insert & update: $nums")
  println()

  println("=== Example 4: Remove Elements ===")
  nums.remove(1)                     // Remove by index
  nums -= 6                          // Remove by value
  println(s"After removals: $nums")
  println()

  println("=== Example 5: Access Operations ===")
  println(s"Head: ${nums.head}")
  println(s"Tail: ${nums.tail}")
  println(s"Is Empty: ${nums.isEmpty}")
  println(s"Length: ${nums.length}")
  println()

  println("=== Example 6: Transformations (map, filter) ===")
  val doubled = nums.map(_ * 2)          // Returns immutable List
  val evens = nums.filter(_ % 2 == 0)    // Returns immutable List
  println(s"Doubled: $doubled")
  println(s"Evens: $evens")
  println()

  println("=== Example 7: Aggregations ===")
  println(s"Sum: ${nums.sum}")
  println(s"Max: ${nums.max}")
  println(s"Min: ${nums.min}")
  println()

  println("=== Example 8: Conversion ===")
  val immList = nums.toList
  println(s"Immutable copy: $immList")
  println()

  println("=== Example 9: Clear All Elements ===")
  nums.clear()
  println(s"After clear(): $nums")
}
