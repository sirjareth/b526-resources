# Activity: Inheritance with Pen

## Objective

Apply inheritance by moving shared pen data into a parent class named `Pen`, then creating two child classes: `Marker` and `Pencil`.

## Setup

Use your `Ballpen` class from the encapsulation discussion as the starting point. For this CodeGo activity, place all five classes in package `com.joysistvi.s14.activity`. Update the package declaration in your existing `Ballpen` class to match.

Create these Java files:

```text
Pen.java
Ballpen.java
Marker.java
Pencil.java
Main.java
```

Create a public class with the matching name in each file. The `main()` method must be in `Main.java`, inside the public `Main` class.

## Part 1: Create the Parent Class `Pen`

1. Create a public class named `Pen` with these private data members:
   - `String brand`
   - `String color`
   - `double weightInGrams`

2. Add this public parameterized constructor. Use `this` to assign the fields:

   ```java
   public Pen(String brand, String color, double weightInGrams)
   ```

3. Add public getters and setters for all three fields.

4. Add this public method:

   ```java
   public void write() {
       System.out.println("Writing with a pen.");
   }
   ```

5. Override `toString()` to return the brand, color, and weight in grams. Use clear labels such as `Brand:`, `Color:`, and `Weight in Grams:`.

## Part 2: Update the `Ballpen` Class

6. Make `Ballpen` extend `Pen`.

7. Keep only `pointSize` as a data member in `Ballpen`. Remove `brand`, `color`, and `weightInGrams` from this class because they are inherited from `Pen`.

8. Add or update the public constructor to accept the inherited fields and `pointSize`, then pass the inherited values to the parent constructor with `super(...)`:

   ```java
   public Ballpen(String brand, String color, double weightInGrams, double pointSize)
   ```

9. Add a getter and setter for `pointSize`. Do not redeclare getters or setters for the inherited fields.

10. Override `write()` to display:

    ```text
    Writing smoothly with a ballpen.
    ```

11. Override `toString()`. Use `super.toString()` to include the inherited details, then add the type `Ballpen` and its point size.

## Part 3: Create the `Marker` Class

12. Create a public class named `Marker` that extends `Pen`.

13. Add one extra private data member:

    ```java
    boolean permanent
    ```

14. Add a public parameterized constructor with this signature. Use `super(...)` to pass the shared pen details to `Pen`:

    ```java
    public Marker(String brand, String color, double weightInGrams, boolean permanent)
    ```

15. Add a public getter and setter for `permanent`.

16. Override `write()` to display:

    ```text
    Writing boldly with a marker.
    ```

17. Override `toString()` using `super.toString()`, then include the type `Marker` and the permanent status. Display the boolean as `Yes` or `No`.

## Part 4: Create the `Pencil` Class

18. Create a public class named `Pencil` that extends `Pen`.

19. Add one extra private data member:

    ```java
    String hardness
    ```

20. Add a public parameterized constructor with this signature. Use `super(...)` to pass the shared pen details to `Pen`:

    ```java
    public Pencil(String brand, String color, double weightInGrams, String hardness)
    ```

21. Add a public getter and setter for `hardness`.

22. Override `write()` to display:

    ```text
    Writing with a pencil.
    ```

23. Override `toString()` using `super.toString()`, then include the type `Pencil` and its hardness.

## Part 5: Update the `Main` Class

24. In `Main.main()`, create:
    - One `Ballpen` object
    - One `Marker` object
    - One `Pencil` object

25. Use these sample values so your output can be compared with the sample below:
    - Ballpen: Pilot, Black, `20.0` grams, point size `1.0`
    - Marker: Pentel, Red, `35.0` grams, permanent `true`
    - Pencil: Mongol, Yellow, `10.0` grams, hardness `2B`

26. For each object, print a heading, print the object using `System.out.println(object)`, and call its `write()` method.

## Sample Output

```text
=== Ballpen ===
Type: Ballpen
Brand: Pilot
Color: Black
Weight in Grams: 20.0
Point Size: 1.0
Writing smoothly with a ballpen.

=== Marker ===
Type: Marker
Brand: Pentel
Color: Red
Weight in Grams: 35.0
Permanent: Yes
Writing boldly with a marker.

=== Pencil ===
Type: Pencil
Brand: Mongol
Color: Yellow
Weight in Grams: 10.0
Hardness: 2B
Writing with a pencil.
```

The labels and values must clearly identify each object's type and data. Keep the required `write()` messages as shown.

## Save, Run, and Submit

1. Save all five Java files in the same package.
2. Run `Main` and confirm that the Ballpen, Marker, and Pencil details and write messages are displayed.
3. Submit your main GitHub repository URL as instructed by your trainer.

Be ready to explain how `extends`, `super(...)`, method overriding, and `super.toString()` work in your classes.