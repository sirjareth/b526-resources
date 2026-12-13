# Activity: Polymorphism with Pen

## Objective

Continue your Inheritance with Pen activity by practicing method overriding, runtime polymorphism, and method overloading with `Pen`, `Ballpen`, `Marker`, and `Pencil`.

## Setup

Use the classes from your Inheritance with Pen activity as your starting point. Do not start from scratch. Keep all classes in package `com.joysistvi.s15.activity`.

Your project should contain these files:

```text
src/main/java/com/joysistvi/s15/activity/Pen.java
src/main/java/com/joysistvi/s15/activity/Ballpen.java
src/main/java/com/joysistvi/s15/activity/Marker.java
src/main/java/com/joysistvi/s15/activity/Pencil.java
src/main/java/com/joysistvi/s15/activity/Main.java
```

The `main()` method must be in the public `Main` class in `Main.java`.

## Part 1: Override Pen Behaviors

1. In `Pen`, add this method:

   ```java
   public void refill() {
       System.out.println("Refilling the pen.");
   }
   ```

2. Override `refill()` in each child class. Use `@Override` and print the required message:

   - `Ballpen`: `Replacing the ballpen ink refill.`
   - `Marker`: `Refilling the marker ink.`
   - `Pencil`: `Replacing the pencil lead.`

3. In `Pen`, add this second method:

   ```java
   public void prepareToWrite() {
       System.out.println("Preparing the pen to write.");
   }
   ```

4. Override `prepareToWrite()` in each child class. Use `@Override` and print the required message:

   - `Ballpen`: `Clicking the ballpen to extend the tip.`
   - `Marker`: `Removing the marker cap.`
   - `Pencil`: `Sharpening the pencil.`

5. Keep the existing overridden `write()` method in each child class. Make sure it uses `@Override` and keeps its own message from the inheritance activity:

   - `Ballpen`: `Writing smoothly with a ballpen.`
   - `Marker`: `Writing boldly with a marker.`
   - `Pencil`: `Writing with a pencil.`

## Part 2: Add Overloaded `write()` Methods

Add these two methods to `Pen`:

```java
public void write(String text) {
    System.out.println("Writing \"" + text + "\" with a pen.");
}

public void write(String text, String inkColor) {
    System.out.println("Writing \"" + text + "\" in " + inkColor + " ink with a pen.");
}
```

These methods are overloaded because they have the same name but different parameter lists. Do not override these two methods in `Ballpen`, `Marker`, or `Pencil`; the child classes inherit them from `Pen`.

## Part 3: Use Runtime Polymorphism

In `Main.main()`, create one object of each class using a `Pen` reference:

```java
Pen pen = new Pen("Generic", "Blue", 18.0);
Pen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
Pen marker = new Marker("Pentel", "Red", 35.0, true);
Pen pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");
```

The constructor parameters match the Inheritance with Pen activity. The reference type is `Pen`, while each object has its own actual class.

Create this method in `Main`:

```java
public static void testPen(Pen pen) {
    System.out.println(pen);
    pen.write();
    pen.refill();
    pen.prepareToWrite();
}
```

Call `testPen()` once for each of the four objects. Before each call, print a heading identifying the object, such as `=== Ballpen ===`.

When `testPen()` calls `write()`, `refill()`, and `prepareToWrite()`, Java runs the overridden methods belonging to the actual object. For example, a `Pen` reference holding a `Marker` object runs `Marker`'s versions of these methods.

## Part 4: Try the Overloaded Methods

Create a `Pen` reference that refers to a child object, then call both overloaded methods through it:

```java
Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
writingDemo.write("Hello");
writingDemo.write("Hello", "Blue");
```

Both calls use the overloaded methods declared in `Pen`.

## Sample Output

```text
=== Pen ===
Brand: Generic
Color: Blue
Weight in Grams: 18.0
Writing with a pen.
Refilling the pen.
Preparing the pen to write.

=== Ballpen ===
Type: Ballpen
Brand: Pilot
Color: Black
Weight in Grams: 20.0
Point Size: 1.0
Writing smoothly with a ballpen.
Replacing the ballpen ink refill.
Clicking the ballpen to extend the tip.

=== Marker ===
Type: Marker
Brand: Pentel
Color: Red
Weight in Grams: 35.0
Permanent: Yes
Writing boldly with a marker.
Refilling the marker ink.
Removing the marker cap.

=== Pencil ===
Type: Pencil
Brand: Mongol
Color: Yellow
Weight in Grams: 10.0
Hardness: 2B
Writing with a pencil.
Replacing the pencil lead.
Sharpening the pencil.

=== Overloading ===
Writing "Hello" with a pen.
Writing "Hello" in Blue ink with a pen.
```

## Save, Run, and Submit

1. Save your changes to all five Java files.
2. Run `Main` and confirm that all four objects display their details and the correct `write()`, `refill()`, and `prepareToWrite()` messages.
3. Confirm that both overloaded `write()` calls display their messages.
4. Submit your main GitHub repository URL as instructed by your trainer.

Be ready to explain why the overridden methods depend on the object's actual class and how Java distinguishes overloaded methods by their parameters.
