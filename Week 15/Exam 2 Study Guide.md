1. Identify the components of each method signature.

If you see a return type instead of a visibility keyword {public, protected, private}, then the method's visibility is 'default'. It is visible from its own class, and from other classes in the same package.

[visibility?] [return type] [function name] ( [first argument type] [first argument name], ...) 

    public int countVowels(String text)

    public boolean isLeapYear(int year)

    public double totalWithTax(double subtotal, double taxRate)

    String[] splitSentence(String sentence, char delimiter)

    public static void resetCounter()

    int findMax(int[] numbers)

    boolean hasPermission(String userId, boolean isAdmin)

    public int[] getEvenNumbers(int[] values)

    void sendNotification(String recipient, String message)

2. To complete Worksheet 2, you will define `int compareTo(Pet that)` as an instance method of Pet, which compares two `Pet` objects. For example, we can write:
```
    Pet mochi = new Pet("cat", 2.5);
    Pet trouble = new Pet("cat", 1.5);

    mochi.compareTo(trouble); 
```
Write out the steps of the comparison procedure explicitly. First, we check the species:

 ```   mochi.species.compareTo(            );```

But mochi.species is "cat", and so is trouble.species. So this comparison returns 0, and we move on to their ages.
```
    if (                ) {
        return -1;
    } else if (            ) {
        return 0;
    } else {
        return 1;
    }
```
Now we see that mochi.age is greater than trouble.age, so the comparison returns 1.

Finally, we want to write `compareTo` as an instance method of `mochi`. So wherever we refer to `mochi`, we can write `this` instead. What should we write instead of `trouble`?
```
class Pet implements Comparable<Pet> {
    // (after Pet fields and other methods)

    public int compareTo(Pet        ) {
        int bySpecies = this.species.compareTo(         );
        if (bySpecies == 0) {
            
            if (                    ) {
                return -1;
            } else if (                 ) {
                return 0;
            } else {
                return 1;
            }
        }
        else {
            return bySpecies;
        }
    }
}
```
3. Write a method to generate all unique three-letter sequences of nucleotides {A, T, C, G}, without repetition. 

Your genetic information is encoded in twenty-three chromosomes by extremely long strings of information consisting of four possible nucleotides, named {A, T, C, G}. In the process of protein synthesis, nucleotides are interpreted in sequences of three, known as codons. Each of these sixty-four codons represents either an amino acid or a stop signal.

3a. Write all four bases as a String array using either curly braces `{}` or `new String[]{}` syntax. 

String[] bases = 

3b. Write code to generate a codon, given three indexes. Each index is in the range 0 - 3. Use the array of bases to look up the corresponding nucleotide.

String makeCodon(int first, int second, int third) {
	
}

3c. Generate each codon using a triply nested loop. Pass the three indices to makeCodon, and append your result to the ArrayList of codons:
```
ArrayList<String> codons = new ArrayList<>();
for (				) {
	for (				) {
		for (				) {
			

		}
	}
}
```
3d. TAG, TAA, and TGA are the three stop codons, corresponding to the end of a protein expressed as a sequence of amino acids. Write a method which returns true if given a stop codon, and false otherwise.
```
boolean isStopCodon(String codon) {





}
```

---

4. For booleans `p` and `q`, demonstrate that `!(p && q) == !p || !q`. This equality is known as De Morgan's law. *(Hint: Since `p` and `q` are either `true` or `false`, there are only four combinations of `p` and `q`. You can write the solution on paper.)*


5. Find the prime factors of a large integer. Write a for loop that tests the divisibility of your integer by each number. As you go, divide out each factor in turn; this will guarantee the factors are prime. *(Hint: The largest possible factor of an integer `n` is `Math.sqrt(n)`.)*


6. Add an instance method to `Pet`, `public boolean isValid()`, that returns `true` only if `age >= 0`. Modify the `Pet` constructor so that if a negative age is passed, `age` either defaults to `0` or throws an `IllegalArgumentException`.


7. Add a `Species species` field and a `Shelter shelter` field to your `Pet` class. The `Species` enumeration should hold at least {CAT, DOG, BIRD}, and the `Shelter` should check an `ArrayList<Species> acceptedSpecies` to only accept pets of certain species.

Write a method of `Pet` that tries to assign a `Shelter`, which updates the `shelter` field only if this `Pet` is accepted at that shelter.