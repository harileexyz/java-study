# Teaching Guide: Exceptions in IntelliJ IDEA

Run this session inside IntelliJ IDEA with your B.Tech cohort to demystify Java exception handling. Begin with a comprehensive primer covering Java's exception vocabulary, then transition into a realistic e-commerce workflow that applies every concept. IntelliJ will constantly reinforce learning by flagging mistakes, suggesting fixes, and enabling step-through debugging.

---

## Part 2: Mastering Exception Handling in IntelliJ

**Objective:** Explain the complete Java exception toolbox—checked vs. unchecked, `try/catch`, nested `try` blocks, multi-catch, `finally`, try-with-resources, propagation with `throws`, the relationship between `throw`, `throws`, and `Throwable`, and the difference between `final`, `finally`, and `finalize`. Apply these ideas to business-style code that students can run and explore.

### Quick Primer: Core Patterns (`ExceptionBasics.java`)
Start with `src/com/ecommerce/system/ExceptionBasics.java`. Run it (`Run 'ExceptionBasics.main()'`) so the console output mirrors each talking point.

```java
public class ExceptionBasics {
    public static void main(String[] args) {
        basicTryCatch();          // NumberFormatException demo
        multiCatchExample();      // Combining exceptions in one catch
        nestedTryExample();       // Inner try/catch re-throws to outer catch
        finallyExample();         // finally executes even after return
        throwVsThrowsExample();   // Difference between throw and throws
        throwableCatchExample();  // Catching Throwable (rare, top-level)
        finalKeywordExample();    // final keyword vs finally vs finalize
        try {
            tryWithResourcesExample();
        } catch (IOException e) {
            System.err.println("Resource read failed: " + e.getMessage());
        }
        propagateExample();       // Method declares throws and caller handles
    }
}
```

**Key Teaching Angles**
- **Checked vs. Unchecked:** Highlight that `IOException` (checked) forces handling, while `NumberFormatException` and `IllegalArgumentException` (unchecked) do not.
- **Basic `try/catch`:** `basicTryCatch()` keeps the program alive after a parsing failure, demonstrating graceful recovery.
- **Multi-catch:** `NumberFormatException | NullPointerException` shows how one handler can respond to multiple exception types that share a treatment.
- **Nested `try`:** `nestedTryExample()` catches data issues internally, wraps them in an `IllegalArgumentException`, and lets the outer catch log context—great for explaining error translation.
- **`finally`:** `computeGrade()` prints a line every time the method finishes, even when an exception or `return` occurs.
- **`throw` vs. `throws`:** `validateStock()` declares `throws IllegalArgumentException` (meaning callers must expect it) and uses `throw` to actually raise the exception. Stress that `throw` creates an exception instance, while `throws` advertises the possibility.
- **`Throwable`:** `throwableCatchExample()` demonstrates the root of Java’s exception hierarchy. Explain that catching `Throwable` is rarely advised, but it helps students understand the class structure (`Throwable` → `Exception` → `RuntimeException`).
- **`final`, `finally`, `finalize`:** `finalKeywordExample()` shows a `final` variable (cannot be reassigned). Connect it back to `finally` (block that always runs) and discuss `finalize()` as an obsolete cleanup hook that IntelliJ will warn against.
- **Try-with-resources:** Auto-closes `BufferedReader` and still throws an `IOException` when business rules fail—perfect place to mention suppressed exceptions (visible in the debugger).
- **Propagation with `throws`:** `readConfig()` pushes responsibility to the caller, mimicking how real APIs escalate issues.

Encourage students to set breakpoints and step through each method so they can observe the control flow as exceptions travel.

### Step 1: Scenario Setup — E-commerce Order Processor
1. Create the package `com.ecommerce.system` if needed.
2. Frame the problem: "We are automating order processing for an online shop. What can go wrong?" Collect answers to map them to upcoming exception cases.

### Step 2: Custom Checked Exception (`OutOfStockException`)
1. Add `OutOfStockException` extending `Exception`.
2. Emphasize that choosing `Exception` (instead of `RuntimeException`) makes it a checked exception—callers must handle or declare it.

```java
public class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}
```

### Step 3: Business Logic with Mixed Exceptions (`OrderProcessor`)
Construct an order processor that throws both checked and unchecked exceptions, plus guarantees logging in a `finally` block.

