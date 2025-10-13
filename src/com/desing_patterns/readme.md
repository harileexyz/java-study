

## **End-to-End Study Guide: Introduction to Design Patterns in Java**

**Objective:** To introduce the concept of Design Patterns and provide a deep, practical understanding of two fundamental patterns: Singleton and Adapter.

### **Table of Contents**

1.  **What Are Design Patterns?** The Cooking Recipe Analogy
2.  **The Singleton Pattern:** Ensuring One and Only One
3.  **The Adapter Pattern:** Making Incompatible Things Work Together
4.  Practice Questions & Solutions

---
---

### **1. What Are Design Patterns?**

#### **1.1. Detailed Description**

A **Design Pattern** is a **general, reusable solution to a commonly occurring problem** within a given context in software design. It's not a finished piece of code that can be plugged in directly. Instead, it's a **template** or a **description** of how to solve a problem that can be used in many different situations.

Think of them as the collected wisdom of experienced software developers. Over decades, developers noticed they were solving the same kinds of problems over and over again. Design patterns are the documented, proven, and optimized solutions to these recurring problems.

**Why are they important?**
*   **Proven Solutions:** You don't have to reinvent the wheel. You are using a solution that has been tested and refined by many others.
*   **Shared Vocabulary:** When you say, "I'm using a Singleton for the database connection," other developers on your team immediately understand the structure and intent of your code without needing a lengthy explanation.
*   **Improved Code Structure:** Using patterns leads to code that is more maintainable, flexible, and reusable.

#### **1.2. Analogy to Remember: Cooking Recipes**

*   Imagine you want to make a cake. You could try mixing ingredients randomly, but you'll probably fail.
*   Instead, you look for a **recipe for "cake"**. A recipe is a **pattern**.
*   It gives you the **template**: a list of ingredients (components) and a set of instructions (the relationships between them).
*   It's **not a finished cake**. You still have to do the work, and you can adapt it (add chocolate chips, use a different pan), but the fundamental pattern for making a successful cake remains the same.
*   Similarly, there are recipes (patterns) for common software problems like "ensure only one object of a certain type ever exists" (Singleton) or "make two incompatible interfaces work together" (Adapter).

---
---

### **2. The Singleton Pattern**

**Category:** Creational Pattern (concerned with how objects are created).

#### **2.1. The Problem it Solves**

Sometimes, you need to ensure that there is **one, and only one, instance** of a particular class throughout your entire application.

**When would you need this?**
*   **Database Connections:** You typically want a single connection pool manager that all parts of your application share.
*   **Configuration Managers:** An application should have one central place to get configuration settings (like a `Configuration.getInstance()`).
*   **Logging Services:** You usually want a single logging object to handle all log messages to ensure they are written to a file in an orderly fashion.

Creating multiple instances of these would waste resources, lead to inconsistent behavior, and cause bugs.

#### **2.2. The Solution: How Singleton Works**

The Singleton pattern enforces the "one and only one" rule by making the class itself responsible for its own creation and lifecycle. It does this with three key ingredients:

1.  **A `private` static instance of itself:** The class holds its one and only instance in a `private static` field.
2.  **A `private` constructor:** This prevents anyone *outside* the class from creating a new instance using the `new` keyword.
3.  **A `public static` method (usually called `getInstance()`):** This is the single, global point of access. The first time this method is called, it creates the new instance. On every subsequent call, it simply **returns the already existing instance**.

#### **2.3. Analogy to Remember: The School Principal**

*   A school can have many teachers and many students, but there is **only one Principal**.
*   **Private Constructor:** You can't just "create" a new Principal. The position is controlled by the school's internal board.
*   **`getInstance()` Method:** If you need to speak to the Principal, you don't create one. You go to the front office and say, "I need to see the Principal." The office assistant (the `getInstance()` method) will then direct you to the **one and only** Principal that already exists. Everyone who asks gets directed to the same person.

#### **2.4. Example: A `DatabaseConnection` Singleton in Code**

Let's build a simple logger that ensures all parts of an application log to the same instance.

