import scala.collection.immutable.Set

@main def immutableSetExample(): Unit =
  val fruits = Set("apple", "banana", "orange")
  println(fruits)

  val s = Set(1, 2, 2, 3)
  println(s)  // Set(1, 2, 3)

  // Add new elements
  val newFruits = fruits + "mango"
  println(newFruits)   // Set(apple, banana, orange, mango)
  println(fruits)      // Set(apple, banana, orange)

  // Add multiple elements
  val moreFruits = fruits ++ Set("kiwi", "grape")
  println(moreFruits)  // Set(apple, banana, orange, kiwi, grape)

  // Remove Elements
  val lessFruits = fruits - "banana"
  println(lessFruits)  // Set(apple, orange)

  // Remove multiple
  val fewFruits = fruits -- Set("apple", "orange")
  println(fewFruits)   // Set(banana)

  // Check Membership
  println(fruits.contains("apple"))   // true
  println(fruits("mango"))            // false

  // Iterate through Set
  for (f <- fruits) println(f)