```java
public class OrderProcessor {
    public void processOrder(String itemCode, int quantity) throws OutOfStockException {
        System.out.println("\n--- Processing order for item: " + itemCode + ", quantity: " + quantity + " ---");
        try {
            if (itemCode == null) {
                throw new NullPointerException("Item code cannot be null.");
            }
            int stock = checkStockLevel(itemCode);
            if (quantity > stock) {
                throw new OutOfStockException("Cannot process order. Only " + stock + " items left in stock.");
            }
            if (quantity <= 0) {
                throw new IllegalArgumentException("Order quantity must be positive.");
            }
            System.out.println("Order successful! " + quantity + " of " + itemCode + " will be shipped.");
        } finally {
            System.out.println("...Finished order processing attempt.");
        }
    }
    // ...
}
```

**Prompt the Class:** For each `throw`, ask whether it signals a business rule (`OutOfStockException`) or a programmer error (`NullPointerException`, `IllegalArgumentException`). Show how IntelliJ indicates unreachable code if students accidentally add statements after a throw without restructuring.

### Step 4: Driving Scenarios and Catching Exceptions (`Main`)
Use `Main` to trigger success and failure paths and highlight different catch strategies.

```java
public class Main {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();

        try {
            processor.processOrder("LAPTOP-001", 2);
        } catch (OutOfStockException e) {
            System.err.println("Error: " + e.getMessage());
        }

        try {
            processor.processOrder("LAPTOP-001", 10);
        } catch (OutOfStockException e) {
            System.err.println("Order failed to place! Reason: " + e.getMessage());
        }

        try {
            processor.processOrder(null, 1);
        } catch (NullPointerException e) {
            System.err.println("System Error: A null item code was processed. " + e.getMessage());
        } catch (OutOfStockException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
```

**IntelliJ Callouts**
- Remove the `try/catch` temporarily to trigger the "Unhandled exception: OutOfStockException" warning. Use `Alt+Enter` to surround with a catch block and discuss how IntelliJ scaffolds the code.
- Introduce multi-catch by handling `NullPointerException | IllegalArgumentException` together as an exercise.
- Debug with **Shift+F9**, pause inside a `catch`, and inspect the exception object’s fields (`message`, `cause`, `stackTrace`).

### Step 5: Summarize and Compare Concepts
After running the e-commerce flow, loop back to key vocabulary:
- **throw vs throws vs Throwable:**
  - `throw new ...` creates and launches an exception.
  - `throws` in the method signature advertises that the method might `throw` that type.
  - `Throwable` is the superclass for everything that can be thrown (including `Error`), but everyday code usually works with `Exception` subclasses.
- **final vs finally vs finalize:**
  - `final` applies to variables, methods, or classes to prevent reassignment/overriding/inheritance.
  - `finally` is the block that always executes after `try/catch`.
  - `finalize()` is a legacy cleanup hook on `Object`—deprecated and rarely used; bring it up so students recognize the name in interview questions.
- **Propagation:** Show how `readConfig()` bubbles `IOException` upward, and discuss when you’d rather handle versus propagate in real projects.

---

## Extension Prompts
1. **Payment Flow:** Add `PaymentException` / `PaymentDeclinedException` plus a `chargeCustomer()` method. Practice chaining catches and using `getCause()`.
2. **User Input Loop:** Wrap `processOrder` in a `Scanner` loop, catch `InputMismatchException`, and use `scanner.nextLine()` in a `finally` to clear bad input.
3. **Centralized Handling:** Create a top-level `try` in `Main` that catches `Throwable` and logs, while inner blocks handle expected issues. Discuss pros/cons.
4. **Try-with-Resources Deep Dive:** Swap the `StringReader` for `FileReader` and inspect suppressed exceptions in IntelliJ’s debugger.

## Related Files
- `src/com/ecommerce/system/ExceptionBasics.java`
- `src/com/ecommerce/system/OutOfStockException.java`
- `src/com/ecommerce/system/OrderProcessor.java`
- `src/com/ecommerce/system/Main.java`

Encourage students to tweak inputs, introduce new exception types, and lean on IntelliJ’s hints. The more they experiment, the more natural Java’s exception model will feel.