```java
public class Logger {
    // 1. A private static instance of the class itself.
    // It's initialized to null initially. This is called "lazy initialization".
    private static Logger instance;

    // A field to hold some data for our logger.
    private String logFile = "application.log";

    // 2. A private constructor. This prevents anyone from doing 'new Logger()'.
    private Logger() {
        // This could contain setup logic, like opening the log file.
        System.out.println("Logger instance created. Logging to: " + logFile);
    }

    // 3. The public static method to get the single instance.
    public static Logger getInstance() {
        // If an instance doesn't exist yet, create one.
        if (instance == null) {
            instance = new Logger();
        }
        // Return the one and only instance.
        return instance;
    }

    // A regular method for the logger to use.
    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}

// Main class to demonstrate the Singleton pattern.
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Starting Application ---");

        // Get the logger instance.
        Logger logger1 = Logger.getInstance();
        logger1.log("User logged in.");

        // Get the logger instance again from another part of the app.
        Logger logger2 = Logger.getInstance();
        logger2.log("Data was processed.");

        // --- Verification ---
        // Let's check if logger1 and logger2 are the same object.
        if (logger1 == logger2) {
            System.out.println("\nVerification: logger1 and logger2 are the exact same instance.");
            System.out.println("The Singleton pattern is working!");
        } else {
            System.out.println("\nError: Multiple logger instances were created.");
        }
    }
}
```
**Expected Output:**
```
--- Starting Application ---
Logger instance created. Logging to: application.log
[LOG]: User logged in.
[LOG]: Data was processed.

Verification: logger1 and logger2 are the exact same instance.
The Singleton pattern is working!
```
**Teaching Point:** Emphasize that "Logger instance created" is printed only **once**, even though we called `getInstance()` twice. This proves that the constructor was only run the first time.

---
---

### **3. The Adapter Pattern**

**Category:** Structural Pattern (concerned with how classes and objects are composed to form larger structures).

#### **3.1. The Problem it Solves**

You have two classes with **incompatible interfaces**, but you need them to work together. You cannot change the source code of one or both of these classes (perhaps they come from a third-party library).

**When would you need this?**
*   You have a new, modern charting library that expects data as a JSON object, but your old system provides data as an XML string.
*   Your application works with `Square` objects, but you are given a third-party library that provides `Rectangle` objects, and you need to make them fit.
*   You have a media player that understands `AudioPlayer` interfaces, but you are given a new video library with a `VideoPlayer` interface.

#### **3.2. The Solution: How Adapter Works**

The Adapter pattern acts as a **translator** or a **middleman**. You create a new class—the **Adapter**—that "wraps" one of the incompatible objects (the *adaptee*) and exposes an interface that the client code expects.

The Adapter's job is to receive calls in one format and translate them into calls in the format the adaptee understands.

#### **3.3. Analogy to Remember: The Power Plug Adapter**

*   **The Client:** Your Indian laptop with its three-pin plug.
*   **The Incompatible Service (Adaptee):** A two-pin American wall socket.
*   **The Problem:** Your laptop's plug doesn't fit into the American socket. Their interfaces are incompatible.
*   **The Solution (The Adapter):** You use a **power plug adapter**.
    *   One side of the adapter has the three-hole interface that your laptop **expects**.
    *   The other side has the two-pin plug that the American socket **provides**.
    *   The adapter's job is to simply translate between the two, allowing your laptop to get power from the wall socket.

#### **3.4. Example: The `Bird` and `ToyDuck` Analogy in Code**

Let's imagine we have a program that works with `Bird` objects, which can `fly()` and `makeSound()`. Now, we get a new class, `ToyDuck`, which can `squeak()`. We want to make the `ToyDuck` behave like a `Bird`.

