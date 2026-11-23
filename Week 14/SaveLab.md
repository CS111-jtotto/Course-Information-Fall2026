CS 111-02 Lab assignment for Mon, Nov 23

In lab today, you will define a CSV save format for your Project 3 submission. Please reference Project3.md's description of the feature:

Serialize the canvas to a CSV file. You do not need to provide a save dialog; a single savefile location is enough.

At a minimum, save the position and any fixed features (like the size) of each Brush instance. Make sure each Brush saves its type, too. Otherwise you won't be able to load the correct Brush subclass.

Submit your Maven project with the CSV save functionality implemented. You do not need to implement loading at this time



Optionally, you may follow the AI-produced implementation plan attached below, adapting it to your project's needs. Here is the prompt I used, before handing the results from Gemini off to Claude:
```
 java break down steps to write CSV of all instance objects in ArrayList<Brush> brushes. define instance method String serialize() on Brush subclasses, not Brush itself. no code.


Don't use a BufferedWriter, or CSV escapes; keep it simple. 
```

## Steps

### 1. Define `serialize()` on each concrete subclass

- Signature: `public String serialize()`.
- Join the fields with commas in a fixed order:
  ```java
  return name + "," + size + "," + bristleCount;
  ```
- Do not append a newline here. The writer step owns line endings, which keeps format logic in one place.
- If columns differ per subclass, rows will have different column counts. Decide up front whether that is acceptable. A common compromise is a leading type tag (`"Round,..."`, `"Flat,..."`) so each row can be identified when read back.

### 2. Choose `FileWriter`

- It writes characters using the platform default encoding. On Java 11+, use `new FileWriter(path, StandardCharsets.UTF_8)` to avoid encoding surprises.
- Unbuffered writing is correct but slower on thousands of rows, since each `write` call goes more directly to the OS. Fine for a modest list.

### 3. Open the file with try-with-resources

```java
try (FileWriter writer = new FileWriter("brushes.csv", StandardCharsets.UTF_8)) {
    // steps 4-7 go here
} catch (IOException e) {
    // report or rethrow
}
```

- `FileWriter` overwrites an existing file by default. To append, use the constructor variant that takes a boolean `append` argument set to `true`.
- Catch `IOException` here, or declare `throws IOException` on the method and let the caller decide. Prefer declaring it if the caller can show a message to the user.

### 4. Write an optional header

- Only meaningful if all subclasses share the same columns. With differing columns, skip the header or use the type-tag approach from step 1.
  ```java
  writer.write("name,size,bristleCount\n");
  ```
- Use `System.lineSeparator()` instead of `"\n"` for platform-native line endings. Pick one and use it consistently across all writes.

### 5. Iterate the list

```java
for (Brush brush : brushes) {
    // step 6
}
```

- A null element throws a `NullPointerException` at the `instanceof` or call stage. If the list can contain nulls, skip them explicitly.

### 6. Dispatch to the subclass method

```java
String row;
if (brush instanceof RoundBrush rb) {
    row = rb.serialize();
} else if (brush instanceof FlatBrush fb) {
    row = fb.serialize();
} else {
    throw new IllegalStateException("Unknown brush type: " + brush.getClass());
}
```

- Pattern-matching `instanceof` requires Java 16+. On older versions, use an explicit cast after the check.
- The throwing `else` branch guards against the silent-drop problem. Do not omit it.

### 7. Write each row

```java
writer.write(row + "\n");
```

- Write the newline after every row, including the last, so the file ends with a line terminator, which most CSV tools expect.

### 8. Close and flush

- Try-with-resources calls `close()`, which flushes. No explicit `flush()` is needed.
- If an exception occurs mid-loop, the file contains the rows written so far. If partial output is unacceptable, write to a temporary file and rename it on success.
