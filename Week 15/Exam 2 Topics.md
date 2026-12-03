The following Java topics will be covered on the final exam. Practice problems are included for parts 1, 2, 7, and 8. Review Quizzes 1–10 and Exam 1 as well.

## Part 1
* **Primitive data types:**
  * `int`, `long`; `float`, `double`; `boolean`; `String`
* **Printline statements:**
  * `System.out.println` syntax.
* **Arithmetic:**
  * Addition, subtraction, multiplication, division (with floating points).
  * Integer division. Modulus operator.
* **Boolean operators:**
  * Relational operators for equality, inequality, (strictly) greater than, (strictly) less than.
  * Logical operators for AND, OR, NOT.
* **Conditional branching:**
  * `if`, `else if`, `else`

> **Practice problem:** For booleans `p` and `q`, demonstrate that `!(p && q) == !p || !q`. This equality is known as De Morgan's law. *(Hint: Since `p` and `q` are either `true` or `false`, there are only four combinations of `p` and `q`. You can write the solution on paper.)*

---

## Part 2
* **Conditional looping:**
  * `while` loop — uses a boolean condition.
  * `for` loop — initializer, boolean condition, update statement.
* **Accumulating state in a loop:**
  * Summing up integers.
  * Counting characters in a word.
  * Generating a sequence of integers, like the hailstone numbers.

> **Practice problem:** Find the prime factors of a large integer. *(Hint: The largest possible factor of an integer `n` is `Math.sqrt(n)`. No need to search beyond that point.)*

---

## Part 3
* **Method signatures:**
  * Visibility, return type, parameter list.
  * Parameters are separated by commas; each defines a variable with a type and a name.
  * `return` keyword.
* **Method calls:**
  * Method calls with literal arguments.
  * Method calls with primitive arguments.
  * Method calls with object arguments.
* **Variable scope:**
  * Local variables are defined in a block, like an `if` or a `for` statement.
  * Local variables can also be defined in a method.
  * Local variables are inaccessible outside of the scope (in curly braces `{}`) they're in.

---

## Part 4
* **Array usage:**
  * Initializing an array with a size `[]`, or with an array literal `{}`.
  * Indexing into an array.
  * Getting the array's size.
  * Handling an `ArrayIndexOutOfBoundsException` within a `try-catch` block.
* **Passing arrays to methods:**
  * Finding a target value in an array.
  * Identify cases of array mutation, where the state of an array changes in the caller.
  * Why are the values of primitive parameters not mutable?

---

## Part 5
* **`ArrayList<Type>` usage:**
  * Instantiating objects with the `new` keyword.
  * Adding entries to an array.
* **String methods:**
  * `length()`, the length of the string in characters.
  * `charAt(int)`, the character at an index of the string.
  * `indexOf(char)`, the first index at which a given character appears.

---

## Part 6
* **Custom classes:**
  * Define class fields.
  * Instantiate an object of the class using the `new` keyword.
  * Write a constructor method with appropriate parameters.
* **Reference variables:**
  * Object variables are references, like names.
  * Each instance of an object has its own state.
  * Two variables can each point to the same object instance.
  * Object instances are "garbage collected" by Java when there is no reference to them.

---

## Part 7
* **Custom instance methods:*** **Custom instance methods:**
  * Write a getter and a setter.
  * Change the fields of your class from `public` visibility, so they can't be tampered with.
  * Write a `toString()` method, overriding the `Object` class method.
* **Data validation:**
  * In the entry point class, write an `isValid()` method to check if the age of a `Pet` is negative.
  * Rewrite the `isValid()` method as an instance method of `Pet`.
  * Modify the constructor of `Pet` to prevent negative age from being assigned.

> **Practice problem:** Add an instance method to `Pet`, `public boolean isValid()`, that returns `true` only if `age >= 0`. Update the `Pet` constructor so that if a negative age is passed, `age` either defaults to `0` or throws an `IllegalArgumentException`. What other forms of validation would you need to perform?

---

## Part 8
* **Define an `enum` type:**
  * What species of `Pet` does your veterinarian accept? Write down three to five kinds.
* **Multiple object instances can share one reference variable:**
  * Pass the same `PApplet` to multiple `Brush` instances occupying the same canvas.

> **Practice problem:** Add a `Species` field and a `Shelter` reference to your `Pet` class. If each shelter can hold five pets, and there are three shelters, how many pets can your world accommodate in shelters?