```java
// --- Our system works with this interface ---
interface Bird {
    void fly();
    void makeSound();
}

// A concrete implementation of a bird
class Sparrow implements Bird {
    public void fly() {
        System.out.println("Sparrow is flying.");
    }
    public void makeSound() {
        System.out.println("Chirp chirp!");
    }
}


// --- The INCOMPATIBLE class from a third-party library ---
// We cannot change this class. It has a 'squeak' method, not 'makeSound'.
class ToyDuck {
    public void squeak() {
        System.out.println("Squeak squeak!");
    }
}


// --- The ADAPTER Class ---
// This class makes a ToyDuck look and behave like a Bird.
class BirdAdapter implements Bird {
    // The adapter holds a reference to the object it needs to adapt.
    private ToyDuck toyDuck;

    public BirdAdapter(ToyDuck toyDuck) {
        this.toyDuck = toyDuck;
    }

    // --- Translation Logic ---
    @Override
    public void fly() {
        // A toy duck can't fly, so we provide a sensible implementation.
        System.out.println("A toy duck can't fly.");
    }

    @Override
    public void makeSound() {
        // Here's the key translation: The 'makeSound' call is
        // translated into a 'squeak' call on the toy duck.
        toyDuck.squeak();
    }
}


// --- Main class to demonstrate ---
public class Main {
    public static void main(String[] args) {
        Sparrow sparrow = new Sparrow();
        ToyDuck plasticDuck = new ToyDuck();

        // Create an adapter to make the duck behave like a bird
        Bird duckAdapter = new BirdAdapter(plasticDuck);

        System.out.println("--- Testing the real bird ---");
        sparrow.fly();
        sparrow.makeSound();

        System.out.println("\n--- Testing the toy duck through the adapter ---");
        // We can now treat the adapted duck just like any other bird.
        duckAdapter.fly();
        duckAdapter.makeSound(); // This will call squeak() internally!
    }
}
```
**Expected Output:**
```
--- Testing the real bird ---
Sparrow is flying.
Chirp chirp!

--- Testing the toy duck through the adapter ---
A toy duck can't fly.
Squeak squeak!
```
**Teaching Point:** Emphasize that the `main` method works with `Bird` objects. It doesn't know or care that one of them is secretly a `ToyDuck` being translated by an adapter. This decoupling is the main benefit of the pattern.

---
---

## **Practice Questions & Solutions**

**❓ Q1. Singleton: The Game `Settings` Manager**
Create a Singleton class named `Settings`.
1.  The `Settings` class should have some configuration data, like `private String difficulty = "Normal";` and `private int volume = 75;`.
2.  Implement the Singleton pattern correctly (private constructor, private static instance, public static `getInstance()` method).
3.  Add public getter/setter methods for `difficulty` and `volume`.
4.  In `main`, get the `Settings` instance twice into two different variables (`settings1` and `settings2`).
5.  Use `settings1` to change the difficulty to "Hard".
6.  Then, use `settings2` to print the difficulty. If it prints "Hard", the Singleton is working.

**❓ Q2. Adapter: The `Image` Viewer**
You have an `ImageViewer` that can only `showPng(PngImage image)`. You are given a new library that provides `JpegImage` objects. Create an adapter.
1.  Create an interface `PngImage` with a method `render()`.
2.  Create a class `JpegImage` with a method `display()`.
3.  Create an `ImageAdapter` that implements `PngImage` but holds a `JpegImage`.
4.  The `render()` method of the adapter should call the `display()` method of the `JpegImage` it holds.
5.  Create an `ImageViewer` with a `showPng(PngImage image)` method.
6.  In `main`, create a `JpegImage` and an `ImageAdapter` for it, then pass the adapter to the `ImageViewer`.

---

## **✅ Solutions to Practice Questions**

**Solution Q1: The `Settings` Singleton**
```java
class Settings {
    private static Settings instance;
    private String difficulty = "Normal";
    private int volume = 75;

    private Settings() {} // Private constructor

    public static Settings getInstance() {
        if (instance == null) {
            instance = new Settings();
        }
        return instance;
    }

    // Getters and Setters
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = volume; }
}

public class Main {
    public static void main(String[] args) {
        Settings settings1 = Settings.getInstance();
        Settings settings2 = Settings.getInstance();

        System.out.println("Initial difficulty: " + settings1.getDifficulty());

        // Change settings using the first reference
        System.out.println("Changing difficulty to 'Hard' using settings1...");
        settings1.setDifficulty("Hard");

        // Read settings using the second reference
        System.out.println("Difficulty according to settings2: " + settings2.getDifficulty());

        if (settings1 == settings2) {
            System.out.println("Verified: Both references point to the same object.");
        }
    }
}
```

