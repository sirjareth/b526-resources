# Activity: Abstraction with Pen

## Objective

Continue your Inheritance with Pen and Polymorphism with Pen activities. Make Pen abstract, use interfaces to describe refillable and clickable behavior, and call methods through abstract-class and interface references.

## Setup

Use your completed Polymorphism with Pen activity as the starting point. Do not start from scratch. Keep all classes in package com.joysistvi.s16.activity.

Your project should contain these files:

    src/main/java/com/joysistvi/s16/activity/Pen.java
    src/main/java/com/joysistvi/s16/activity/Refillable.java
    src/main/java/com/joysistvi/s16/activity/Clickable.java
    src/main/java/com/joysistvi/s16/activity/Ballpen.java
    src/main/java/com/joysistvi/s16/activity/Marker.java
    src/main/java/com/joysistvi/s16/activity/Pencil.java
    src/main/java/com/joysistvi/s16/activity/Main.java

The main() method must be in the public Main class in Main.java.

## Part 1: Make Pen Abstract

1. Change Pen into an abstract class.

2. Change write() into an abstract method:

        public abstract void write();

3. Remove refill() from Pen. The refill behavior will be declared in the Refillable interface.

4. Keep Pen's constructor, getters, setters, toString(), and both overloaded write methods from the Polymorphism with Pen activity.

5. Keep prepareToWrite() from the previous activity, including its child overrides and messages.

6. Add this regular method to Pen:

        public void store() {
            System.out.println("Storing the pen in the pencil case.");
        }

7. Try creating a Pen object with new Pen(...). Read the compiler error, then remove that line. Add a comment in Main.java explaining that an abstract class cannot be instantiated directly.

## Part 2: Create the Interfaces

Create Refillable.java in the same package. It must declare this constant and method:

        int MAX_REFILLS = 5;
        void refill();

Create Clickable.java in the same package. It must declare this constant and method:

        String CLICK_SOUND = "Click!";
        void click();

These are interface members: the constants are public, static, and final, and the methods are public and abstract by default.

## Part 3: Update the Child Classes

Keep all three child classes from the previous activity.

1. Ballpen must extend Pen and implement both Refillable and Clickable:

        public class Ballpen extends Pen implements Refillable, Clickable

2. Marker and Pencil must each extend Pen and implement only Refillable:

        public class Marker extends Pen implements Refillable
        public class Pencil extends Pen implements Refillable

3. Keep each class's constructor, fields, getters, setters, and toString() from the previous activity. Child constructors must continue using super(...) and child toString() methods must continue using super.toString().

4. Each child class must implement write(), refill(), and prepareToWrite(). Keep these messages:

   - Ballpen write(): Writing smoothly with a ballpen.
   - Marker write(): Writing boldly with a marker.
   - Pencil write(): Writing with a pencil.
   - Ballpen refill(): Replacing the ballpen ink refill.
   - Marker refill(): Refilling the marker ink.
   - Pencil refill(): Replacing the pencil lead.
   - Ballpen prepareToWrite(): Clicking the ballpen to extend the tip.
   - Marker prepareToWrite(): Removing the marker cap.
   - Pencil prepareToWrite(): Sharpening the pencil.

5. Ballpen must implement click() and use the CLICK_SOUND constant in its output:

        System.out.println(CLICK_SOUND + " The ballpen tip comes out.");

Use @Override for every implemented or overridden method.

Do not override either overloaded write method in the child classes. They must inherit both overloads from Pen.

## Part 4: Update Main

1. Create one Ballpen, one Marker, and one Pencil using the sample values below:

   - Ballpen: Pilot, Black, 20.0 grams, point size 1.0
   - Marker: Pentel, Red, 35.0 grams, permanent true
   - Pencil: Mongol, Yellow, 10.0 grams, hardness 2B

2. Create this method:

        public static void testPen(Pen pen)

   It must print the object, then call write(), prepareToWrite(), and store().

3. Create this method:

        public static void testRefillable(Refillable refillable)

   It must call refill(), then print the maximum refills using Refillable.MAX_REFILLS.

4. Create this method:

        public static void testClickable(Clickable clickable)

   It must call click().

5. Call testPen() and testRefillable() for the Ballpen, Marker, and Pencil objects. Call testClickable() for the Ballpen only.

6. Do not call testClickable() with Marker or Pencil. They do not implement Clickable, so passing either to that method causes a compile-time error. Add a short comment in Main.java explaining this.

7. To demonstrate method overloading, create a Pen reference to a Ballpen object and call both methods:

        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");

Both overloads are declared in Pen and inherited by Ballpen.

## Sample Output

The sample below shows the required information and behavior. Blank lines and headings may differ, but each object must display its details and the correct method messages.

    === testPen(): Ballpen ===
    Type: Ballpen
    Brand: Pilot
    Color: Black
    Weight in Grams: 20.0
    Point Size: 1.0
    Writing smoothly with a ballpen.
    Clicking the ballpen to extend the tip.
    Storing the pen in the pencil case.

    === testPen(): Marker ===
    Type: Marker
    Brand: Pentel
    Color: Red
    Weight in Grams: 35.0
    Permanent: Yes
    Writing boldly with a marker.
    Removing the marker cap.
    Storing the pen in the pencil case.

    === testPen(): Pencil ===
    Type: Pencil
    Brand: Mongol
    Color: Yellow
    Weight in Grams: 10.0
    Hardness: 2B
    Writing with a pencil.
    Sharpening the pencil.
    Storing the pen in the pencil case.

    === testRefillable() ===
    Replacing the ballpen ink refill.
    Maximum refills: 5
    Refilling the marker ink.
    Maximum refills: 5
    Replacing the pencil lead.
    Maximum refills: 5

    === testClickable() ===
    Click! The ballpen tip comes out.

    === Overloaded write() methods ===
    Writing "Hello" with a pen.
    Writing "Hello" in Blue ink with a pen.

## Save, Run, and Submit

1. Save all seven Java files in the package shown in Setup.
2. Run Main and confirm all three pens display their details and the expected method messages.
3. Confirm the clickable action works for Ballpen and both overloaded write calls display output.
4. Submit your main GitHub repository URL as instructed by your trainer.

Be ready to explain why Pen cannot be instantiated directly, how a class implements an interface, and why an object can be passed to a method that accepts its superclass or interface.
