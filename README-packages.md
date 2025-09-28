# Teaching Guide: Packages in IntelliJ IDEA

This guide mirrors the live coding session you will run with B.Tech students inside IntelliJ IDEA. IntelliJ keeps the folder structure and classpath tidy, so every minute can focus on concepts, code, and IDE feedback.

---

## Part 1: Mastering Packages in IntelliJ

**Objective:** Demonstrate how to create and use packages, and how access modifiers behave across package boundaries. Students should already know how to create a Java project.

### Step 1: Setting Up the Project Structure
1. Create a new Java project named `SchoolManagementSystem`.
2. In the Project tool window, right-click `src` → **New** → **Package** → `com.school.staff`.
3. Repeat for `com.school.students`.

```text
SchoolManagementSystem/
└── src/
    ├── com/
    │   └── school/
    │       ├── staff/
    │       └── students/
```
**Teaching Point:** The package name maps directly to the folder path. IntelliJ builds the directories for you the moment you add a package.

### Step 2: Creating the `Teacher` Class with Access Modifiers
1. Right-click `com.school.staff` → **New** → **Java Class** → `Teacher`.
2. Paste this code and explain each modifier using real-life analogies.

```java
package com.school.staff;

public class Teacher {
    public String publicName = "Mr. Sharma";
    protected String protectedSubject = "Computer Science";
    String defaultLockerId = "STAFF-LOCKER-101";
    private double privateSalary = 75000.0;

    public void displayInternalInfo() {
        System.out.println("--- Teacher's Internal View ---");
        System.out.println("Name: " + this.publicName);
        System.out.println("Subject: " + this.protectedSubject);
        System.out.println("Locker ID: " + this.defaultLockerId);
        System.out.println("Salary: " + this.privateSalary);
    }
}
```
**Teaching Point:** `protected` is visible to the "family", default is for the same package, and `private` is the teacher’s secret ledger.

### Step 3: Same-Package Access with `Principal`
1. Add `com.school.staff.Principal`.
2. Type `teacher.privateSalary` live and show IntelliJ’s red underline before commenting the line.

```java
package com.school.staff;

public class Principal {
    public void checkTeacherStatus() {
        Teacher teacher = new Teacher();

        System.out.println("\n--- Principal's View (Same Package) ---");
        System.out.println("Teacher's Name: " + teacher.publicName);
        System.out.println("Teacher's Subject: " + teacher.protectedSubject);
        System.out.println("Teacher's Locker: " + teacher.defaultLockerId);
        // System.out.println("Teacher's Salary: " + teacher.privateSalary);
    }
}
```
**Teaching Point:** IntelliJ immediately flags the illegal access, reinforcing `private` scope without compiling.

### Step 4: Cross-Package Access with `Student`
1. Create `com.school.students.Student`.
2. Type `Teacher teacher = new Teacher();` and let IntelliJ insert the import.
3. Uncomment each illegal line one at a time to show the compiler errors.

```java
package com.school.students;

import com.school.staff.Teacher;

public class Student {
    public void viewPublicTeacherInfo() {
        Teacher teacher = new Teacher();

        System.out.println("\n--- Student's View (Different Package) ---");
        System.out.println("Teacher's Name: " + teacher.publicName);
        // System.out.println(teacher.protectedSubject);
        // System.out.println(teacher.defaultLockerId);
        // System.out.println(teacher.privateSalary);
    }
}
```
**Teaching Point:** `protected` does **not** cross packages unless there is inheritance, while default (package-private) never leaves the package.

### Step 5: Running Everything from `Main`
1. Create `com.school.students.Main`.
2. Demonstrate running via the gutter icon or **Run 'Main.main()'**.

```java
package com.school.students;

import com.school.staff.Principal;
import com.school.staff.Teacher;

public class Main {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.displayInternalInfo();

        Principal principal = new Principal();
        principal.checkTeacherStatus();

        Student student = new Student();
        student.viewPublicTeacherInfo();
    }
}
```
**Teaching Point:** Even though some lines are commented out due to errors, the compiled code still runs smoothly, and students can see each viewpoint in the console.

---

## Practice Prompt for Students
- Add a `Counselor` class in `com.school.staff` and a `Parent` class in a new package `com.school.community`. Ask them to predict which fields they can access and verify in IntelliJ.

## Related Files
- `src/com/school/staff/Teacher.java`
- `src/com/school/staff/Principal.java`
- `src/com/school/students/Student.java`
- `src/com/school/students/Main.java`

Encourage students to keep IntelliJ’s Project view open so they constantly connect package names with folder layout.