**Solution Q2: The `Image` Adapter**
```java
// The interface our system expects
interface PngImage {
    void render();
}

// The incompatible class we are given
class JpegImage {
    private String imageName;
    public JpegImage(String name) { this.imageName = name; }
    public void display() {
        System.out.println("Displaying JPEG image: " + imageName);
    }
}

// The Adapter class
class ImageAdapter implements PngImage {
    private JpegImage jpegImage;

    public ImageAdapter(JpegImage jpegImage) {
        this.jpegImage = jpegImage;
    }

    // Translate the 'render' call to a 'display' call
    @Override
    public void render() {
        jpegImage.display();
    }
}

// Our client code that only understands PngImage
class ImageViewer {
    public void showPng(PngImage image) {
        System.out.print("ImageViewer is rendering the image... ");
        image.render();
    }
}

public class Main {
    public static void main(String[] args) {
        ImageViewer viewer = new ImageViewer();
        JpegImage jpeg = new JpegImage("vacation_photo.jpeg");

        // We can't pass 'jpeg' directly to the viewer.
        // viewer.showPng(jpeg); // COMPILE ERROR!

        // So we create an adapter that makes the JpegImage look like a PngImage.
        ImageAdapter adapter = new ImageAdapter(jpeg);

        // Now we can pass the adapter to the viewer.
        viewer.showPng(adapter);
    }
}
```

Of course. Focusing on just the Singleton pattern with targeted questions is a great way to ensure students master its intricacies.

Here are a variety of exam-style questions specifically for the Singleton Design Pattern, ranging from theory and definitions to code analysis and implementation.

---
---

### **Exam-Style Practice Questions: The Singleton Pattern**

### **Section A: Short Answer & Theory Questions (2-3 Marks Each)**

**Q1: What is the primary intent of the Singleton Design Pattern?**

**Answer:**
The primary intent of the Singleton Design Pattern is to **ensure that a class has only one instance** and to provide a **single, global point of access** to that instance.

---

**Q2: List the three essential components needed to correctly implement the Singleton pattern in Java.**

**Answer:**
1.  A **`private static` field** to hold the single instance of the class.
2.  A **`private` constructor** to prevent external instantiation with the `new` keyword.
3.  A **`public static` method** (commonly named `getInstance()`) that returns the single instance, creating it if it doesn't already exist.

---

**Q3: Give two real-world scenarios where using the Singleton pattern would be appropriate.**

**Answer:**
1.  **Configuration Manager:** An application needs a single object to manage and provide access to all its configuration settings (e.g., database URL, API keys, theme settings). Having multiple configuration objects could lead to inconsistent states.
2.  **Logging Service:** A system-wide logger that writes messages to a single file. If multiple logger objects existed, they might try to write to the same file simultaneously, causing file corruption or jumbled log messages.

---

**Q4: What is "lazy initialization" in the context of the Singleton pattern?**

**Answer:**
Lazy initialization is a strategy where the single instance of the Singleton class is not created until the `getInstance()` method is called for the first time. The instance is created "on-demand." This is achieved by checking if the static instance variable is `null` inside the `getInstance()` method. It is beneficial as it avoids creating the object if it is never used, saving memory and resources.

---

### **Section B: Code Analysis Questions (4-5 Marks Each)**

**Q5: The following code attempts to create a Singleton. Identify the flaw in the implementation. How would you fix it?**

```java
public class FlawedSingleton {
    public static FlawedSingleton instance = new FlawedSingleton();

    // The constructor is not private!
    public FlawedSingleton() {
        System.out.println("New instance created.");
    }
}

// In another file:
public class Main {
    public static void main(String[] args) {
        FlawedSingleton s1 = FlawedSingleton.instance;
        
        // The flaw is demonstrated here:
        FlawedSingleton s2 = new FlawedSingleton(); // This is possible!
        
        if (s1 == s2) {
            System.out.println("Singleton is working.");
        } else {
            System.out.println("Singleton is broken: multiple instances exist.");
        }
    }
}
```

**Answer:**

**The Flaw:** The constructor `public FlawedSingleton()` is declared as `public`. This allows any other class to create new instances of `FlawedSingleton` using the `new` keyword, which violates the core principle of the Singleton pattern.

**How to Fix It:** The constructor must be declared as **`private`**.

**Corrected Code Snippet:**
```java
public class FixedSingleton {
    public static FixedSingleton instance = new FixedSingleton();

    // FIX: Make the constructor private.
    private FixedSingleton() {
        System.out.println("New instance created.");
    }
}
```

---

**Q6: What will be the output of the following program? Explain your reasoning.**

```java
class President {
    private static President thePresident;

    private President() {
        System.out.println("A new president has been elected!");
    }

    public static President getInstance() {
        if (thePresident == null) {
            thePresident = new President();
        }
        return thePresident;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("First meeting:");
        President p1 = President.getInstance();

        System.out.println("Second meeting:");
        President p2 = President.getInstance();
    }
}
```

**Answer:**

**Output:**
```
First meeting:
A new president has been elected!
Second meeting:
```

**Explanation:**
1.  The `main` method starts, and "First meeting:" is printed.
2.  `President.getInstance()` is called for the first time.
3.  Inside `getInstance()`, the `if (thePresident == null)` check is performed. Since `thePresident` is `null` initially, the condition is true.
4.  The line `thePresident = new President();` is executed. This calls the `private` constructor, which prints "A new president has been elected!". The static `thePresident` variable now holds a reference to this new object.
5.  "Second meeting:" is printed.
6.  `President.getInstance()` is called for the second time.
7.  Inside `getInstance()`, the `if (thePresident == null)` check is performed again. This time, `thePresident` is **not null**, so the condition is false.
8.  The code inside the `if` block is skipped, and the existing instance is returned. The constructor is **not called a second time**. Therefore, no more text is printed.

---

### **Section C: Programming and Problem-Solving (5-10 Marks Each)**

**Q7: Implement a Singleton class named `GameManager`.**
The `GameManager` class should manage the state of a game.
1.  Implement the Singleton pattern correctly to ensure only one `GameManager` can exist.
2.  Add a `private` field `gameState` of type `String`, initialized to `"Not Started"`.
3.  Add two `public` methods:
    *   `startGame()` which changes the `gameState` to `"Running"`.
    *   `endGame()` which changes the `gameState` to `"Finished"`.
4.  Add a `public` method `displayGameState()` which prints the current `gameState`.
5.  In your `main` method, get the `GameManager` instance, start the game, display the state, end the game, and display the state again to prove it's managing a single, consistent state.

**Solution Q7:**
```java
class GameManager {
    private static GameManager instance;
    private String gameState;

    // Private constructor to prevent outside instantiation
    private GameManager() {
        this.gameState = "Not Started";
    }

    // Public static method to get the single instance
    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    // Public methods to manage the game state
    public void startGame() {
        this.gameState = "Running";
        System.out.println("Game has started!");
    }

    public void endGame() {
        this.gameState = "Finished";
        System.out.println("Game has finished!");
    }
    
    public void displayGameState() {
        System.out.println("Current Game State: " + this.gameState);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Accessing Game Manager ---");
        
        GameManager gm1 = GameManager.getInstance();
        gm1.displayGameState(); // Should print "Not Started"

        System.out.println("\n--- Starting the game ---");
        gm1.startGame();
        
        // Let's get the instance again from another part of the code
        GameManager gm2 = GameManager.getInstance();
        gm2.displayGameState(); // Should print "Running", because gm1 and gm2 are the same object

        System.out.println("\n--- Ending the game ---");
        gm2.endGame();
        gm1.displayGameState(); // Should print "Finished"
    }
}
```
